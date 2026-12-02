package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlueprintPerfMonitor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintPerfConfig;", "", "<init>", "()V", "hideEdges", "", "hideIcons", "hideShield", "hideMinimap", "disableRenderNode", "disableTileCache", "logSlowFrameDetail", "reset", "", "hasAnyAblation", "summary", "", "applyFromIntent", "intent", "Landroid/content/Intent;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintPerfConfig {
    public boolean disableRenderNode;
    public boolean disableTileCache;
    public boolean hideEdges;
    public boolean hideIcons;
    public boolean hideMinimap;
    public boolean hideShield;
    public boolean logSlowFrameDetail;

    public final void reset() {
        this.hideEdges = false;
        this.hideIcons = false;
        this.hideShield = false;
        this.hideMinimap = false;
        this.disableRenderNode = false;
        this.disableTileCache = false;
        this.logSlowFrameDetail = false;
    }

    public final boolean hasAnyAblation() {
        return this.hideEdges || this.hideIcons || this.hideShield || this.hideMinimap || this.disableRenderNode || this.disableTileCache || this.logSlowFrameDetail;
    }

    public final String summary() {
        if (!hasAnyAblation()) {
            return "none";
        }
        StringBuilder sb = new StringBuilder(64);
        if (this.hideEdges) {
            sb.append("hideEdges,");
        }
        if (this.hideIcons) {
            sb.append("hideIcons,");
        }
        if (this.hideShield) {
            sb.append("hideShield,");
        }
        if (this.hideMinimap) {
            sb.append("hideMinimap,");
        }
        if (this.disableRenderNode) {
            sb.append("disableRenderNode,");
        }
        if (this.disableTileCache) {
            sb.append("disableTileCache,");
        }
        if (this.logSlowFrameDetail) {
            sb.append("logSlowFrameDetail,");
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
            sb.setLength(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean applyFromIntent(Intent intent) {
        boolean z;
        boolean booleanExtra;
        boolean z2;
        boolean booleanExtra2;
        boolean booleanExtra3;
        boolean booleanExtra4;
        boolean booleanExtra5;
        boolean booleanExtra6;
        boolean booleanExtra7;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.getBooleanExtra("reset", false)) {
            reset();
            z = true;
        } else {
            z = false;
        }
        if (intent.hasExtra("hideEdges") && this.hideEdges != (booleanExtra7 = intent.getBooleanExtra("hideEdges", false))) {
            this.hideEdges = booleanExtra7;
            z = true;
        }
        if (intent.hasExtra("hideIcons") && this.hideIcons != (booleanExtra6 = intent.getBooleanExtra("hideIcons", false))) {
            this.hideIcons = booleanExtra6;
            z = true;
        }
        if (intent.hasExtra("hideShield") && this.hideShield != (booleanExtra5 = intent.getBooleanExtra("hideShield", false))) {
            this.hideShield = booleanExtra5;
            z = true;
        }
        if (intent.hasExtra("hideMinimap") && this.hideMinimap != (booleanExtra4 = intent.getBooleanExtra("hideMinimap", false))) {
            this.hideMinimap = booleanExtra4;
            z = true;
        }
        if (intent.hasExtra("disableRenderNode") && this.disableRenderNode != (booleanExtra3 = intent.getBooleanExtra("disableRenderNode", false))) {
            this.disableRenderNode = booleanExtra3;
            z = true;
        }
        if (intent.hasExtra("disableTileCache") && this.disableTileCache != (booleanExtra2 = intent.getBooleanExtra("disableTileCache", false))) {
            this.disableTileCache = booleanExtra2;
            z = true;
        }
        if (intent.hasExtra("tileCache") && this.disableTileCache != (z2 = !intent.getBooleanExtra("tileCache", true))) {
            this.disableTileCache = z2;
            z = true;
        }
        if (!intent.hasExtra("logSlowFrameDetail") || this.logSlowFrameDetail == (booleanExtra = intent.getBooleanExtra("logSlowFrameDetail", false))) {
            return z;
        }
        this.logSlowFrameDetail = booleanExtra;
        return true;
    }
}
