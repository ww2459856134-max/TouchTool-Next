package top.bogey.touch_tool.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Base64;
import android.util.Log;

import com.google.gson.Gson;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import top.bogey.touch_tool.MainApplication;

/**
 * 识别学习器：「越用越准」的本地数据层。
 * <p>
 * 三条机制全部基于本地统计，不改存档结构、不动 native 算法，旧任务完全兼容：
 * <ul>
 * <li>Q3 自适应阈值：积累每张模板的历史命中分数分布，给出阈值建议（只提示不自动改）</li>
 * <li>Q6 命中热度学习：按模板累计命中位置热力图（16×8 粗网格），搜索时优先扫高频网格</li>
 * <li>Q1 负样本抑制：识别失败时自动把最接近命中的候选记为「疑似干扰」，后续匹配对
 * 与干扰相似的候选做软降权（只在与真目标竞争时让位，绝不否决，保证不引入误失）</li>
 * </ul>
 */
public class RecognitionLearner {
    private static final String PREF_NAME = "recognition_learner";
    private static final int GRID_W = 16;
    private static final int GRID_H = 8;
    private static final int MAX_SCORES = 60;
    private static final int MAX_NEGATIVES = 5;
    // 负样本软降权幅度：足够翻转「干扰分略高于真目标」的局面，又不会把唯一候选否决掉
    private static final double NEGATIVE_PENALTY = 0.15;
    // 两张图缩小到这个尺寸做灰度相关比较，足够区分按钮级干扰，开销毫秒级
    private static final int COMPARE_SIZE = 24;

    private static volatile RecognitionLearner instance;

    public static RecognitionLearner getInstance() {
        if (instance == null) synchronized (RecognitionLearner.class) {
            if (instance == null) instance = new RecognitionLearner();
        }
        return instance;
    }

    private final Gson gson = new Gson();
    private final SharedPreferences prefs;
    // 模板指纹缓存：指纹计算要采样像素，同一 Bitmap 实例只算一次
    private final HashMap<Bitmap, String> keyCache = new HashMap<>();
    // 内存缓存：避免每次匹配都反序列化（负样本 Bitmap 解码较贵）
    private final HashMap<String, TplData> dataCache = new HashMap<>();

    private RecognitionLearner() {
        Context context = MainApplication.getInstance();
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // ---------------- 模板指纹 ----------------

    /**
     * 模板指纹：尺寸 + 采样像素校验和。同一张模板任何设备上算出的 key 一致，
     * 学习数据跟随模板而不是跟随卡片，模板换图即视为新目标。
     */
    public String key(Bitmap template) {
        if (template == null || template.isRecycled()) return null;
        String cached = keyCache.get(template);
        if (cached != null) return cached;

        int w = template.getWidth(), h = template.getHeight();
        long hash = w * 31L + h;
        int step = Math.max(1, (w * h) / 256);
        int i = 0;
        for (int y = 0; y < h; y += 3) {
            for (int x = (i++ % 3); x < w; x += 3) {
                hash = hash * 1000003 + template.getPixel(x, y);
                if ((hash >>> 40) > 0) hash &= 0xFFFFFFFFFFL;
            }
        }
        String key = Long.toHexString(hash);
        if (keyCache.size() > 64) keyCache.clear();
        keyCache.put(template, key);
        return key;
    }

    // ---------------- Q3：分数统计与阈值建议 ----------------

    /** 每次命中后记录分数（0-100），供阈值体质报告使用 */
    public void recordScore(String key, double score) {
        if (key == null) return;
        TplData data = getData(key);
        data.scores.add((int) Math.round(score));
        while (data.scores.size() > MAX_SCORES) data.scores.remove(0);
        save(key, data);
    }

    /**
     * 阈值建议：分数样本足够（≥20）时，对比当前阈值与历史分布。
     * 返回建议值，无需调整返回 -1。
     */
    public int suggestThreshold(String key, int current) {
        TplData data = dataCache.get(key);
        if (data == null || data.scores.size() < 20) return -1;
        List<Integer> sorted = new ArrayList<>(data.scores);
        Collections.sort(sorted);
        int n = sorted.size();
        int p10 = sorted.get(Math.max(0, (int) Math.floor(n * 0.1)) - (n > 10 ? 1 : 0));
        int p50 = sorted.get(n / 2);
        // 阈值比低分位还高：历史上会有正常命中被拒，建议下调
        if (current - p10 >= 3) return Math.max(60, p10);
        // 阈值远低于中位分数：太松，干扰容易钻进来，建议上调
        if (p50 - current >= 10) return Math.min(95, p50 - 5);
        return -1;
    }

    // ---------------- Q6：命中热度学习 ----------------

    /** 每次命中后更新热度图（坐标按屏幕归一化，旋转/换机后仍大致有效） */
    public void recordHit(String key, MatchResult result, int screenW, int screenH) {
        if (key == null || result == null || screenW <= 0 || screenH <= 0) return;
        TplData data = getData(key);
        int gx = Math.min(GRID_W - 1, Math.max(0, result.area.centerX() * GRID_W / screenW));
        int gy = Math.min(GRID_H - 1, Math.max(0, result.area.centerY() * GRID_H / screenH));
        data.grid[gy * GRID_W + gx]++;
        // 热度自然衰减：长期不来的区域权重慢慢降低，界面改版后能自动迁移
        if (data.grid[gy * GRID_W + gx] > 500) decay(data);
        save(key, data);
    }

    /**
     * 热度 ROI：历史命中集中在某些网格（最热格子 ≥3 次且总样本 ≥5）时，
     * 返回这些高频网格合并后的像素区域，搜索时优先扫这里。
     */
    public Rect hotRoi(String key, int screenW, int screenH) {
        if (key == null || screenW <= 0 || screenH <= 0) return null;
        TplData data = dataCache.get(key);
        if (data == null) return null;
        int total = 0, max = 0, maxX = -1, maxY = -1;
        for (int y = 0; y < GRID_H; y++) {
            for (int x = 0; x < GRID_W; x++) {
                int c = data.grid[y * GRID_W + x];
                total += c;
                if (c > max) {
                    max = c;
                    maxX = x;
                    maxY = y;
                }
            }
        }
        if (total < 5 || max < 3 || maxX < 0) return null;

        int x0 = GRID_W, y0 = GRID_H, x1 = -1, y1 = -1;
        for (int y = 0; y < GRID_H; y++) {
            for (int x = 0; x < GRID_W; x++) {
                if (data.grid[y * GRID_W + x] >= max / 2) {
                    x0 = Math.min(x0, x);
                    y0 = Math.min(y0, y);
                    x1 = Math.max(x1, x);
                    y1 = Math.max(y1, y);
                }
            }
        }
        // 外扩一格余量，再转回像素坐标
        x0 = Math.max(0, x0 - 1) * screenW / GRID_W;
        y0 = Math.max(0, y0 - 1) * screenH / GRID_H;
        x1 = Math.min(GRID_W, x1 + 2) * screenW / GRID_W;
        y1 = Math.min(GRID_H, y1 + 2) * screenH / GRID_H;
        if (x1 <= x0 || y1 <= y0) return null;
        return new Rect(x0, y0, x1, y1);
    }

    private void decay(TplData data) {
        for (int i = 0; i < data.grid.length; i++) data.grid[i] /= 2;
    }

    // ---------------- Q1：负样本抑制 ----------------

    /**
     * 识别超时失败后的自动学习：找出「最接近命中但差一点」的候选（阈值 -15 以内），
     * 存为疑似干扰负样本。软降权机制保证即使误存了真目标也不会造成误失——
     * 真目标分数更高时照样胜出。
     */
    public void recordFailure(String key, Bitmap frame, Bitmap template, Rect area, int similarity, int speed, boolean canny) {
        if (key == null || frame == null || frame.isRecycled() || template == null) return;
        int low = Math.max(1, similarity - 15);
        if (speed == DisplayUtil.FEATURE_MATCH_SPEED) speed = 0;
        List<MatchResult> candidates = DisplayUtil.matchAllTemplate(frame, template, area, low, speed, canny);
        if (candidates == null || candidates.isEmpty()) return;
        MatchResult best = candidates.get(candidates.size() - 1);

        TplData data = getData(key);
        Bitmap crop = DisplayUtil.safeClipBitmap(frame, best.area.left, best.area.top, best.area.width(), best.area.height());
        if (crop == null || crop.getWidth() < 8 || crop.getHeight() < 8) return;
        Bitmap small = DisplayUtil.createScaledBitmap(crop, COMPARE_SIZE, COMPARE_SIZE);
        crop.recycle();
        if (small == null) return;

        // 与已有负样本重复则不重复存
        for (String encoded : data.negatives) {
            Bitmap old = decode(encoded);
            if (old != null) {
                boolean same = grayNcc(small, old) >= 0.92;
                old.recycle();
                if (same) {
                    small.recycle();
                    return;
                }
            }
        }

        data.negatives.add(encode(small));
        small.recycle();
        while (data.negatives.size() > MAX_NEGATIVES) data.negatives.remove(0);
        save(key, data);
        Log.i("RecognitionLearner", "negative sample learned: " + key + " (" + data.negatives.size() + ")");
    }

    // ---------------- 带学习的匹配入口 ----------------

    /**
     * 全图搜索 + 负样本降权选优。特征点引擎不支持多候选，直接走单结果匹配。
     * 返回的 MatchResult.value 保持原始分数，仅供阈值判定与 Q3 统计使用。
     */
    public MatchResult matchWithLearning(String key, Bitmap frame, Bitmap template, Rect area, int similarity, int speed, boolean canny) {
        if (frame == null || template == null) return null;
        if (speed == DisplayUtil.FEATURE_MATCH_SPEED) {
            return DisplayUtil.matchTemplateResult(frame, template, area, similarity, speed, canny);
        }

        // 快路径（第四轮 P0）：无负样本的模板（绝大多数）不需要候选池——
        // 原实现一律先以"相似度-15"跑全图 matchAllTemplate 多候选扫描（含 NMS+排序），
        // 然后把低于阈值的候选全部丢掉只取最高分，与单结果匹配答案相同却贵数倍。
        // 有负样本时才需要放宽阈值拿候选池做降权选优。
        TplData precheck = key == null ? null : dataCache.get(key);
        if (precheck == null || precheck.negatives.isEmpty()) {
            return DisplayUtil.matchTemplateResult(frame, template, area, similarity, speed, canny);
        }

        // 阈值放宽 15 分拿候选池，交由负样本降权选出真目标
        int low = Math.max(1, similarity - 15);
        List<MatchResult> candidates = DisplayUtil.matchAllTemplate(frame, template, area, low, speed, canny);
        if (candidates == null || candidates.isEmpty()) return null;

        TplData data = precheck;
        if (data != null && !data.negatives.isEmpty()) {
            // 先按分数排序（matchAllTemplate 已按 value 升序），从高到低选第一个「非干扰」候选
            List<Bitmap> negatives = new ArrayList<>();
            for (String encoded : data.negatives) {
                Bitmap bitmap = decode(encoded);
                if (bitmap != null) negatives.add(bitmap);
            }
            MatchResult best = null;
            double bestScore = -1;
            for (MatchResult candidate : candidates) {
                if (candidate.value * 100 < similarity) continue;
                double score = candidate.value;
                for (Bitmap negative : negatives) {
                    if (similarToCandidate(frame, candidate.area, negative)) {
                        score -= NEGATIVE_PENALTY;
                        break;
                    }
                }
                if (score > bestScore) {
                    bestScore = score;
                    best = candidate;
                }
            }
            for (Bitmap negative : negatives) negative.recycle();
            // 所有候选都被降权但仍要选一个（不否决），退回最高原始分
            if (best == null) best = candidates.get(candidates.size() - 1);
            return best;
        }

        // 没有负样本：返回高于阈值的最高分候选
        for (int i = candidates.size() - 1; i >= 0; i--) {
            if (candidates.get(i).value * 100 >= similarity) return candidates.get(i);
        }
        return null;
    }

    /** 候选区域裁剪后与负样本做灰度 NCC 比较 */
    private boolean similarToCandidate(Bitmap frame, Rect area, Bitmap negative) {
        Bitmap crop = DisplayUtil.safeClipBitmap(frame, area.left, area.top, area.width(), area.height());
        if (crop == null) return false;
        Bitmap small = DisplayUtil.createScaledBitmap(crop, COMPARE_SIZE, COMPARE_SIZE);
        if (small != crop) crop.recycle();
        if (small == null) return false;
        Bitmap scaledNeg = negative.getWidth() == COMPARE_SIZE ? negative
                : DisplayUtil.createScaledBitmap(negative, COMPARE_SIZE, COMPARE_SIZE);
        double ncc = grayNcc(small, scaledNeg);
        if (scaledNeg != negative) scaledNeg.recycle();
        small.recycle();
        return ncc >= 0.90;
    }

    /** 灰度归一化互相关：-1~1，越接近 1 越相似 */
    private double grayNcc(Bitmap a, Bitmap b) {
        int w = Math.min(a.getWidth(), COMPARE_SIZE), h = Math.min(a.getHeight(), COMPARE_SIZE);
        if (w <= 0 || h <= 0) return 0;
        double[] ga = grayData(a, w, h);
        double[] gb = grayData(b, w, h);
        double ma = 0, mb = 0;
        for (int i = 0; i < ga.length; i++) {
            ma += ga[i];
            mb += gb[i];
        }
        ma /= ga.length;
        mb /= ga.length;
        double num = 0, da = 0, db = 0;
        for (int i = 0; i < ga.length; i++) {
            num += (ga[i] - ma) * (gb[i] - mb);
            da += (ga[i] - ma) * (ga[i] - ma);
            db += (gb[i] - mb) * (gb[i] - mb);
        }
        if (da <= 0 || db <= 0) return 0;
        return num / Math.sqrt(da * db);
    }

    private double[] grayData(Bitmap bitmap, int w, int h) {
        double[] gray = new double[w * h];
        int bw = bitmap.getWidth(), bh = bitmap.getHeight();
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int pixel = bitmap.getPixel(x * bw / w, y * bh / h);
                gray[y * w + x] = 0.299 * ((pixel >> 16) & 0xFF) + 0.587 * ((pixel >> 8) & 0xFF) + 0.114 * (pixel & 0xFF);
            }
        }
        return gray;
    }

    // ---------------- 持久化 ----------------

    private String encode(Bitmap bitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        return Base64.encodeToString(stream.toByteArray(), Base64.NO_WRAP);
    }

    private Bitmap decode(String encoded) {
        try {
            byte[] bytes = Base64.decode(encoded, Base64.NO_WRAP);
            return android.graphics.BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        } catch (Exception e) {
            return null;
        }
    }

    private TplData getData(String key) {
        TplData data = dataCache.get(key);
        if (data != null) return data;
        String json = prefs.getString("tpl_" + key, null);
        data = json != null ? gson.fromJson(json, TplData.class) : new TplData();
        if (data == null) data = new TplData();
        if (data.grid == null || data.grid.length != GRID_W * GRID_H) data.grid = new int[GRID_W * GRID_H];
        if (data.scores == null) data.scores = new ArrayList<>();
        if (data.negatives == null) data.negatives = new ArrayList<>();
        if (dataCache.size() > 128) dataCache.clear();
        dataCache.put(key, data);
        return data;
    }

    private void save(String key, TplData data) {
        prefs.edit().putString("tpl_" + key, gson.toJson(data)).apply();
    }

    /** 单张模板的学习数据 */
    private static class TplData {
        int[] grid = new int[GRID_W * GRID_H];
        List<Integer> scores = new ArrayList<>();
        List<String> negatives = new ArrayList<>();
    }
}
