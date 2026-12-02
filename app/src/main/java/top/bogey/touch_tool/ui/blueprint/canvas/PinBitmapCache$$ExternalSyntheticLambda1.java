package top.bogey.touch_tool.ui.blueprint.canvas;

import kotlin.jvm.functions.Function0;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PinBitmapCache$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ PinBitmapCache f$0;
    public final /* synthetic */ PinImage f$1;
    public final /* synthetic */ String f$2;
    public final /* synthetic */ Function0 f$3;

    public /* synthetic */ PinBitmapCache$$ExternalSyntheticLambda1(PinBitmapCache pinBitmapCache, PinImage pinImage, String str, Function0 function0) {
        this.f$0 = pinBitmapCache;
        this.f$1 = pinImage;
        this.f$2 = str;
        this.f$3 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return PinBitmapCache.getPinImageBitmap$lambda$4(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
