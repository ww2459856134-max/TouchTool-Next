package top.bogey.touch_tool.bean.action;

import android.graphics.Point;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PreviewTarget {
    private final List<Rect> areas;
    private final Point clickPoint;
    private final String message;

    public PreviewTarget(List<Rect> list, Point point, String str) {
        this.areas = list == null ? Collections.emptyList() : new ArrayList(list);
        this.clickPoint = point;
        this.message = str;
    }

    public static PreviewTarget empty(String str) {
        return new PreviewTarget(Collections.emptyList(), null, str);
    }

    public List<Rect> getAreas() {
        return this.areas;
    }

    public Point getClickPoint() {
        return this.clickPoint;
    }

    public String getMessage() {
        return this.message;
    }
}
