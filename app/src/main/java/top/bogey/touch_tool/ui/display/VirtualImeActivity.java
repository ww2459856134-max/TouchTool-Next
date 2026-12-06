package top.bogey.touch_tool.ui.display;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;
import top.bogey.touch_tool.utils.AppLog;

/**
 * K4 副屏输入法直挂（实验）：一个透明的"打字板"Activity 显示在副屏上。
 * 输入法跟焦走——我们自己 Activity 的输入框在副屏聚焦时，原生 IME（含中文拼音）
 * 会直接弹在副屏，绕开"第三方应用聚焦框唤不醒 IME"的系统限制。
 * 打完字点「插入」，文字经 pasteText 直通写入副屏当前聚焦的输入框。
 */
public class VirtualImeActivity extends AppCompatActivity {
    private int displayId = -1;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_virtual_ime);

        // Activity 实际落在哪块屏就是哪块屏（shell am start --display 保证）
        try {
            displayId = getDisplay().getDisplayId();
        } catch (Throwable throwable) {
            displayId = getIntent() == null ? -1 : getIntent().getIntExtra("displayId", -1);
        }
        if (displayId <= 0) {
            AppLog.add("副屏打字板", "display 无效", "退出");
            finish();
            return;
        }

        EditText input = findViewById(R.id.editVirtualIme);
        input.requestFocus();
        // 启动即弹键盘：焦点窗口在副屏，IME 会路由到该屏（Android 13+ per-display IME）
        getWindow().setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);

        findViewById(R.id.btnInsert).setOnClickListener(v -> {
            String text = input.getText().toString();
            if (text.isEmpty()) return;
            // 插入到副屏当前聚焦的输入框，不清空打字板方便连续输入
            new Thread(() -> {
                String error = ShizukuVirtualDisplayManager.pasteText(displayId, text, false);
                if (error != null) {
                    AppLog.add("副屏打字板", "插入失败", error);
                }
            }, "vd-ime-insert").start();
            input.getText().clear();
        });

        findViewById(R.id.btnImeDone).setOnClickListener(v -> finish());
    }
}
