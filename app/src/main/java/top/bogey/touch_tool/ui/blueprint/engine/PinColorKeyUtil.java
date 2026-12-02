package top.bogey.touch_tool.ui.blueprint.engine;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinMap;
import top.bogey.touch_tool.bean.pin.pin_objects.PinSubType;
import top.bogey.touch_tool.bean.pin.pin_objects.PinType;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinList;

/* JADX INFO: compiled from: CardLayoutEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/PinColorKeyUtil;", "", "<init>", "()V", "COLOR_KEY_GRAY", "", "pack", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "Ltop/bogey/touch_tool/bean/pin/pin_objects/PinType;", "subType", "Ltop/bogey/touch_tool/bean/pin/pin_objects/PinSubType;", "resolvePrimaryColorKey", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "resolveSecondaryColorKey", "resolveBaseColorKey", "base", "Ltop/bogey/touch_tool/bean/pin/pin_objects/PinBase;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class PinColorKeyUtil {
    public static final int COLOR_KEY_GRAY = -1;
    public static final PinColorKeyUtil INSTANCE = new PinColorKeyUtil();

    PinColorKeyUtil() {
    }

    public final int pack(PinType type, PinSubType subType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subType, "subType");
        return (type.ordinal() << 16) | (subType.ordinal() & 65535);
    }

    public final int resolvePrimaryColorKey(Pin pin) {
        PinBase value;
        Intrinsics.checkNotNullParameter(pin, "pin");
        if (!pin.linkAble() || (value = pin.getValue()) == null) {
            return -1;
        }
        if (value instanceof PinList) {
            return resolveBaseColorKey(((PinList) value).getValueType());
        }
        if (value instanceof PinMap) {
            return resolveBaseColorKey(((PinMap) value).getKeyType());
        }
        PinType type = value.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        PinSubType subType = value.getSubType();
        Intrinsics.checkNotNullExpressionValue(subType, "getSubType(...)");
        return pack(type, subType);
    }

    public final int resolveSecondaryColorKey(Pin pin) {
        PinBase value;
        Intrinsics.checkNotNullParameter(pin, "pin");
        if (pin.linkAble() && (value = pin.getValue()) != null && (value instanceof PinMap)) {
            return resolveBaseColorKey(((PinMap) value).getValueType());
        }
        return -1;
    }

    public final int resolveBaseColorKey(PinBase base) {
        if (base == null) {
            return -1;
        }
        if (base instanceof PinList) {
            return resolveBaseColorKey(((PinList) base).getValueType());
        }
        if (base instanceof PinMap) {
            return resolveBaseColorKey(((PinMap) base).getKeyType());
        }
        PinType type = base.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        PinSubType subType = base.getSubType();
        Intrinsics.checkNotNullExpressionValue(subType, "getSubType(...)");
        return pack(type, subType);
    }
}
