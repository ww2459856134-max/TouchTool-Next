package top.bogey.touch_tool.ui.display;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import top.bogey.touch_tool.R;
import top.bogey.touch_tool.service.display.ShizukuVirtualDisplayManager;

/**
 * 副屏桌面：虚拟屏上没有系统桌面（MIUI 桌面是单实例，钉死主屏），
 * 这个轻量桌面把全部应用以图标网格显示在副屏，点图标就在本屏打开应用。
 * 经 shell am start --display 启动到指定副屏（ActivityOptions 会被部分 ROM 忽略）。
 */
public class VirtualHomeActivity extends AppCompatActivity {
    private int displayId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_virtual_home);

        try {
            displayId = getDisplay().getDisplayId();
        } catch (Throwable throwable) {
            displayId = getIntent() == null ? -1 : getIntent().getIntExtra("displayId", -1);
        }
        if (displayId <= 0) {
            // 不再静默退出：落错屏（多半被并进主屏任务）时给出可见提示，方便定位
            Toast.makeText(this, "副屏桌面被系统放到了屏幕 #" + displayId + "，已退出", Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        TextView title = findViewById(R.id.txtHomeTitle);
        title.setText("副屏桌面 #" + displayId);

        GridView grid = findViewById(R.id.gridApps);
        TextView loading = findViewById(R.id.txtHomeTitle);
        // M3：查全部应用 + loadLabel/loadIcon 可能耗时数百 ms，后台线程加载防 ANR
        new Thread(() -> {
            List<AppEntry> apps = loadApps();
            grid.post(() -> {
                if (isFinishing() || isDestroyed()) return;
                loading.setText("副屏桌面 #" + displayId);
                grid.setAdapter(new AppAdapter(apps));
            });
        }, "vd-home-apps").start();
        grid.setOnItemClickListener((parent, view, position, id) -> {
            // M2：后台列表没加载完时绝不能在主线程同步 loadApps()（全量查询会卡 UI 数秒）
            List<AppEntry> apps = allApps;
            if (apps == null) {
                Toast.makeText(this, "应用列表还在加载，稍候再点", Toast.LENGTH_SHORT).show();
                return;
            }
            if (position >= apps.size()) return;
            AppEntry entry = apps.get(position);
            new Thread(() -> ShizukuVirtualDisplayManager.run(
                    "am start --display " + displayId + " -n " + entry.component), "vd-home").start();
        });
    }

    private volatile List<AppEntry> allApps;

    private List<AppEntry> loadApps() {
        if (allApps != null) return allApps;
        allApps = new ArrayList<>();
        PackageManager pm = getPackageManager();
        List<ResolveInfo> apps = pm.queryIntentActivities(
                new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER), 0);
        for (ResolveInfo info : apps) {
            if (info.activityInfo == null) continue;
            String component = info.activityInfo.packageName + "/" + info.activityInfo.name;
            allApps.add(new AppEntry(info.loadLabel(pm).toString(), component, info.loadIcon(pm)));
        }
        allApps.sort(Comparator.comparing(o -> o.label.toLowerCase()));
        return allApps;
    }

    private static final class AppEntry {
        final String label;
        final String component;
        final android.graphics.drawable.Drawable icon;

        AppEntry(String label, String component, android.graphics.drawable.Drawable icon) {
            this.label = label;
            this.component = component;
            this.icon = icon;
        }
    }

    private class AppAdapter extends BaseAdapter {
        private final List<AppEntry> entries;

        AppAdapter(List<AppEntry> entries) {
            this.entries = entries;
        }

        @Override
        public int getCount() {
            return entries.size();
        }

        @Override
        public Object getItem(int position) {
            return entries.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, @NonNull ViewGroup parent) {
            View view = convertView;
            if (view == null) {
                view = getLayoutInflater().inflate(R.layout.item_virtual_home_app, parent, false);
            }
            AppEntry entry = entries.get(position);
            ImageView icon = view.findViewById(R.id.imgAppIcon);
            TextView label = view.findViewById(R.id.txtAppLabel);
            icon.setImageDrawable(entry.icon);
            label.setText(entry.label);
            return view;
        }
    }
}
