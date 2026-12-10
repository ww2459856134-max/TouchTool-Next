package top.bogey.touch_tool.bean.save.setting;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcelable;

import androidx.annotation.Nullable;

import com.tencent.mmkv.MMKV;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

import top.bogey.touch_tool.MainApplication;

/**
 * 设置项专用加密存储。
 * <p>
 * 背景：此前设置全部落在 {@link MMKV#defaultMMKV()} 明文实例里，百度 OCR 的
 * API Key / Secret Key（SettingSaver.BAIDU_OCR_*）在 root 设备或 ADB 备份中可直接读出。
 * <p>
 * 方案：
 * 1. 用 Android Keystore 生成一把不会导出的 AES-256 密钥；
 * 2. 随机生成 16 字节作为 MMKV 的 crypt key，用 Keystore 密钥 AES/GCM 加密后
 *    存入普通 SharedPreferences（Keystore 密钥本身不可导出，密文落盘无风险）；
 * 3. 设置改存到带 crypt key 的独立 MMKV 实例 "SETTING_SECURE_DB"；
 * 4. 首次运行把旧明文实例里的全部设置项按类型搬过来，迁移完成打标记。
 * <p>
 * 任何一步失败都降级回明文 defaultMMKV——设置功能不能因为加密不可用而崩。
 */
public final class SettingSecureStore {
    private static final String MMKV_ID = "SETTING_SECURE_DB";
    private static final String SP_NAME = "setting_crypt";
    private static final String SP_KEY = "wrapped_mmkv_key";
    private static final String KEYSTORE_ALIAS = "touch_tool_setting_key";
    private static final String MIGRATED_FLAG = "__migrated_from_plain_v1";

    private static volatile MMKV sMmkv;
    private static volatile boolean sFallback = false;

    private SettingSecureStore() {
    }

    /** 设置项统一从这里拿 MMKV 实例（加密；失败降级明文） */
    public static MMKV get() {
        if (sMmkv == null) {
            synchronized (SettingSecureStore.class) {
                if (sMmkv == null) {
                    sMmkv = create();
                }
            }
        }
        return sMmkv;
    }

    private static MMKV create() {
        try {
            String cryptKey = obtainCryptKey();
            if (cryptKey == null) {
                sFallback = true;
                return MMKV.defaultMMKV();
            }
            return MMKV.mmkvWithID(MMKV_ID, MMKV.SINGLE_PROCESS_MODE, cryptKey);
        } catch (Throwable t) {
            sFallback = true;
            return MMKV.defaultMMKV();
        }
    }

    /**
     * 把旧明文 defaultMMKV 里的设置项搬到加密实例。
     * 必须在 SettingSaver 首次使用前调用（MainApplication.onCreate 里）。
     */
    public static void migrateFromLegacy() {
        try {
            MMKV enc = get();
            if (sFallback || enc.getBoolean(MIGRATED_FLAG, false)) return;
            MMKV legacy = MMKV.defaultMMKV();
            for (Field field : SettingSaver.class.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) continue;
                if (!SettingSave.class.isAssignableFrom(field.getType())) continue;
                SettingSave<?> save = (SettingSave<?>) field.get(null);
                migrateOne(legacy, enc, save);
            }
            enc.encode(MIGRATED_FLAG, true);
        } catch (Throwable ignored) {
            // 迁移失败不致命：老设置读不到时按默认值走，用户重新配置一次即可
        }
    }

    private static void migrateOne(MMKV legacy, MMKV enc, SettingSave<?> save) {
        String key = save.getKey();
        Object def = save.getDefaultValue();
        if (key == null || def == null) return;
        // 只搬"用户改过"的值（与默认值不同），减少无意义写入
        if (def instanceof String) {
            String v = legacy.decodeString(key, (String) def);
            if (!v.equals(def)) enc.encode(key, v);
        } else if (def instanceof Integer) {
            int v = legacy.decodeInt(key, (Integer) def);
            if (v != (Integer) def) enc.encode(key, v);
        } else if (def instanceof Boolean) {
            boolean v = legacy.decodeBool(key, (Boolean) def);
            if (v != (Boolean) def) enc.encode(key, v);
        } else if (def instanceof Float) {
            float v = legacy.decodeFloat(key, (Float) def);
            if (v != (Float) def) enc.encode(key, v);
        } else if (def instanceof Parcelable) {
            Parcelable v = legacy.decodeParcelable(key, ((Parcelable) def).getClass());
            if (v != null && !v.equals(def)) enc.encode(key, v);
        }
    }

    /**
     * 取（或首次生成）MMKV crypt key。
     * 明文随机数只在内存中出现一次，落盘的永远是 Keystore 加密后的密文。
     */
    @Nullable
    private static String obtainCryptKey() {
        Context context = MainApplication.getInstance();
        if (context == null) return null;
        try {
            SharedPreferences sp = context.getSharedPreferences(SP_NAME, Context.MODE_PRIVATE);
            String wrapped = sp.getString(SP_KEY, null);
            if (wrapped != null) {
                return unwrap(wrapped);
            }
            // 首次：生成 16 字节随机 key，用 Keystore 包一层再落盘
            byte[] raw = new byte[16];
            new SecureRandom().nextBytes(raw);
            String plain = Base64.getEncoder().encodeToString(raw);
            wrapped = wrap(plain);
            sp.edit().putString(SP_KEY, wrapped).apply();
            return plain;
        } catch (Throwable t) {
            return null;
        }
    }

    private static SecretKey keystoreKey() throws Exception {
        java.security.KeyStore ks = java.security.KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        SecretKey key = (SecretKey) ks.getKey(KEYSTORE_ALIAS, null);
        if (key == null) {
            KeyGenerator gen = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            gen.init(new android.security.keystore.KeyGenParameterSpec.Builder(
                    KEYSTORE_ALIAS,
                    android.security.keystore.KeyProperties.PURPOSE_ENCRYPT
                            | android.security.keystore.KeyProperties.PURPOSE_DECRYPT)
                    .setBlockModes(android.security.keystore.KeyProperties.BLOCK_MODE_GCM)
                    .setEncryptionPaddings(android.security.keystore.KeyProperties.ENCRYPTION_PADDING_NONE)
                    .setKeySize(256)
                    .build());
            key = gen.generateKey();
        }
        return key;
    }

    private static String wrap(String plain) throws Exception {
        SecretKey key = keystoreKey();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] iv = cipher.getIV();
        byte[] ct = cipher.doFinal(plain.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        byte[] out = new byte[iv.length + ct.length];
        System.arraycopy(iv, 0, out, 0, iv.length);
        System.arraycopy(ct, 0, out, iv.length, ct.length);
        return Base64.getEncoder().encodeToString(out);
    }

    private static String unwrap(String wrapped) throws Exception {
        byte[] all = Base64.getDecoder().decode(wrapped);
        byte[] iv = new byte[12];
        byte[] ct = new byte[all.length - 12];
        System.arraycopy(all, 0, iv, 0, 12);
        System.arraycopy(all, 12, ct, 0, ct.length);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, keystoreKey(), new GCMParameterSpec(128, iv));
        return new String(cipher.doFinal(ct), java.nio.charset.StandardCharsets.UTF_8);
    }
}
