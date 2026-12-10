package top.bogey.touch_tool.ui.blueprint.engine;

import android.graphics.Point;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.ActionListener;
import top.bogey.touch_tool.bean.action.normal.ShowTextAction;
import top.bogey.touch_tool.bean.action.parent.SyncAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.PinListener;
import top.bogey.touch_tool.bean.pin.pin_objects.PinValueArea;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.ui.blueprint.CardLayoutHelper;
import top.bogey.touch_tool.utils.AppUtil;

/* JADX INFO: compiled from: BlueprintScene.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ$\u0010X\u001a\u00020D2\u0006\u0010Y\u001a\u00020!2\b\b\u0002\u0010Z\u001a\u0002092\b\b\u0002\u0010[\u001a\u000209H\u0002J\u0006\u0010\\\u001a\u00020DJ\b\u0010]\u001a\u00020DH\u0002J\u0018\u0010^\u001a\u00020D2\u0006\u0010_\u001a\u00020/2\b\b\u0002\u0010`\u001a\u000209J \u0010a\u001a\u00020!2\u0006\u0010_\u001a\u00020/2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u000209H\u0002J\u0010\u0010e\u001a\u00020f2\u0006\u0010b\u001a\u00020cH\u0002J\u001a\u0010g\u001a\u0004\u0018\u00010!2\u0006\u0010b\u001a\u00020c2\b\b\u0002\u0010h\u001a\u000209J\u0006\u0010i\u001a\u000209J\u001e\u0010j\u001a\u0002092\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\r0l2\b\b\u0002\u0010h\u001a\u000209J#\u0010m\u001a\u0002092\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\r0l2\u0006\u0010h\u001a\u000209H\u0000¢\u0006\u0002\bnJ)\u0010o\u001a\u00020D2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020c0l2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020r0lH\u0000¢\u0006\u0002\bsJ\u001c\u0010t\u001a\u00020D2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020v0l2\u0006\u0010w\u001a\u000209J\u0016\u0010x\u001a\u00020D2\u0006\u0010y\u001a\u0002042\u0006\u0010z\u001a\u000204J\u001e\u0010{\u001a\u00020D2\u0006\u0010|\u001a\u00020\r2\u0006\u0010}\u001a\u0002042\u0006\u0010~\u001a\u000204J\u0018\u0010\u007f\u001a\u00020D2\u0006\u0010|\u001a\u00020\r2\b\b\u0002\u0010d\u001a\u000209J\u0007\u0010\u0080\u0001\u001a\u00020DJ\u001c\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0083\u0001\u001a\u0002042\u0007\u0010\u0084\u0001\u001a\u000204H\u0002J\u0013\u0010\u0085\u0001\u001a\u0002042\b\u0010\u0086\u0001\u001a\u00030\u0082\u0001H\u0002J\u0013\u0010\u0087\u0001\u001a\u0002042\b\u0010\u0086\u0001\u001a\u00030\u0082\u0001H\u0002J\u0015\u0010\u0088\u0001\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0005\u0012\u00030\u0082\u00010\u0089\u0001J \u0010\u008a\u0001\u001a\u0002042\u0017\u0010\u008b\u0001\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0005\u0012\u00030\u0082\u0001\u0018\u00010\u0089\u0001J\u000f\u0010\u008c\u0001\u001a\u00020D2\u0006\u0010|\u001a\u00020\rJ\u001b\u0010\u008d\u0001\u001a\u0002092\b\u0010_\u001a\u0004\u0018\u00010/2\u0006\u0010Y\u001a\u00020!H\u0002J\u0007\u0010\u008e\u0001\u001a\u00020DJ\u0007\u0010\u008f\u0001\u001a\u000204J\u000f\u0010\u0090\u0001\u001a\u00020D2\u0006\u0010Y\u001a\u00020!J\u0011\u0010\u0091\u0001\u001a\u0002092\u0006\u0010Y\u001a\u00020!H\u0002J\u0017\u0010\u0092\u0001\u001a\u0002092\u000e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0094\u0001J\u000f\u0010\u0095\u0001\u001a\u00020D2\u0006\u0010|\u001a\u00020\rJ\u000f\u0010\u0096\u0001\u001a\u00020D2\u0006\u0010|\u001a\u00020\rJ\u000f\u0010\u0097\u0001\u001a\u0002092\u0006\u0010|\u001a\u00020\rJ\u0007\u0010\u0098\u0001\u001a\u00020DJ\u001e\u0010\u0099\u0001\u001a\u00020D2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020c0l2\u0007\u0010\u009a\u0001\u001a\u000209J \u0010\u009b\u0001\u001a\u00020D2\u0006\u0010|\u001a\u00020\r2\u0007\u0010\u009a\u0001\u001a\u000209H\u0000¢\u0006\u0003\b\u009c\u0001J\u000f\u0010\u009d\u0001\u001a\u00020D2\u0006\u0010Y\u001a\u00020!J\u001b\u0010\u009e\u0001\u001a\u00020D2\u0006\u0010|\u001a\u00020\r2\b\u0010\u009f\u0001\u001a\u00030 \u0001H\u0007J\u0011\u0010¡\u0001\u001a\u0002092\b\u0010¢\u0001\u001a\u00030£\u0001J\u0019\u0010¤\u0001\u001a\u00020D2\u0007\u0010¥\u0001\u001a\u00020\r2\u0007\u0010¦\u0001\u001a\u000209J\u0019\u0010§\u0001\u001a\u0002092\u0007\u0010¨\u0001\u001a\u00020!2\u0007\u0010©\u0001\u001a\u00020,J\u001b\u0010ª\u0001\u001a\u0002092\b\u0010«\u0001\u001a\u00030£\u00012\b\u0010¬\u0001\u001a\u00030£\u0001J'\u0010\u00ad\u0001\u001a\u0002092\b\u0010®\u0001\u001a\u00030£\u00012\u0014\u0010¯\u0001\u001a\u000f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0089\u0001J'\u0010°\u0001\u001a\u0002092\b\u0010®\u0001\u001a\u00030£\u00012\u0014\u0010¯\u0001\u001a\u000f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0089\u0001J\u0011\u0010±\u0001\u001a\u0002092\b\u0010¢\u0001\u001a\u00030£\u0001J3\u0010²\u0001\u001a\u00020D2\b\u0010³\u0001\u001a\u00030£\u00012\u0014\u0010´\u0001\u001a\u000f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0089\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010£\u0001J.\u0010¶\u0001\u001a\u00020D2\b\u0010¢\u0001\u001a\u00030£\u00012\u0019\u0010·\u0001\u001a\u0014\u0012\u0005\u0012\u00030¸\u00010 j\t\u0012\u0005\u0012\u00030¸\u0001`\"H\u0002J\u0019\u0010¹\u0001\u001a\u00020D2\u000e\u0010º\u0001\u001a\t\u0012\u0005\u0012\u00030¸\u00010lH\u0002J\u001a\u0010»\u0001\u001a\u0002092\b\u0010¢\u0001\u001a\u00030£\u00012\u0007\u0010¼\u0001\u001a\u00020\rJ\u0019\u0010½\u0001\u001a\u0002092\u0007\u0010¾\u0001\u001a\u00020\r2\u0007\u0010¼\u0001\u001a\u00020\rJ\u001a\u0010¿\u0001\u001a\u0002092\b\u0010¢\u0001\u001a\u00030£\u00012\u0007\u0010À\u0001\u001a\u00020\rJ\u0010\u0010Á\u0001\u001a\u0002092\u0007\u0010À\u0001\u001a\u00020\rJF\u0010Â\u0001\u001a\u00020D2\u000e\u0010Ã\u0001\u001a\t\u0012\u0005\u0012\u00030¸\u00010l2\r\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020r0l2\r\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020r0l2\u0007\u0010Æ\u0001\u001a\u000209H\u0000¢\u0006\u0003\bÇ\u0001J8\u0010È\u0001\u001a\u00020D2\u000e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\r0Ê\u00012\u000b\b\u0002\u0010Ë\u0001\u001a\u0004\u0018\u00010\r2\u0012\b\u0002\u0010Ì\u0001\u001a\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u0094\u0001J\u0007\u0010Í\u0001\u001a\u00020DJ\u0018\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0094\u00012\u0006\u0010b\u001a\u00020cH\u0002J,\u0010Ï\u0001\u001a\u00020D2\b\u0010¢\u0001\u001a\u00030£\u00012\u0017\u0010·\u0001\u001a\u0012\u0012\u0004\u0012\u00020r0 j\b\u0012\u0004\u0012\u00020r`\"H\u0002J-\u0010Ð\u0001\u001a\u00020D2\r\u0010Ñ\u0001\u001a\b\u0012\u0004\u0012\u00020r0l2\r\u0010Ò\u0001\u001a\b\u0012\u0004\u0012\u00020r0lH\u0000¢\u0006\u0003\bÓ\u0001J'\u0010Ô\u0001\u001a\u00020D2\r\u0010Õ\u0001\u001a\b\u0012\u0004\u0012\u00020r0l2\r\u0010Ö\u0001\u001a\b\u0012\u0004\u0012\u00020r0lH\u0002J,\u0010×\u0001\u001a\u00030Ø\u00012\u0007\u0010Ù\u0001\u001a\u00020\u00042\u0007\u0010Ú\u0001\u001a\u00020\u00042\u0007\u0010Û\u0001\u001a\u0002092\u0007\u0010Ü\u0001\u001a\u000209J&\u0010Ý\u0001\u001a\u0004\u0018\u00010,2\u0007\u0010¨\u0001\u001a\u00020!2\u0007\u0010Ù\u0001\u001a\u00020\u00042\u0007\u0010Ú\u0001\u001a\u00020\u0004H\u0002J6\u0010Þ\u0001\u001a\u0004\u0018\u00010,2\u0017\u0010ß\u0001\u001a\u0012\u0012\u0004\u0012\u00020,0 j\b\u0012\u0004\u0012\u00020,`\"2\u0007\u0010Ù\u0001\u001a\u00020\u00042\u0007\u0010Ú\u0001\u001a\u00020\u0004H\u0002J0\u0010à\u0001\u001a\u0005\u0018\u00010Ø\u00012\u0007\u0010¨\u0001\u001a\u00020!2\u0007\u0010Ù\u0001\u001a\u00020\u00042\u0007\u0010Ú\u0001\u001a\u00020\u00042\u0007\u0010Û\u0001\u001a\u000209H\u0002J@\u0010á\u0001\u001a\u0005\u0018\u00010Ø\u00012\u0007\u0010¨\u0001\u001a\u00020!2\u0017\u0010ß\u0001\u001a\u0012\u0012\u0004\u0012\u00020,0 j\b\u0012\u0004\u0012\u00020,`\"2\u0007\u0010â\u0001\u001a\u00020\u00042\u0007\u0010ã\u0001\u001a\u00020\u0004H\u0002J$\u0010ä\u0001\u001a\u0004\u0018\u00010!2\u0007\u0010Ù\u0001\u001a\u00020\u00042\u0007\u0010Ú\u0001\u001a\u00020\u00042\u0007\u0010Ü\u0001\u001a\u000209J$\u0010å\u0001\u001a\u0004\u0018\u00010,2\u0007\u0010¨\u0001\u001a\u00020!2\u0007\u0010Ù\u0001\u001a\u00020\u00042\u0007\u0010Ú\u0001\u001a\u00020\u0004J6\u0010æ\u0001\u001a\u0004\u0018\u00010,2\u0017\u0010ç\u0001\u001a\u0012\u0012\u0004\u0012\u00020,0 j\b\u0012\u0004\u0012\u00020,`\"2\u0007\u0010â\u0001\u001a\u00020\u00042\u0007\u0010ã\u0001\u001a\u00020\u0004H\u0002J\u0010\u0010è\u0001\u001a\u0002092\u0007\u0010·\u0001\u001a\u000207J\u0010\u0010é\u0001\u001a\u0002092\u0007\u0010·\u0001\u001a\u000207J\r\u0010ê\u0001\u001a\b\u0012\u0004\u0012\u00020c0lJ\r\u0010ë\u0001\u001a\b\u0012\u0004\u0012\u00020c0lJ\u001c\u0010ì\u0001\u001a\u00020D2\b\u0010¢\u0001\u001a\u00030£\u00012\u0007\u0010í\u0001\u001a\u000204H\u0016J\u0013\u0010î\u0001\u001a\u00020D2\b\u0010¢\u0001\u001a\u00030£\u0001H\u0016J\u0013\u0010ï\u0001\u001a\u00020D2\b\u0010¢\u0001\u001a\u00030£\u0001H\u0016J\t\u0010ð\u0001\u001a\u00020\u0004H\u0016J\u000b\u0010ñ\u0001\u001a\u0004\u0018\u00010/H\u0016J\u0011\u0010ò\u0001\u001a\u00020\u00042\u0006\u0010b\u001a\u00020cH\u0016J\u0011\u0010ó\u0001\u001a\u00020\u00042\u0006\u0010b\u001a\u00020cH\u0016R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R \u0010#\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R,\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0%j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!`&8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R \u0010'\u001a\u0012\u0012\u0004\u0012\u00020\r0(j\b\u0012\u0004\u0012\u00020\r`)8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R \u0010*\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R \u0010+\u001a\u0012\u0012\u0004\u0012\u00020,0 j\b\u0012\u0004\u0012\u00020,`\"8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010-\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\"\u00100\u001a\u0004\u0018\u00010/2\b\u0010.\u001a\u0004\u0018\u00010/@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0002078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010:\u001a\u0002048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001e\u0010;\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010=\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010@\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010A\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010B\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010I\u001a\u0010\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020D\u0018\u00010JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR(\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020D\u0018\u00010JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010NR(\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020D\u0018\u00010JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010L\"\u0004\bT\u0010NR*\u0010U\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u000107\u0012\u0004\u0012\u00020D\u0018\u00010JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010L\"\u0004\bW\u0010N¨\u0006ô\u0001"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "Ltop/bogey/touch_tool/bean/action/ActionListener;", "Ltop/bogey/touch_tool/ui/blueprint/CardLayoutHelper$CardSizeProvider;", "gridSize", "", "measurer", "Ltop/bogey/touch_tool/ui/blueprint/engine/TextMeasurer;", "resolver", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintStringResolver;", "<init>", "(FLtop/bogey/touch_tool/ui/blueprint/engine/TextMeasurer;Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintStringResolver;)V", "unlockedValueAreaPinIds", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "layoutEngine", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardLayoutEngine;", "getLayoutEngine", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardLayoutEngine;", "spatialGrid", "Ltop/bogey/touch_tool/ui/blueprint/engine/SpatialHashGrid;", "getSpatialGrid", "()Ltop/bogey/touch_tool/ui/blueprint/engine/SpatialHashGrid;", "edgeCache", "Ltop/bogey/touch_tool/ui/blueprint/engine/EdgeGraphCache;", "getEdgeCache", "()Ltop/bogey/touch_tool/ui/blueprint/engine/EdgeGraphCache;", "commandStack", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintCommandStack;", "getCommandStack", "()Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintCommandStack;", "memoNodes", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "Lkotlin/collections/ArrayList;", "regularNodes", "nodeMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "selectedIds", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "netFlagCards", "netFlagPins", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "activeNetName", "value", "Ltop/bogey/touch_tool/bean/task/Task;", "currentTask", "getCurrentTask", "()Ltop/bogey/touch_tool/bean/task/Task;", "nextMemoZ", "", "nextRegularZ", "cachedAllBounds", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "allBoundsDirty", "", "minimapRevision", "pointHitCandidates", "netFlagQueryBox", "netFlagCandidates", "tileDirtyTmp", "tileDirtyOldTmp", "selectionDirtyTmp", "overlapCheckTmp", "onSceneMutated", "Lkotlin/Function0;", "", "getOnSceneMutated", "()Lkotlin/jvm/functions/Function0;", "setOnSceneMutated", "(Lkotlin/jvm/functions/Function0;)V", "onSelectionChanged", "Lkotlin/Function1;", "getOnSelectionChanged", "()Lkotlin/jvm/functions/Function1;", "setOnSelectionChanged", "(Lkotlin/jvm/functions/Function1;)V", "onPinLayoutDirty", "getOnPinLayoutDirty", "setOnPinLayoutDirty", "onCardRemoved", "getOnCardRemoved", "setOnCardRemoved", "onTileDirtyRect", "getOnTileDirtyRect", "setOnTileDirtyRect", "notifyCardTileDirty", "node", "includeEdges", "forceFlagPad", "dispose", "unbindAllActionListeners", "loadTask", AppUtil.TASK_DIR_NAME, "clearUndo", "createAndRegisterNode", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "runCheck", "resolveKind", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardKind;", "addAction", "recordUndo", "removeSelectedActions", "removeActions", "actionIds", "", "removeActionsInternal", "removeActionsInternal$touchtool_release", "restoreActionsInternal", "actions", "links", "Ltop/bogey/touch_tool/ui/blueprint/engine/LinkEndpointPair;", "restoreActionsInternal$touchtool_release", "applyMoveEntries", "entries", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardMoveEntry;", "useNew", "offsetSelectedCardsGrid", "dxGrid", "dyGrid", "applyMemoSize", "actionId", "gridW", "gridH", "refreshCard", "syncPositionsFromActions", "packGridPos", "", "x", "y", "unpackGridX", "packed", "unpackGridY", "captureCardPositions", "", "commitArrangedPositions", "beforePositions", "syncCardPositionFromAction", "syncSingleNodePosition", "syncSyncActions", "checkAllCards", "bringToFront", "hasHigherOverlappingCard", "setSelectionIncremental", "newIds", "", "selectSingle", "addSelected", "removeSelected", "clearSelection", "toggleCardsLock", "locked", "setCardLockedInternal", "setCardLockedInternal$touchtool_release", "cycleCardExpand", "setCardExpandInternal", "expandType", "Ltop/bogey/touch_tool/bean/action/Action$ExpandType;", "isValueAreaLocked", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "setValueAreaUnlocked", "pinId", "unlocked", "toggleValueAreaLock", "card", "pinNode", "connectPinsWithUndo", "pinA", "pinB", "connectLinksMapWithUndo", "targetPin", "linksMap", "restoreDetachedLinksSilent", "clearPinLinksWithUndo", "moveLinksWithUndo", "detachedFromPin", "detachedLinksMap", "newTargetPin", "collectSinglePinNetToClear", "out", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNetChange;", "refreshAffectedFromNetChanges", "changes", "setPinNetWithUndo", "newNetName", "renameNetWithUndo", "oldNetName", "convertDirectLinksToNetWithUndo", "netName", "convertNetToDirectLinksWithUndo", "applyNetMutation", "netChanges", "toRemoveLinks", "toAddLinks", "reverse", "applyNetMutation$touchtool_release", "refreshNetAffectedCards", "netNames", "", "excludeActionId", "alreadyRefreshed", "rebuildNetFlagIndex", "collectActionNetNames", "collectExistingSingleLinksToRemove", "applyLinkDiff", "toRemove", "toAdd", "applyLinkDiff$touchtool_release", "syncAfterLinkMutation", "a", "b", "hitTest", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintHitResult;", "wx", "wy", "editable", "checkLock", "findHitNetFlagPin", "findHitNetFlagInList", "pins", "hitTestCard", "hitTestPins", "lx", "ly", "findLinkableCardAt", "findLinkablePinAt", "findLinkablePinInList", "list", "computeAllCardsBounds", "computeSelectedCardsBounds", "getSelectedActions", "getSelectedActionsCopy", "onPinAdded", "index", "onPinRemoved", "onPinChanged", "getGridSize", "getTask", "getCardWidth", "getCardHeight", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintScene implements ActionListener, CardLayoutHelper.CardSizeProvider {
    public String activeNetName;
    boolean allBoundsDirty;
    public final BoxF cachedAllBounds;
    final BlueprintCommandStack commandStack;
    Task currentTask;
    final EdgeGraphCache edgeCache;
    public final float gridSize;
    final CardLayoutEngine layoutEngine;
    public final ArrayList<CardNode> memoNodes;
    public int minimapRevision;
    final ArrayList<CardNode> netFlagCandidates;
    public final ArrayList<CardNode> netFlagCards;
    public final ArrayList<PinNode> netFlagPins;
    final BoxF netFlagQueryBox;
    int nextMemoZ;
    int nextRegularZ;
    public final HashMap<String, CardNode> nodeMap;
    Function1<String, Unit> onCardRemoved;
    Function1<String, Unit> onPinLayoutDirty;
    Function0<Unit> onSceneMutated;
    Function1<Boolean, Unit> onSelectionChanged;
    Function1<BoxF, Unit> onTileDirtyRect;
    final ArrayList<CardNode> overlapCheckTmp;
    final ArrayList<CardNode> pointHitCandidates;
    public final ArrayList<CardNode> regularNodes;
    public final LinkedHashSet<String> selectedIds;
    final ArrayList<CardNode> selectionDirtyTmp;
    final SpatialHashGrid spatialGrid;
    final BoxF tileDirtyOldTmp;
    final BoxF tileDirtyTmp;
    public final HashSet<String> unlockedValueAreaPinIds;

    /* JADX INFO: compiled from: BlueprintScene.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 0)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Action.ExpandType.values().length];
            try {
                iArr[Action.ExpandType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Action.ExpandType.HALF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Action.ExpandType.FULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    final long packGridPos(int x, int y) {
        return (((long) y) & 4294967295L) | (((long) x) << 32);
    }

    final int unpackGridX(long packed) {
        return (int) (packed >> 32);
    }

    final int unpackGridY(long packed) {
        return (int) packed;
    }

    public BlueprintScene(float f, TextMeasurer measurer, BlueprintStringResolver resolver) {
        Intrinsics.checkNotNullParameter(measurer, "measurer");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.gridSize = f;
        this.unlockedValueAreaPinIds = new HashSet<>(8);
        this.layoutEngine = new CardLayoutEngine(measurer, resolver, new BlueprintScene$$ExternalSyntheticLambda4(this));
        this.spatialGrid = new SpatialHashGrid(24.0f * f);
        this.edgeCache = new EdgeGraphCache(f * 48.0f);
        this.commandStack = new BlueprintCommandStack(0, 1, null);
        this.memoNodes = new ArrayList<>(8);
        this.regularNodes = new ArrayList<>(64);
        this.nodeMap = new HashMap<>(64);
        this.selectedIds = new LinkedHashSet<>();
        this.netFlagCards = new ArrayList<>(32);
        this.netFlagPins = new ArrayList<>(32);
        this.activeNetName = "";
        this.nextMemoZ = 1;
        this.nextRegularZ = 1;
        this.cachedAllBounds = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.allBoundsDirty = true;
        this.pointHitCandidates = new ArrayList<>(16);
        this.netFlagQueryBox = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.netFlagCandidates = new ArrayList<>(16);
        this.tileDirtyTmp = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.tileDirtyOldTmp = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.selectionDirtyTmp = new ArrayList<>(16);
        this.overlapCheckTmp = new ArrayList<>(8);
    }

    public final CardLayoutEngine getLayoutEngine() {
        return this.layoutEngine;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean layoutEngine$lambda$0(BlueprintScene blueprintScene, String pinId) {
        Intrinsics.checkNotNullParameter(pinId, "pinId");
        return blueprintScene.unlockedValueAreaPinIds.contains(pinId);
    }

    public final SpatialHashGrid getSpatialGrid() {
        return this.spatialGrid;
    }

    public final EdgeGraphCache getEdgeCache() {
        return this.edgeCache;
    }

    public final BlueprintCommandStack getCommandStack() {
        return this.commandStack;
    }

    public final Task getCurrentTask() {
        return this.currentTask;
    }

    public final Function0<Unit> getOnSceneMutated() {
        return this.onSceneMutated;
    }

    public final void setOnSceneMutated(Function0<Unit> function0) {
        this.onSceneMutated = function0;
    }

    public final Function1<Boolean, Unit> getOnSelectionChanged() {
        return this.onSelectionChanged;
    }

    public final void setOnSelectionChanged(Function1<Boolean, Unit> function1) {
        this.onSelectionChanged = function1;
    }

    public final Function1<String, Unit> getOnPinLayoutDirty() {
        return this.onPinLayoutDirty;
    }

    public final void setOnPinLayoutDirty(Function1<String, Unit> function1) {
        this.onPinLayoutDirty = function1;
    }

    public final Function1<String, Unit> getOnCardRemoved() {
        return this.onCardRemoved;
    }

    public final void setOnCardRemoved(Function1<String, Unit> function1) {
        this.onCardRemoved = function1;
    }

    public final Function1<BoxF, Unit> getOnTileDirtyRect() {
        return this.onTileDirtyRect;
    }

    public final void setOnTileDirtyRect(Function1<BoxF, Unit> function1) {
        this.onTileDirtyRect = function1;
    }

    static /* synthetic */ void notifyCardTileDirty$default(BlueprintScene blueprintScene, CardNode cardNode, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        blueprintScene.notifyCardTileDirty(cardNode, z, z2);
    }

    final void notifyCardTileDirty(CardNode node, boolean includeEdges, boolean forceFlagPad) {
        Function1<BoxF, Unit> function1;
        float f;
        float f2;
        if (node.isMemo || (function1 = this.onTileDirtyRect) == null) {
            return;
        }
        if (forceFlagPad || node.hasVisibleNetFlags) {
            f = this.gridSize;
            f2 = 14.0f;
        } else {
            f = this.gridSize;
            f2 = 2.0f;
        }
        this.tileDirtyTmp.set(node.worldRect);
        float f3 = -(f * f2);
        this.tileDirtyTmp.inset(f3, f3);
        function1.invoke(this.tileDirtyTmp);
    }

    public final void dispose() {
        unbindAllActionListeners();
        this.memoNodes.clear();
        this.regularNodes.clear();
        this.nodeMap.clear();
        this.selectedIds.clear();
        this.netFlagCards.clear();
        this.netFlagPins.clear();
        this.unlockedValueAreaPinIds.clear();
        this.activeNetName = "";
        this.spatialGrid.clear();
        this.edgeCache.clear();
        this.commandStack.clear();
        this.cachedAllBounds.setEmpty();
        this.allBoundsDirty = true;
        this.minimapRevision++;
        Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
        if (function1 != null) {
            function1.invoke(null);
        }
        this.currentTask = null;
    }

    final void unbindAllActionListeners() {
        for (CardNode cardNode : this.nodeMap.values()) {
            Intrinsics.checkNotNullExpressionValue(cardNode, "next(...)");
            cardNode.action.removeListener(this);
        }
    }

    public static /* synthetic */ void loadTask$default(BlueprintScene blueprintScene, Task task, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        blueprintScene.loadTask(task, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void loadTask(Task task, boolean clearUndo) {
        Intrinsics.checkNotNullParameter(task, "task");
        unbindAllActionListeners();
        this.memoNodes.clear();
        this.regularNodes.clear();
        this.nodeMap.clear();
        this.selectedIds.clear();
        this.netFlagCards.clear();
        this.netFlagPins.clear();
        this.unlockedValueAreaPinIds.clear();
        this.activeNetName = "";
        this.spatialGrid.clear();
        this.edgeCache.clear();
        if (clearUndo) {
            this.commandStack.clear();
        }
        this.currentTask = task;
        task.invalidateNetIndex();
        this.nextMemoZ = 1;
        this.nextRegularZ = 1;
        List<Action> actions = task.getActions();
        int size = actions.size();
        for (int i = 0; i < size; i++) {
            Action action = actions.get(i);
            if (action != null) {
                if (action instanceof SyncAction) {
                    ((SyncAction) action).sync(task);
                }
                createAndRegisterNode(task, action, true);
            }
        }
        this.edgeCache.rebuildAll(this);
        rebuildNetFlagIndex();
        this.allBoundsDirty = true;
        this.minimapRevision++;
        Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
        if (function1 != null) {
            function1.invoke(null);
        }
        Function1<Boolean, Unit> function2 = this.onSelectionChanged;
        if (function2 != null) {
            function2.invoke(false);
        }
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    final CardNode createAndRegisterNode(Task task, Action action, boolean runCheck) {
        CardNode cardNode = new CardNode(action, resolveKind(action));
        if (cardNode.isMemo) {
            int i = this.nextMemoZ;
            this.nextMemoZ = i + 1;
            cardNode.zOrder = i;
            this.memoNodes.add(cardNode);
        } else {
            int i2 = this.nextRegularZ;
            this.nextRegularZ = i2 + 1;
            cardNode.zOrder = i2;
            this.regularNodes.add(cardNode);
        }
        this.nodeMap.put(cardNode.actionId, cardNode);
        this.layoutEngine.layoutCard(task, cardNode, this.gridSize, runCheck);
        this.spatialGrid.insert(cardNode);
        this.allBoundsDirty = true;
        action.addListener(this);
        return cardNode;
    }

    final CardKind resolveKind(Action action) {
        return CardLayoutEngineKt.resolveCardKindByActionType(action);
    }

    public static /* synthetic */ CardNode addAction$default(BlueprintScene blueprintScene, Action action, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return blueprintScene.addAction(action, z);
    }

    public final CardNode addAction(Action action, boolean recordUndo) {
        Intrinsics.checkNotNullParameter(action, "action");
        Task task = this.currentTask;
        if (task == null) {
            return null;
        }
        if (action.hasFlag(1) && !task.getActions((Class<? extends Action>) action.getClass()).isEmpty()) {
            return null;
        }
        if (action instanceof SyncAction) {
            if (action.hasFlag(2)) {
                List<Action> actions = task.getActions((Class<? extends Action>) action.getClass());
                if (!actions.isEmpty()) {
                    Action actionNewCopy = actions.get(0).newCopy();
                    actionNewCopy.setPos(action.getPos());
                    action = actionNewCopy;
                }
            }
            Intrinsics.checkNotNull(action, "null cannot be cast to non-null type top.bogey.touch_tool.bean.action.parent.SyncAction");
            ((SyncAction) action).sync(task);
        }
        task.addAction(action);
        Set<String> setCollectActionNetNames = collectActionNetNames(action);
        if (!setCollectActionNetNames.isEmpty()) {
            task.invalidateNetIndex();
        }
        CardNode cardNodeCreateAndRegisterNode = createAndRegisterNode(task, action, true);
        if (!setCollectActionNetNames.isEmpty()) {
            refreshNetAffectedCards$default(this, setCollectActionNetNames, cardNodeCreateAndRegisterNode.actionId, null, 4, null);
        }
        this.edgeCache.syncCardTopology(this, cardNodeCreateAndRegisterNode.actionId);
        rebuildNetFlagIndex();
        this.minimapRevision++;
        notifyCardTileDirty(cardNodeCreateAndRegisterNode, true, true);
        if (recordUndo) {
            this.commandStack.push(new AddActionsCommand(CollectionsKt.listOf(action)));
        }
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
        return cardNodeCreateAndRegisterNode;
    }

    public final boolean removeSelectedActions() {
        if (this.selectedIds.isEmpty()) {
            return false;
        }
        return removeActions(new ArrayList(this.selectedIds), true);
    }

    public static /* synthetic */ boolean removeActions$default(BlueprintScene blueprintScene, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return blueprintScene.removeActions(list, z);
    }

    public final boolean removeActions(List<String> actionIds, boolean recordUndo) {
        Intrinsics.checkNotNullParameter(actionIds, "actionIds");
        int i = 0;
        if (this.currentTask == null || actionIds.isEmpty()) {
            return false;
        }
        new HashSet(actionIds);
        ArrayList arrayList = new ArrayList(actionIds.size());
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator<String> it = actionIds.iterator();
        while (it.hasNext()) {
            String next = it.next();
            CardNode cardNode = this.nodeMap.get(next);
            if (cardNode != null) {
                arrayList.add(cardNode.action);
                List<Pin> pins = cardNode.action.getPins();
                int size = pins.size();
                int i2 = i;
                while (i2 < size) {
                    Pin pin = pins.get(i2);
                    if (pin != null) {
                        Map<String, String> links = pin.getLinks();
                        Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
                        for (Map.Entry<String, String> entry : links.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            String str = pin.isOut() ? next : value;
                            String id = pin.isOut() ? pin.getId() : key;
                            if (!pin.isOut()) {
                                value = next;
                            }
                            if (!pin.isOut()) {
                                key = pin.getId();
                            }
                            Iterator<String> it2 = it;
                            String str2 = next;
                            List<Pin> list = pins;
                            if (hashSet.add(str + ":" + id + "->" + value + ":" + key)) {
                                Intrinsics.checkNotNull(str);
                                Intrinsics.checkNotNull(id);
                                Intrinsics.checkNotNull(value);
                                Intrinsics.checkNotNull(key);
                                arrayList2.add(new LinkEndpointPair(str, id, value, key));
                            }
                            it = it2;
                            next = str2;
                            pins = list;
                        }
                    }
                    i2++;
                    it = it;
                    next = next;
                    pins = pins;
                    i = 0;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        boolean zRemoveActionsInternal$touchtool_release = removeActionsInternal$touchtool_release(actionIds, false);
        if (zRemoveActionsInternal$touchtool_release && recordUndo) {
            this.commandStack.push(new RemoveActionsCommand(arrayList, arrayList2));
        }
        return zRemoveActionsInternal$touchtool_release;
    }

    public final boolean removeActionsInternal$touchtool_release(List<String> actionIds, boolean recordUndo) {
        Function1<Boolean, Unit> function1;
        Intrinsics.checkNotNullParameter(actionIds, "actionIds");
        Task task = this.currentTask;
        if (task == null) {
            return false;
        }
        HashSet hashSet = new HashSet();
        boolean z = false;
        boolean z2 = false;
        for (String str : actionIds) {
            CardNode cardNodeRemove = this.nodeMap.remove(str);
            if (cardNodeRemove != null) {
                notifyCardTileDirty(cardNodeRemove, true, true);
                hashSet.addAll(collectActionNetNames(cardNodeRemove.action));
                cardNodeRemove.action.removeListener(this);
                List<Pin> pins = cardNodeRemove.action.getPins();
                int size = pins.size();
                for (int i = 0; i < size; i++) {
                    pins.get(i).clearLinks(task);
                }
                task.removeAction(str);
                this.spatialGrid.remove(cardNodeRemove);
                (cardNodeRemove.isMemo ? this.memoNodes : this.regularNodes).remove(cardNodeRemove);
                if (this.selectedIds.remove(str)) {
                    z2 = true;
                }
                this.edgeCache.syncCardTopology(this, str);
                Function1<String, Unit> function2 = this.onCardRemoved;
                if (function2 != null) {
                    function2.invoke(str);
                }
                z = true;
            }
        }
        HashSet hashSet2 = hashSet;
        if (!hashSet2.isEmpty()) {
            task.invalidateNetIndex();
            refreshNetAffectedCards$default(this, hashSet2, null, null, 6, null);
            if (this.activeNetName.length() > 0 && task.getPinsByNetName(this.activeNetName).isEmpty()) {
                this.activeNetName = "";
            }
        }
        if (z) {
            rebuildNetFlagIndex();
        }
        if (z2 && (function1 = this.onSelectionChanged) != null) {
            function1.invoke(Boolean.valueOf(!this.selectedIds.isEmpty()));
        }
        if (z) {
            this.allBoundsDirty = true;
            this.minimapRevision++;
            Function0<Unit> function0 = this.onSceneMutated;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return z;
    }

    public final void restoreActionsInternal$touchtool_release(List<? extends Action> actions, List<LinkEndpointPair> links) {
        CardNode cardNode;
        Pin pinById;
        Pin pinById2;
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(links, "links");
        Task task = this.currentTask;
        if (task == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        List<? extends Action> list = actions;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Action action = actions.get(i);
            if (!this.nodeMap.containsKey(action.getId())) {
                List<Pin> pins = action.getPins();
                int size2 = pins.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    pins.get(i2).getLinks().clear();
                }
                hashSet.addAll(collectActionNetNames(action));
                task.addAction(action);
                createAndRegisterNode(task, action, true);
            }
        }
        int size3 = links.size();
        for (int i3 = 0; i3 < size3; i3++) {
            LinkEndpointPair linkEndpointPair = links.get(i3);
            CardNode cardNode2 = this.nodeMap.get(linkEndpointPair.getOutActionId());
            if (cardNode2 != null && (cardNode = this.nodeMap.get(linkEndpointPair.getInActionId())) != null && (pinById = cardNode2.action.getPinById(linkEndpointPair.getOutPinId())) != null && (pinById2 = cardNode.action.getPinById(linkEndpointPair.getInPinId())) != null) {
                pinById.directAddLink(pinById2);
                pinById2.directAddLink(pinById);
            }
        }
        HashSet hashSet2 = hashSet;
        if (!hashSet2.isEmpty()) {
            task.invalidateNetIndex();
        }
        int size4 = list.size();
        for (int i4 = 0; i4 < size4; i4++) {
            String id = actions.get(i4).getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            refreshCard(id, true);
            EdgeGraphCache edgeGraphCache = this.edgeCache;
            String id2 = actions.get(i4).getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            edgeGraphCache.syncCardTopology(this, id2);
        }
        if (!hashSet2.isEmpty()) {
            refreshNetAffectedCards$default(this, hashSet2, null, null, 6, null);
        }
        rebuildNetFlagIndex();
        this.minimapRevision++;
        Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
        if (function1 != null) {
            function1.invoke(null);
        }
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void applyMoveEntries(List<CardMoveEntry> entries, boolean useNew) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Task task = this.currentTask;
        int size = entries.size();
        for (int i = 0; i < size; i++) {
            CardMoveEntry cardMoveEntry = entries.get(i);
            CardNode cardNode = this.nodeMap.get(cardMoveEntry.getActionId());
            if (cardNode != null) {
                int newX = useNew ? cardMoveEntry.getNewX() : cardMoveEntry.getOldX();
                int newY = useNew ? cardMoveEntry.getNewY() : cardMoveEntry.getOldY();
                cardNode.action.setPos(newX, newY);
                float f = (newX * this.gridSize) - cardNode.worldRect.left;
                float f2 = (newY * this.gridSize) - cardNode.worldRect.top;
                if (f != 0.0f || f2 != 0.0f) {
                    cardNode.worldRect.offset(f, f2);
                    this.spatialGrid.update(cardNode);
                    this.edgeCache.markCardEdgesDirty(cardNode.actionId);
                    if (task != null) {
                        this.layoutEngine.updateNetFlags(task, cardNode, this.gridSize);
                    }
                }
                cardNode.posText = newX + "," + newY;
                cardNode.renderVersion++;
            }
        }
        this.allBoundsDirty = true;
        this.minimapRevision++;
        Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
        if (function1 != null) {
            function1.invoke(null);
        }
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void offsetSelectedCardsGrid(int dxGrid, int dyGrid) {
        if (dxGrid == 0 && dyGrid == 0) {
            return;
        }
        float f = this.gridSize;
        float f2 = dxGrid * f;
        float f3 = dyGrid * f;
        Iterator<String> it = this.selectedIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            CardNode cardNode = this.nodeMap.get(str);
            if (cardNode != null && !cardNode.action.isLocked()) {
                Point pos = cardNode.action.getPos();
                pos.x += dxGrid;
                pos.y += dyGrid;
                cardNode.worldRect.offset(f2, f3);
                for (PinNode pinNode : cardNode.pinNodeMap.values()) {
                    Intrinsics.checkNotNullExpressionValue(pinNode, "next(...)");
                    PinNode pinNode2 = pinNode;
                    if (!pinNode2.netFlagWorldRect.isEmpty()) {
                        pinNode2.netFlagWorldRect.offset(f2, f3);
                    }
                }
                cardNode.posText = pos.x + "," + pos.y;
                cardNode.renderVersion++;
                this.spatialGrid.update(cardNode);
                this.edgeCache.markCardEdgesDirty(str);
            }
        }
        this.allBoundsDirty = true;
        this.minimapRevision++;
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void applyMemoSize(String actionId, int gridW, int gridH) {
        CardNode cardNode;
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Task task = this.currentTask;
        if (task == null || (cardNode = this.nodeMap.get(actionId)) == null) {
            return;
        }
        Action action = cardNode.action;
        ShowTextAction showTextAction = action instanceof ShowTextAction ? (ShowTextAction) action : null;
        if (showTextAction == null) {
            return;
        }
        showTextAction.getSize().x = Math.max(10, gridW);
        showTextAction.getSize().y = Math.max(10, gridH);
        this.layoutEngine.layoutCard(task, cardNode, this.gridSize, false);
        this.spatialGrid.update(cardNode);
        this.allBoundsDirty = true;
        this.minimapRevision++;
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static /* synthetic */ void refreshCard$default(BlueprintScene blueprintScene, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        blueprintScene.refreshCard(str, z);
    }

    public final void refreshCard(String actionId, boolean runCheck) {
        CardNode cardNode;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Task task = this.currentTask;
        if (task == null || (cardNode = this.nodeMap.get(actionId)) == null) {
            return;
        }
        if (cardNode.hasVisibleNetFlags) {
            f = this.gridSize;
            f2 = 14.0f;
        } else {
            f = this.gridSize;
            f2 = 2.0f;
        }
        this.tileDirtyOldTmp.set(cardNode.worldRect);
        float f3 = -(f * f2);
        this.tileDirtyOldTmp.inset(f3, f3);
        this.layoutEngine.layoutCard(task, cardNode, this.gridSize, runCheck);
        this.spatialGrid.update(cardNode);
        this.edgeCache.markCardEdgesDirty(actionId);
        rebuildNetFlagIndex();
        this.allBoundsDirty = true;
        this.minimapRevision++;
        Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
        if (function1 != null) {
            function1.invoke(this.tileDirtyOldTmp);
        }
        notifyCardTileDirty(cardNode, true, true);
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void syncPositionsFromActions() {
        Task task = this.currentTask;
        boolean z = false;
        for (CardNode cardNode : this.nodeMap.values()) {
            Intrinsics.checkNotNullExpressionValue(cardNode, "next(...)");
            if (syncSingleNodePosition(task, cardNode)) {
                z = true;
            }
        }
        if (z) {
            this.allBoundsDirty = true;
            this.minimapRevision++;
            Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
            if (function1 != null) {
                function1.invoke(null);
            }
            Function0<Unit> function0 = this.onSceneMutated;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final Map<String, Long> captureCardPositions() {
        HashMap map = new HashMap(this.nodeMap.size());
        for (CardNode cardNode : this.nodeMap.values()) {
            Intrinsics.checkNotNullExpressionValue(cardNode, "next(...)");
            CardNode cardNode2 = cardNode;
            Point pos = cardNode2.action.getPos();
            map.put(cardNode2.actionId, Long.valueOf(packGridPos(pos.x, pos.y)));
        }
        return map;
    }

    public final int commitArrangedPositions(Map<String, Long> beforePositions) {
        Long l;
        Task task = this.currentTask;
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (CardNode cardNode : this.nodeMap.values()) {
            Intrinsics.checkNotNullExpressionValue(cardNode, "next(...)");
            CardNode cardNode2 = cardNode;
            if (syncSingleNodePosition(task, cardNode2)) {
                z = true;
            }
            if (beforePositions != null && (l = beforePositions.get(cardNode2.actionId)) != null) {
                long jLongValue = l.longValue();
                int iUnpackGridX = unpackGridX(jLongValue);
                int iUnpackGridY = unpackGridY(jLongValue);
                Point pos = cardNode2.action.getPos();
                if (iUnpackGridX != pos.x || iUnpackGridY != pos.y) {
                    arrayList.add(new CardMoveEntry(cardNode2.actionId, iUnpackGridX, iUnpackGridY, pos.x, pos.y));
                }
            }
        }
        if (z || !arrayList.isEmpty()) {
            this.allBoundsDirty = true;
            this.minimapRevision++;
            Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
            if (function1 != null) {
                function1.invoke(null);
            }
            Function0<Unit> function0 = this.onSceneMutated;
            if (function0 != null) {
                function0.invoke();
            }
        }
        if (!arrayList.isEmpty()) {
            this.commandStack.push(new MoveCardsCommand(arrayList));
        }
        return arrayList.size();
    }

    public final void syncCardPositionFromAction(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        CardNode cardNode = this.nodeMap.get(actionId);
        if (cardNode == null) {
            return;
        }
        Point pos = cardNode.action.getPos();
        if (pos.x * this.gridSize != cardNode.worldRect.left || pos.y * this.gridSize != cardNode.worldRect.top) {
            notifyCardTileDirty$default(this, cardNode, true, false, 4, null);
        }
        if (syncSingleNodePosition(this.currentTask, cardNode)) {
            this.allBoundsDirty = true;
            this.minimapRevision++;
            notifyCardTileDirty$default(this, cardNode, true, false, 4, null);
            Function0<Unit> function0 = this.onSceneMutated;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    final boolean syncSingleNodePosition(Task task, CardNode node) {
        Point pos = node.action.getPos();
        float f = pos.x * this.gridSize;
        float f2 = pos.y * this.gridSize;
        float f3 = f - node.worldRect.left;
        float f4 = f2 - node.worldRect.top;
        if (f3 == 0.0f && f4 == 0.0f) {
            return false;
        }
        node.worldRect.offset(f3, f4);
        this.spatialGrid.update(node);
        this.edgeCache.markCardEdgesDirty(node.actionId);
        if (task != null) {
            this.layoutEngine.updateNetFlags(task, node, this.gridSize);
        }
        node.posText = pos.x + "," + pos.y;
        node.renderVersion++;
        return true;
    }

    public final void syncSyncActions() {
        Task task = this.currentTask;
        if (task == null) {
            return;
        }
        task.invalidateNetIndex();
        for (CardNode cardNode : this.nodeMap.values()) {
            Intrinsics.checkNotNullExpressionValue(cardNode, "next(...)");
            CardNode cardNode2 = cardNode;
            PinListener pinListener = cardNode2.action;
            if (pinListener instanceof SyncAction) {
                ((SyncAction) pinListener).sync(task);
                this.layoutEngine.layoutCard(task, cardNode2, this.gridSize, true);
                this.spatialGrid.update(cardNode2);
                this.edgeCache.markCardEdgesDirty(cardNode2.actionId);
            }
        }
        rebuildNetFlagIndex();
        this.allBoundsDirty = true;
        this.minimapRevision++;
        Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
        if (function1 != null) {
            function1.invoke(null);
        }
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final int checkAllCards() {
        Task task = this.currentTask;
        int i = 0;
        if (task == null) {
            return 0;
        }
        task.invalidateNetIndex();
        for (CardNode cardNode : this.nodeMap.values()) {
            Intrinsics.checkNotNullExpressionValue(cardNode, "next(...)");
            CardNode cardNode2 = cardNode;
            this.layoutEngine.layoutCard(task, cardNode2, this.gridSize, true);
            this.spatialGrid.update(cardNode2);
            if (cardNode2.errorSeverity >= 3) {
                i++;
            }
        }
        rebuildNetFlagIndex();
        this.minimapRevision++;
        Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
        if (function1 != null) {
            function1.invoke(null);
        }
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
        return i;
    }

    public final void bringToFront(CardNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.isMemo) {
            if (this.memoNodes.isEmpty()) {
                return;
            }
            ArrayList<CardNode> arrayList = this.memoNodes;
            if (arrayList.get(arrayList.size() - 1) == node) {
                return;
            }
            boolean zHasHigherOverlappingCard = hasHigherOverlappingCard(node);
            this.memoNodes.remove(node);
            this.memoNodes.add(node);
            int i = this.nextMemoZ;
            this.nextMemoZ = i + 1;
            node.zOrder = i;
            if (zHasHigherOverlappingCard) {
                notifyCardTileDirty$default(this, node, false, false, 4, null);
                return;
            }
            return;
        }
        if (this.regularNodes.isEmpty()) {
            return;
        }
        ArrayList<CardNode> arrayList2 = this.regularNodes;
        if (arrayList2.get(arrayList2.size() - 1) == node) {
            return;
        }
        boolean zHasHigherOverlappingCard2 = hasHigherOverlappingCard(node);
        this.regularNodes.remove(node);
        this.regularNodes.add(node);
        int i2 = this.nextRegularZ;
        this.nextRegularZ = i2 + 1;
        node.zOrder = i2;
        if (zHasHigherOverlappingCard2) {
            notifyCardTileDirty$default(this, node, false, false, 4, null);
        }
    }

    final boolean hasHigherOverlappingCard(CardNode node) {
        boolean z = true;
        if (node.isMemo) {
            int size = this.memoNodes.size();
            for (int i = 0; i < size; i++) {
                CardNode cardNode = this.memoNodes.get(i);
                Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
                CardNode cardNode2 = cardNode;
                if (cardNode2 != node && cardNode2.zOrder > node.zOrder && cardNode2.worldRect.intersects(node.worldRect)) {
                    return true;
                }
            }
            return false;
        }
        this.spatialGrid.queryRect(node.worldRect, this.overlapCheckTmp);
        int size2 = this.overlapCheckTmp.size();
        for (int i2 = 0; i2 < size2; i2++) {
            CardNode cardNode3 = this.overlapCheckTmp.get(i2);
            Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
            CardNode cardNode4 = cardNode3;
            if (cardNode4 != node && !cardNode4.isMemo && cardNode4.zOrder > node.zOrder && cardNode4.worldRect.intersects(node.worldRect)) {
                this.overlapCheckTmp.clear();
                return z;
            }
        }
        z = false;
        this.overlapCheckTmp.clear();
        return z;
    }

    public final boolean setSelectionIncremental(Set<String> newIds) {
        Intrinsics.checkNotNullParameter(newIds, "newIds");
        this.selectionDirtyTmp.clear();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.selectedIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            if (!newIds.contains(str)) {
                arrayList.add(str);
            }
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            Object obj = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            String str2 = (String) obj;
            this.selectedIds.remove(str2);
            CardNode cardNode = this.nodeMap.get(str2);
            if (cardNode != null) {
                cardNode.selected = false;
                cardNode.renderVersion++;
                if (this.selectionDirtyTmp.size() <= 16) {
                    this.selectionDirtyTmp.add(cardNode);
                }
            }
            i++;
            z = true;
        }
        for (String str3 : newIds) {
            if (this.selectedIds.add(str3)) {
                CardNode cardNode2 = this.nodeMap.get(str3);
                if (cardNode2 != null) {
                    cardNode2.selected = true;
                    cardNode2.renderVersion++;
                    if (this.selectionDirtyTmp.size() <= 16) {
                        this.selectionDirtyTmp.add(cardNode2);
                    }
                }
                z = true;
            }
        }
        if (z) {
            if (this.selectionDirtyTmp.size() <= 16) {
                int size2 = this.selectionDirtyTmp.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    CardNode cardNode3 = this.selectionDirtyTmp.get(i2);
                    Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
                    notifyCardTileDirty$default(this, cardNode3, true, false, 4, null);
                }
            } else {
                Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
                if (function1 != null) {
                    function1.invoke(null);
                }
            }
            this.minimapRevision++;
            Function1<Boolean, Unit> function2 = this.onSelectionChanged;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(!this.selectedIds.isEmpty()));
            }
        }
        this.selectionDirtyTmp.clear();
        return z;
    }

    public final void selectSingle(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        HashSet hashSet = new HashSet(1);
        hashSet.add(actionId);
        setSelectionIncremental(hashSet);
    }

    public final void addSelected(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        if (this.selectedIds.add(actionId)) {
            CardNode cardNode = this.nodeMap.get(actionId);
            if (cardNode != null) {
                cardNode.selected = true;
                cardNode.renderVersion++;
                notifyCardTileDirty$default(this, cardNode, true, false, 4, null);
            }
            this.minimapRevision++;
            Function1<Boolean, Unit> function1 = this.onSelectionChanged;
            if (function1 != null) {
                function1.invoke(true);
            }
        }
    }

    public final boolean removeSelected(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        if (!this.selectedIds.remove(actionId)) {
            return false;
        }
        CardNode cardNode = this.nodeMap.get(actionId);
        if (cardNode != null) {
            cardNode.selected = false;
            cardNode.renderVersion++;
            notifyCardTileDirty$default(this, cardNode, true, false, 4, null);
        }
        this.minimapRevision++;
        Function1<Boolean, Unit> function1 = this.onSelectionChanged;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(!this.selectedIds.isEmpty()));
        }
        return true;
    }

    public final void clearSelection() {
        Function1<BoxF, Unit> function1;
        if (this.selectedIds.isEmpty()) {
            return;
        }
        boolean z = this.selectedIds.size() > 16;
        Iterator<String> it = this.selectedIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            CardNode cardNode = this.nodeMap.get(next);
            if (cardNode != null) {
                cardNode.selected = false;
                cardNode.renderVersion++;
                if (!z) {
                    notifyCardTileDirty$default(this, cardNode, true, false, 4, null);
                }
            }
        }
        if (z && (function1 = this.onTileDirtyRect) != null) {
            function1.invoke(null);
        }
        this.selectedIds.clear();
        this.minimapRevision++;
        Function1<Boolean, Unit> function2 = this.onSelectionChanged;
        if (function2 != null) {
            function2.invoke(false);
        }
    }

    public final void toggleCardsLock(List<? extends Action> actions, boolean locked) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        if (actions.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(actions.size());
        ArrayList arrayList2 = new ArrayList(actions.size());
        int size = actions.size();
        for (int i = 0; i < size; i++) {
            Action action = actions.get(i);
            arrayList.add(action.getId());
            arrayList2.add(Boolean.valueOf(action.isLocked()));
            String id = action.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            setCardLockedInternal$touchtool_release(id, locked);
        }
        this.commandStack.push(new ToggleLockCommand(arrayList, arrayList2, locked));
    }

    public final void setCardLockedInternal$touchtool_release(String actionId, boolean locked) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        CardNode cardNode = this.nodeMap.get(actionId);
        if (cardNode == null) {
            return;
        }
        cardNode.action.setLocked(locked);
        cardNode.locked = locked;
        int size = cardNode.buttons.size();
        for (int i = 0; i < size; i++) {
            CardButtonHit cardButtonHit = cardNode.buttons.get(i);
            Intrinsics.checkNotNullExpressionValue(cardButtonHit, "get(...)");
            CardButtonHit cardButtonHit2 = cardButtonHit;
            if (cardButtonHit2.kind == CardButtonKind.LOCK) {
                cardButtonHit2.active = locked;
            }
        }
        cardNode.renderVersion++;
        notifyCardTileDirty$default(this, cardNode, false, false, 4, null);
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void cycleCardExpand(CardNode node) {
        Action.ExpandType expandType;
        Intrinsics.checkNotNullParameter(node, "node");
        Action.ExpandType expandType2 = node.action.getExpandType();
        int i = expandType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[expandType2.ordinal()];
        if (i == -1) {
            expandType = Action.ExpandType.FULL;
        } else if (i == 1) {
            expandType = node.action.canExpand() ? Action.ExpandType.HALF : Action.ExpandType.FULL;
        } else if (i == 2) {
            expandType = Action.ExpandType.FULL;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            expandType = Action.ExpandType.NONE;
        }
        if (expandType2 == expandType) {
            return;
        }
        setCardExpandInternal(node.actionId, expandType);
        BlueprintCommandStack blueprintCommandStack = this.commandStack;
        String str = node.actionId;
        Intrinsics.checkNotNull(expandType2);
        blueprintCommandStack.push(new ExpandCardCommand(str, expandType2, expandType));
    }

    public final void setCardExpandInternal(String actionId, Action.ExpandType expandType) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(expandType, "expandType");
        CardNode cardNode = this.nodeMap.get(actionId);
        if (cardNode == null) {
            return;
        }
        if (expandType == Action.ExpandType.HALF && !cardNode.action.canExpand()) {
            expandType = Action.ExpandType.FULL;
        }
        cardNode.action.setExpandType(expandType);
        refreshCard(actionId, false);
    }

    public final boolean isValueAreaLocked(Pin pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        PinValueArea pinValueArea = (PinValueArea) pin.getValue();
        if (pinValueArea == null) {
            return true;
        }
        if (pinValueArea.getMin() != pinValueArea.getMax()) {
            this.unlockedValueAreaPinIds.remove(pin.getId());
            return false;
        }
        return !this.unlockedValueAreaPinIds.contains(pin.getId());
    }

    public final void setValueAreaUnlocked(String pinId, boolean unlocked) {
        Intrinsics.checkNotNullParameter(pinId, "pinId");
        if (unlocked) {
            this.unlockedValueAreaPinIds.add(pinId);
        } else {
            this.unlockedValueAreaPinIds.remove(pinId);
        }
    }

    public final boolean toggleValueAreaLock(CardNode card, PinNode pinNode) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        Pin pin = pinNode.pin;
        PinValueArea pinValueArea = (PinValueArea) pin.getValue();
        boolean z = true;
        if (pinValueArea == null) {
            return true;
        }
        if (isValueAreaLocked(pin)) {
            this.unlockedValueAreaPinIds.add(pin.getId());
            z = false;
        } else {
            this.unlockedValueAreaPinIds.remove(pin.getId());
            if (pinValueArea.getMin() != pinValueArea.getMax()) {
                pinValueArea.setMax(pinValueArea.getMin());
                Task task = this.currentTask;
                if (task != null) {
                    pin.notifyValueUpdated(task);
                }
            }
        }
        refreshCard(card.actionId, false);
        return z;
    }

    public final boolean connectPinsWithUndo(Pin pinA, Pin pinB) {
        Intrinsics.checkNotNullParameter(pinA, "pinA");
        Intrinsics.checkNotNullParameter(pinB, "pinB");
        Task task = this.currentTask;
        if (task == null || !pinA.linkAble(pinB)) {
            return false;
        }
        Pin pin = pinA.isOut() ? pinA : pinB;
        Pin pin2 = pinA.isOut() ? pinB : pinA;
        ArrayList<LinkEndpointPair> arrayList = new ArrayList<>();
        ArrayList<PinNetChange> arrayList2 = new ArrayList<>();
        collectExistingSingleLinksToRemove(pin, arrayList);
        collectExistingSingleLinksToRemove(pin2, arrayList);
        collectSinglePinNetToClear(pin, arrayList2);
        collectSinglePinNetToClear(pin2, arrayList2);
        pinA.mutualAddLink(task, pinB);
        String ownerId = pin.getOwnerId();
        Intrinsics.checkNotNullExpressionValue(ownerId, "getOwnerId(...)");
        String id = pin.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String ownerId2 = pin2.getOwnerId();
        Intrinsics.checkNotNullExpressionValue(ownerId2, "getOwnerId(...)");
        String id2 = pin2.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        List<LinkEndpointPair> listListOf = CollectionsKt.listOf(new LinkEndpointPair(ownerId, id, ownerId2, id2));
        ArrayList<LinkEndpointPair> arrayList3 = arrayList;
        ArrayList<PinNetChange> arrayList4 = arrayList2;
        this.commandStack.push(new LinkMutationCommand(arrayList3, listListOf, arrayList4));
        syncAfterLinkMutation(arrayList3, listListOf);
        if (arrayList2.isEmpty()) {
            return true;
        }
        refreshAffectedFromNetChanges(arrayList4);
        return true;
    }

    public final boolean connectLinksMapWithUndo(Pin targetPin, Map<String, String> linksMap) {
        Pin pinById;
        Intrinsics.checkNotNullParameter(targetPin, "targetPin");
        Intrinsics.checkNotNullParameter(linksMap, "linksMap");
        Task task = this.currentTask;
        if (task == null || linksMap.isEmpty()) {
            return false;
        }
        ArrayList<LinkEndpointPair> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<PinNetChange> arrayList3 = new ArrayList<>();
        collectExistingSingleLinksToRemove(targetPin, arrayList);
        collectSinglePinNetToClear(targetPin, arrayList3);
        for (Map.Entry<String, String> entry : linksMap.entrySet()) {
            String key = entry.getKey();
            Action action = task.getAction(entry.getValue());
            if (action != null && (pinById = action.getPinById(key)) != null && targetPin.linkAble(pinById)) {
                collectExistingSingleLinksToRemove(pinById, arrayList);
                collectSinglePinNetToClear(pinById, arrayList3);
                targetPin.mutualAddLink(task, pinById);
                if (targetPin.isOut()) {
                    String ownerId = targetPin.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId, "getOwnerId(...)");
                    String id = targetPin.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    String ownerId2 = pinById.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId2, "getOwnerId(...)");
                    String id2 = pinById.getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                    arrayList2.add(new LinkEndpointPair(ownerId, id, ownerId2, id2));
                } else {
                    String ownerId3 = pinById.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId3, "getOwnerId(...)");
                    String id3 = pinById.getId();
                    Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                    String ownerId4 = targetPin.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId4, "getOwnerId(...)");
                    String id4 = targetPin.getId();
                    Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                    arrayList2.add(new LinkEndpointPair(ownerId3, id3, ownerId4, id4));
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        ArrayList<LinkEndpointPair> arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        ArrayList<PinNetChange> arrayList6 = arrayList3;
        this.commandStack.push(new LinkMutationCommand(arrayList4, arrayList5, arrayList6));
        syncAfterLinkMutation(arrayList4, arrayList5);
        if (arrayList3.isEmpty()) {
            return true;
        }
        refreshAffectedFromNetChanges(arrayList6);
        return true;
    }

    public final boolean restoreDetachedLinksSilent(Pin targetPin, Map<String, String> linksMap) {
        Pin pinById;
        Intrinsics.checkNotNullParameter(targetPin, "targetPin");
        Intrinsics.checkNotNullParameter(linksMap, "linksMap");
        Task task = this.currentTask;
        if (task == null || linksMap.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(linksMap.size());
        for (Map.Entry<String, String> entry : linksMap.entrySet()) {
            String key = entry.getKey();
            Action action = task.getAction(entry.getValue());
            if (action != null && (pinById = action.getPinById(key)) != null && targetPin.linkAble(pinById)) {
                targetPin.mutualAddLink(task, pinById);
                if (targetPin.isOut()) {
                    String ownerId = targetPin.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId, "getOwnerId(...)");
                    String id = targetPin.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    String ownerId2 = pinById.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId2, "getOwnerId(...)");
                    String id2 = pinById.getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                    arrayList.add(new LinkEndpointPair(ownerId, id, ownerId2, id2));
                } else {
                    String ownerId3 = pinById.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId3, "getOwnerId(...)");
                    String id3 = pinById.getId();
                    Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                    String ownerId4 = targetPin.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId4, "getOwnerId(...)");
                    String id4 = targetPin.getId();
                    Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                    arrayList.add(new LinkEndpointPair(ownerId3, id3, ownerId4, id4));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        syncAfterLinkMutation(CollectionsKt.emptyList(), arrayList);
        return true;
    }

    public final boolean clearPinLinksWithUndo(Pin pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        Task task = this.currentTask;
        if (task == null) {
            return false;
        }
        if (pin.hasDirectLinks()) {
            ArrayList arrayList = new ArrayList();
            Map<String, String> links = pin.getLinks();
            Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
            for (Map.Entry<String, String> entry : links.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (pin.isOut()) {
                    String ownerId = pin.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId, "getOwnerId(...)");
                    String id = pin.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    Intrinsics.checkNotNull(value);
                    Intrinsics.checkNotNull(key);
                    arrayList.add(new LinkEndpointPair(ownerId, id, value, key));
                } else {
                    Intrinsics.checkNotNull(value);
                    Intrinsics.checkNotNull(key);
                    String ownerId2 = pin.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId2, "getOwnerId(...)");
                    String id2 = pin.getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                    arrayList.add(new LinkEndpointPair(value, key, ownerId2, id2));
                }
            }
            pin.clearLinks(task);
            ArrayList arrayList2 = arrayList;
            this.commandStack.push(new LinkMutationCommand(arrayList2, CollectionsKt.emptyList(), null, 4, null));
            syncAfterLinkMutation(arrayList2, CollectionsKt.emptyList());
            return true;
        }
        if (pin.hasNetName()) {
            return setPinNetWithUndo(pin, "");
        }
        return false;
    }

    public final void moveLinksWithUndo(Pin detachedFromPin, Map<String, String> detachedLinksMap, Pin newTargetPin) {
        Pin pinById;
        Intrinsics.checkNotNullParameter(detachedFromPin, "detachedFromPin");
        Intrinsics.checkNotNullParameter(detachedLinksMap, "detachedLinksMap");
        Task task = this.currentTask;
        if (task == null) {
            return;
        }
        ArrayList<LinkEndpointPair> arrayList = new ArrayList<>();
        ArrayList<PinNetChange> arrayList2 = new ArrayList<>();
        for (Map.Entry<String, String> entry : detachedLinksMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (detachedFromPin.isOut()) {
                String ownerId = detachedFromPin.getOwnerId();
                Intrinsics.checkNotNullExpressionValue(ownerId, "getOwnerId(...)");
                String id = detachedFromPin.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                arrayList.add(new LinkEndpointPair(ownerId, id, value, key));
            } else {
                String ownerId2 = detachedFromPin.getOwnerId();
                Intrinsics.checkNotNullExpressionValue(ownerId2, "getOwnerId(...)");
                String id2 = detachedFromPin.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                arrayList.add(new LinkEndpointPair(value, key, ownerId2, id2));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (newTargetPin != null) {
            collectExistingSingleLinksToRemove(newTargetPin, arrayList);
            collectSinglePinNetToClear(newTargetPin, arrayList2);
            for (Map.Entry<String, String> entry2 : detachedLinksMap.entrySet()) {
                String key2 = entry2.getKey();
                Action action = task.getAction(entry2.getValue());
                if (action != null && (pinById = action.getPinById(key2)) != null && newTargetPin.linkAble(pinById)) {
                    collectExistingSingleLinksToRemove(pinById, arrayList);
                    collectSinglePinNetToClear(pinById, arrayList2);
                    newTargetPin.mutualAddLink(task, pinById);
                    if (newTargetPin.isOut()) {
                        String ownerId3 = newTargetPin.getOwnerId();
                        Intrinsics.checkNotNullExpressionValue(ownerId3, "getOwnerId(...)");
                        String id3 = newTargetPin.getId();
                        Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                        String ownerId4 = pinById.getOwnerId();
                        Intrinsics.checkNotNullExpressionValue(ownerId4, "getOwnerId(...)");
                        String id4 = pinById.getId();
                        Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                        arrayList3.add(new LinkEndpointPair(ownerId3, id3, ownerId4, id4));
                    } else {
                        String ownerId5 = pinById.getOwnerId();
                        Intrinsics.checkNotNullExpressionValue(ownerId5, "getOwnerId(...)");
                        String id5 = pinById.getId();
                        Intrinsics.checkNotNullExpressionValue(id5, "getId(...)");
                        String ownerId6 = newTargetPin.getOwnerId();
                        Intrinsics.checkNotNullExpressionValue(ownerId6, "getOwnerId(...)");
                        String id6 = newTargetPin.getId();
                        Intrinsics.checkNotNullExpressionValue(id6, "getId(...)");
                        arrayList3.add(new LinkEndpointPair(ownerId5, id5, ownerId6, id6));
                    }
                }
            }
        }
        if (arrayList.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
            return;
        }
        ArrayList<LinkEndpointPair> arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList3;
        ArrayList<PinNetChange> arrayList6 = arrayList2;
        this.commandStack.push(new LinkMutationCommand(arrayList4, arrayList5, arrayList6));
        syncAfterLinkMutation(arrayList4, arrayList5);
        if (arrayList2.isEmpty()) {
            return;
        }
        refreshAffectedFromNetChanges(arrayList6);
    }

    final void collectSinglePinNetToClear(Pin pin, ArrayList<PinNetChange> out) {
        String ownerId;
        if (pin.isSingleLink() && pin.hasNetName() && (ownerId = pin.getOwnerId()) != null) {
            String id = pin.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String netName = pin.getNetName();
            Intrinsics.checkNotNullExpressionValue(netName, "getNetName(...)");
            out.add(new PinNetChange(ownerId, id, netName, ""));
        }
    }

    final void refreshAffectedFromNetChanges(List<PinNetChange> changes) {
        HashSet hashSet = new HashSet(changes.size());
        int size = changes.size();
        for (int i = 0; i < size; i++) {
            PinNetChange pinNetChange = changes.get(i);
            if (pinNetChange.getOldNetName().length() > 0) {
                hashSet.add(pinNetChange.getOldNetName());
            }
            if (pinNetChange.getNewNetName().length() > 0) {
                hashSet.add(pinNetChange.getNewNetName());
            }
        }
        HashSet hashSet2 = hashSet;
        if (hashSet2.isEmpty()) {
            return;
        }
        refreshNetAffectedCards$default(this, hashSet2, null, null, 6, null);
        rebuildNetFlagIndex();
    }

    public final boolean setPinNetWithUndo(Pin pin, String newNetName) {
        String ownerId;
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(newNetName, "newNetName");
        Task task = this.currentTask;
        if (task == null) {
            return false;
        }
        String strNormalizeNetName = Pin.normalizeNetName(newNetName);
        String netName = pin.getNetName();
        if (Intrinsics.areEqual(netName, strNormalizeNetName) || (ownerId = pin.getOwnerId()) == null) {
            return false;
        }
        ArrayList<LinkEndpointPair> arrayList = new ArrayList<>();
        Intrinsics.checkNotNull(strNormalizeNetName);
        String str = strNormalizeNetName;
        if (str.length() > 0 && pin.isSingleLink() && pin.hasDirectLinks()) {
            collectExistingSingleLinksToRemove(pin, arrayList);
        }
        String id = pin.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Intrinsics.checkNotNull(netName);
        List<PinNetChange> listListOf = CollectionsKt.listOf(new PinNetChange(ownerId, id, netName, strNormalizeNetName));
        ArrayList<LinkEndpointPair> arrayList2 = arrayList;
        applyNetMutation$touchtool_release(listListOf, arrayList2, CollectionsKt.emptyList(), false);
        this.commandStack.push(new NetMutationCommand(listListOf, arrayList2, CollectionsKt.emptyList()));
        if (str.length() > 0) {
            this.activeNetName = strNormalizeNetName;
            return true;
        }
        if (!Intrinsics.areEqual(this.activeNetName, netName) || !task.getPinsByNetName(netName).isEmpty()) {
            return true;
        }
        this.activeNetName = "";
        return true;
    }

    public final boolean renameNetWithUndo(String oldNetName, String newNetName) {
        String ownerId;
        Intrinsics.checkNotNullParameter(oldNetName, "oldNetName");
        Intrinsics.checkNotNullParameter(newNetName, "newNetName");
        Task task = this.currentTask;
        if (task == null) {
            return false;
        }
        String strNormalizeNetName = Pin.normalizeNetName(oldNetName);
        String strNormalizeNetName2 = Pin.normalizeNetName(newNetName);
        Intrinsics.checkNotNull(strNormalizeNetName);
        if (strNormalizeNetName.length() != 0) {
            Intrinsics.checkNotNull(strNormalizeNetName2);
            if (strNormalizeNetName2.length() != 0 && !Intrinsics.areEqual(strNormalizeNetName, strNormalizeNetName2)) {
                ArrayList arrayList = new ArrayList(task.getPinsByNetName(strNormalizeNetName));
                if (arrayList.isEmpty()) {
                    return false;
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                ArrayList<LinkEndpointPair> arrayList3 = new ArrayList<>();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Pin pin = (Pin) arrayList.get(i);
                    if (pin != null && (ownerId = pin.getOwnerId()) != null) {
                        if (pin.isSingleLink() && pin.hasDirectLinks()) {
                            collectExistingSingleLinksToRemove(pin, arrayList3);
                        }
                        String id = pin.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        arrayList2.add(new PinNetChange(ownerId, id, strNormalizeNetName, strNormalizeNetName2));
                    }
                }
                if (arrayList2.isEmpty()) {
                    return false;
                }
                ArrayList arrayList4 = arrayList2;
                ArrayList<LinkEndpointPair> arrayList5 = arrayList3;
                applyNetMutation$touchtool_release(arrayList4, arrayList5, CollectionsKt.emptyList(), false);
                this.commandStack.push(new NetMutationCommand(arrayList4, arrayList5, CollectionsKt.emptyList()));
                if (!Intrinsics.areEqual(this.activeNetName, strNormalizeNetName)) {
                    return true;
                }
                this.activeNetName = strNormalizeNetName2;
                return true;
            }
        }
        return false;
    }

    public final boolean convertDirectLinksToNetWithUndo(Pin pin, String netName) {
        String ownerId;
        Pin pinById;
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(netName, "netName");
        Task task = this.currentTask;
        if (task == null) {
            return false;
        }
        String strNormalizeNetName = Pin.normalizeNetName(netName);
        Intrinsics.checkNotNull(strNormalizeNetName);
        if (strNormalizeNetName.length() == 0 || !pin.hasDirectLinks() || (ownerId = pin.getOwnerId()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        if (!Intrinsics.areEqual(pin.getNetName(), strNormalizeNetName)) {
            String id = pin.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String netName2 = pin.getNetName();
            Intrinsics.checkNotNullExpressionValue(netName2, "getNetName(...)");
            arrayList2.add(new PinNetChange(ownerId, id, netName2, strNormalizeNetName));
            hashSet.add(ownerId + ":" + pin.getId());
        }
        Map<String, String> links = pin.getLinks();
        Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
        for (Map.Entry<String, String> entry : links.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (pin.isOut()) {
                String id2 = pin.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                Intrinsics.checkNotNull(value);
                Intrinsics.checkNotNull(key);
                arrayList.add(new LinkEndpointPair(ownerId, id2, value, key));
            } else {
                Intrinsics.checkNotNull(value);
                Intrinsics.checkNotNull(key);
                String id3 = pin.getId();
                Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                arrayList.add(new LinkEndpointPair(value, key, ownerId, id3));
            }
            Action action = task.getAction(value);
            if (action != null && (pinById = action.getPinById(key)) != null && hashSet.add(value + ":" + key) && !Intrinsics.areEqual(pinById.getNetName(), strNormalizeNetName)) {
                String netName3 = pinById.getNetName();
                Intrinsics.checkNotNullExpressionValue(netName3, "getNetName(...)");
                arrayList2.add(new PinNetChange(value, key, netName3, strNormalizeNetName));
            }
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            return false;
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = arrayList;
        applyNetMutation$touchtool_release(arrayList3, arrayList4, CollectionsKt.emptyList(), false);
        this.commandStack.push(new NetMutationCommand(arrayList3, arrayList4, CollectionsKt.emptyList()));
        this.activeNetName = strNormalizeNetName;
        return true;
    }

    public final boolean convertNetToDirectLinksWithUndo(String netName) {
        String ownerId;
        Intrinsics.checkNotNullParameter(netName, "netName");
        Task task = this.currentTask;
        boolean z = false;
        if (task == null) {
            return false;
        }
        String strNormalizeNetName = Pin.normalizeNetName(netName);
        Intrinsics.checkNotNull(strNormalizeNetName);
        if (strNormalizeNetName.length() == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList(task.getPinsByNetName(strNormalizeNetName));
        if (arrayList.size() < 2) {
            return false;
        }
        boolean zIsVertical = ((Pin) arrayList.get(0)).isVertical();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = arrayList;
        int size = arrayList4.size();
        for (int i = 0; i < size; i++) {
            Pin pin = (Pin) arrayList.get(i);
            if (pin != null) {
                if (pin.isVertical() != zIsVertical) {
                    return false;
                }
                if (pin.isOut()) {
                    arrayList2.add(pin);
                } else {
                    arrayList3.add(pin);
                }
            }
        }
        if (arrayList2.isEmpty() || arrayList3.isEmpty()) {
            return false;
        }
        ArrayList arrayList5 = new ArrayList();
        if (zIsVertical) {
            if (arrayList3.size() != 1) {
                return false;
            }
            Object obj = arrayList3.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Pin pin2 = (Pin) obj;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                Pin pin3 = (Pin) obj2;
                if (Intrinsics.areEqual(pin3.getOwnerId(), pin2.getOwnerId())) {
                    return z;
                }
                String ownerId2 = pin3.getOwnerId();
                Intrinsics.checkNotNullExpressionValue(ownerId2, "getOwnerId(...)");
                String id = pin3.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                String ownerId3 = pin2.getOwnerId();
                Intrinsics.checkNotNullExpressionValue(ownerId3, "getOwnerId(...)");
                int i3 = size2;
                String id2 = pin2.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                arrayList5.add(new LinkEndpointPair(ownerId2, id, ownerId3, id2));
                i2++;
                size2 = i3;
                z = false;
            }
        } else {
            if (arrayList2.size() != 1) {
                return false;
            }
            Object obj3 = arrayList2.get(0);
            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
            Pin pin4 = (Pin) obj3;
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj4 = arrayList3.get(i4);
                Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                Pin pin5 = (Pin) obj4;
                if (Intrinsics.areEqual(pin5.getOwnerId(), pin4.getOwnerId()) || !pin5.linkAble(pin4)) {
                    return false;
                }
                String ownerId4 = pin4.getOwnerId();
                Intrinsics.checkNotNullExpressionValue(ownerId4, "getOwnerId(...)");
                String id3 = pin4.getId();
                Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                int i5 = size3;
                String ownerId5 = pin5.getOwnerId();
                Intrinsics.checkNotNullExpressionValue(ownerId5, "getOwnerId(...)");
                String id4 = pin5.getId();
                Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                arrayList5.add(new LinkEndpointPair(ownerId4, id3, ownerId5, id4));
                i4++;
                size3 = i5;
            }
        }
        ArrayList<LinkEndpointPair> arrayList6 = new ArrayList<>();
        ArrayList arrayList7 = new ArrayList(arrayList.size());
        int size4 = arrayList4.size();
        for (int i6 = 0; i6 < size4; i6++) {
            Pin pin6 = (Pin) arrayList.get(i6);
            if (pin6 != null && (ownerId = pin6.getOwnerId()) != null) {
                if (pin6.isSingleLink() && pin6.hasDirectLinks()) {
                    collectExistingSingleLinksToRemove(pin6, arrayList6);
                }
                String id5 = pin6.getId();
                Intrinsics.checkNotNullExpressionValue(id5, "getId(...)");
                arrayList7.add(new PinNetChange(ownerId, id5, strNormalizeNetName, ""));
            }
        }
        ArrayList arrayList8 = arrayList7;
        ArrayList<LinkEndpointPair> arrayList9 = arrayList6;
        ArrayList arrayList10 = arrayList5;
        applyNetMutation$touchtool_release(arrayList8, arrayList9, arrayList10, false);
        this.commandStack.push(new NetMutationCommand(arrayList8, arrayList9, arrayList10));
        if (!Intrinsics.areEqual(this.activeNetName, strNormalizeNetName)) {
            return true;
        }
        this.activeNetName = "";
        return true;
    }

    public final void applyNetMutation$touchtool_release(List<PinNetChange> netChanges, List<LinkEndpointPair> toRemoveLinks, List<LinkEndpointPair> toAddLinks, boolean reverse) {
        Pin pinById;
        Action action;
        Pin pinById2;
        Pin pinById3;
        Pin pinById4;
        Action action2;
        Pin pinById5;
        Intrinsics.checkNotNullParameter(netChanges, "netChanges");
        Intrinsics.checkNotNullParameter(toRemoveLinks, "toRemoveLinks");
        Intrinsics.checkNotNullParameter(toAddLinks, "toAddLinks");
        Task task = this.currentTask;
        if (task == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        int size = toRemoveLinks.size();
        for (int i = 0; i < size; i++) {
            LinkEndpointPair linkEndpointPair = toRemoveLinks.get(i);
            hashSet.add(linkEndpointPair.getOutActionId());
            hashSet.add(linkEndpointPair.getInActionId());
            Action action3 = task.getAction(linkEndpointPair.getOutActionId());
            if (action3 != null && (pinById4 = action3.getPinById(linkEndpointPair.getOutPinId())) != null && (action2 = task.getAction(linkEndpointPair.getInActionId())) != null && (pinById5 = action2.getPinById(linkEndpointPair.getInPinId())) != null) {
                pinById4.mutualRemoveLink(task, pinById5);
            }
        }
        int size2 = netChanges.size();
        for (int i2 = 0; i2 < size2; i2++) {
            PinNetChange pinNetChange = netChanges.get(i2);
            String oldNetName = reverse ? pinNetChange.getOldNetName() : pinNetChange.getNewNetName();
            if (pinNetChange.getOldNetName().length() > 0) {
                hashSet2.add(pinNetChange.getOldNetName());
            }
            if (pinNetChange.getNewNetName().length() > 0) {
                hashSet2.add(pinNetChange.getNewNetName());
            }
            hashSet.add(pinNetChange.getActionId());
            Action action4 = task.getAction(pinNetChange.getActionId());
            if (action4 != null && (pinById3 = action4.getPinById(pinNetChange.getPinId())) != null) {
                pinById3.setNetName(oldNetName);
            }
        }
        int size3 = toAddLinks.size();
        for (int i3 = 0; i3 < size3; i3++) {
            LinkEndpointPair linkEndpointPair2 = toAddLinks.get(i3);
            hashSet.add(linkEndpointPair2.getOutActionId());
            hashSet.add(linkEndpointPair2.getInActionId());
            Action action5 = task.getAction(linkEndpointPair2.getOutActionId());
            if (action5 != null && (pinById = action5.getPinById(linkEndpointPair2.getOutPinId())) != null && (action = task.getAction(linkEndpointPair2.getInActionId())) != null && (pinById2 = action.getPinById(linkEndpointPair2.getInPinId())) != null) {
                pinById.mutualAddLink(task, pinById2);
            }
        }
        task.invalidateNetIndex();
        Iterator it = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            refreshCard(str, true);
            this.edgeCache.syncCardTopology(this, str);
        }
        HashSet hashSet3 = hashSet2;
        if (!hashSet3.isEmpty()) {
            refreshNetAffectedCards$default(this, hashSet3, null, hashSet, 2, null);
        }
        rebuildNetFlagIndex();
        Function1<BoxF, Unit> function1 = this.onTileDirtyRect;
        if (function1 != null) {
            function1.invoke(null);
        }
        Function0<Unit> function0 = this.onSceneMutated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void refreshNetAffectedCards$default(BlueprintScene blueprintScene, Collection collection, String str, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            set = null;
        }
        blueprintScene.refreshNetAffectedCards(collection, str, set);
    }

    public final void refreshNetAffectedCards(Collection<String> netNames, String excludeActionId, Set<String> alreadyRefreshed) {
        String ownerId;
        Intrinsics.checkNotNullParameter(netNames, "netNames");
        Task task = this.currentTask;
        if (task == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<String> it = netNames.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (next.length() != 0) {
                List<Pin> pinsByNetName = task.getPinsByNetName(next);
                int size = pinsByNetName.size();
                for (int i = 0; i < size; i++) {
                    Pin pin = pinsByNetName.get(i);
                    if (pin != null && (ownerId = pin.getOwnerId()) != null && !Intrinsics.areEqual(ownerId, excludeActionId) && (alreadyRefreshed == null || !alreadyRefreshed.contains(ownerId))) {
                        hashSet.add(ownerId);
                    }
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            String str = (String) next2;
            CardNode cardNode = this.nodeMap.get(str);
            if (cardNode != null) {
                this.layoutEngine.layoutCard(task, cardNode, this.gridSize, true);
                this.spatialGrid.update(cardNode);
                this.edgeCache.markCardEdgesDirty(str);
                notifyCardTileDirty(cardNode, false, true);
                Function1<String, Unit> function1 = this.onPinLayoutDirty;
                if (function1 != null) {
                    function1.invoke(str);
                }
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        this.minimapRevision++;
    }

    public final void rebuildNetFlagIndex() {
        this.netFlagCards.clear();
        this.netFlagPins.clear();
        int size = this.regularNodes.size();
        for (int i = 0; i < size; i++) {
            CardNode cardNode = this.regularNodes.get(i);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            for (PinNode pinNode : cardNode2.pinNodeMap.values()) {
                Intrinsics.checkNotNullExpressionValue(pinNode, "next(...)");
                PinNode pinNode2 = pinNode;
                if (pinNode2.netName.length() > 0 && !pinNode2.netFlagWorldRect.isEmpty()) {
                    this.netFlagCards.add(cardNode2);
                    this.netFlagPins.add(pinNode2);
                }
            }
        }
    }

    final Set<String> collectActionNetNames(Action action) {
        HashSet hashSet = new HashSet(2);
        List<Pin> pins = action.getPins();
        int size = pins.size();
        for (int i = 0; i < size; i++) {
            Pin pin = pins.get(i);
            if (pin != null && pin.hasNetName()) {
                hashSet.add(pin.getNetName());
            }
        }
        return hashSet;
    }

    final void collectExistingSingleLinksToRemove(Pin pin, ArrayList<LinkEndpointPair> out) {
        if (pin.isSingleLink() && pin.isLinked()) {
            Map<String, String> links = pin.getLinks();
            Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
            for (Map.Entry<String, String> entry : links.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (pin.isOut()) {
                    String ownerId = pin.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId, "getOwnerId(...)");
                    String id = pin.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    Intrinsics.checkNotNull(value);
                    Intrinsics.checkNotNull(key);
                    out.add(new LinkEndpointPair(ownerId, id, value, key));
                } else {
                    Intrinsics.checkNotNull(value);
                    Intrinsics.checkNotNull(key);
                    String ownerId2 = pin.getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId2, "getOwnerId(...)");
                    String id2 = pin.getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                    out.add(new LinkEndpointPair(value, key, ownerId2, id2));
                }
            }
        }
    }

    public final void applyLinkDiff$touchtool_release(List<LinkEndpointPair> toRemove, List<LinkEndpointPair> toAdd) {
        Pin pinById;
        Action action;
        Pin pinById2;
        Pin pinById3;
        Action action2;
        Pin pinById4;
        Intrinsics.checkNotNullParameter(toRemove, "toRemove");
        Intrinsics.checkNotNullParameter(toAdd, "toAdd");
        Task task = this.currentTask;
        if (task == null) {
            return;
        }
        int size = toRemove.size();
        for (int i = 0; i < size; i++) {
            LinkEndpointPair linkEndpointPair = toRemove.get(i);
            Action action3 = task.getAction(linkEndpointPair.getOutActionId());
            if (action3 != null && (pinById3 = action3.getPinById(linkEndpointPair.getOutPinId())) != null && (action2 = task.getAction(linkEndpointPair.getInActionId())) != null && (pinById4 = action2.getPinById(linkEndpointPair.getInPinId())) != null) {
                pinById3.mutualRemoveLink(task, pinById4);
            }
        }
        int size2 = toAdd.size();
        for (int i2 = 0; i2 < size2; i2++) {
            LinkEndpointPair linkEndpointPair2 = toAdd.get(i2);
            Action action4 = task.getAction(linkEndpointPair2.getOutActionId());
            if (action4 != null && (pinById = action4.getPinById(linkEndpointPair2.getOutPinId())) != null && (action = task.getAction(linkEndpointPair2.getInActionId())) != null && (pinById2 = action.getPinById(linkEndpointPair2.getInPinId())) != null) {
                pinById.mutualAddLink(task, pinById2);
            }
        }
        syncAfterLinkMutation(toRemove, toAdd);
    }

    final void syncAfterLinkMutation(List<LinkEndpointPair> a, List<LinkEndpointPair> b) {
        HashSet hashSet = new HashSet();
        int size = a.size();
        for (int i = 0; i < size; i++) {
            hashSet.add(a.get(i).getOutActionId());
            hashSet.add(a.get(i).getInActionId());
        }
        int size2 = b.size();
        for (int i2 = 0; i2 < size2; i2++) {
            hashSet.add(b.get(i2).getOutActionId());
            hashSet.add(b.get(i2).getInActionId());
        }
        Iterator it = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            refreshCard(str, true);
            this.edgeCache.syncCardTopology(this, str);
        }
    }

    public final BlueprintHitResult hitTest(float wx, float wy, boolean editable, boolean checkLock) {
        BlueprintHitResult blueprintHitResultHitTestCard;
        PinNode pinNodeFindHitNetFlagPin;
        BlueprintHitResult blueprintHitResultHitTestCard2;
        this.spatialGrid.queryPoint(wx, wy, this.pointHitCandidates);
        if (this.pointHitCandidates.size() > 1) {
            CollectionsKt.sortWith(this.pointHitCandidates, new BlueprintScene$$ExternalSyntheticLambda1(new BlueprintScene$$ExternalSyntheticLambda0()));
        }
        int size = this.pointHitCandidates.size();
        for (int i = 0; i < size; i++) {
            CardNode cardNode = this.pointHitCandidates.get(i);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            if (!cardNode2.isMemo && ((!checkLock || !cardNode2.action.isLocked()) && (blueprintHitResultHitTestCard2 = hitTestCard(cardNode2, wx, wy, editable)) != null)) {
                return blueprintHitResultHitTestCard2;
            }
        }
        float f = this.gridSize * 14.0f;
        this.netFlagQueryBox.set(wx - f, wy - f, wx + f, f + wy);
        this.spatialGrid.queryRect(this.netFlagQueryBox, this.netFlagCandidates);
        if (this.netFlagCandidates.size() > 1) {
            CollectionsKt.sortWith(this.netFlagCandidates, new BlueprintScene$$ExternalSyntheticLambda3(new BlueprintScene$$ExternalSyntheticLambda2()));
        }
        int size2 = this.netFlagCandidates.size();
        for (int i2 = 0; i2 < size2; i2++) {
            CardNode cardNode3 = this.netFlagCandidates.get(i2);
            Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
            CardNode cardNode4 = cardNode3;
            if (cardNode4.hasVisibleNetFlags && !cardNode4.isMemo && ((!checkLock || !cardNode4.action.isLocked()) && (pinNodeFindHitNetFlagPin = findHitNetFlagPin(cardNode4, wx, wy)) != null)) {
                return new BlueprintHitResult.PinNetFlag(cardNode4, pinNodeFindHitNetFlagPin);
            }
        }
        for (int size3 = this.memoNodes.size() - 1; -1 < size3; size3--) {
            CardNode cardNode5 = this.memoNodes.get(size3);
            Intrinsics.checkNotNullExpressionValue(cardNode5, "get(...)");
            CardNode cardNode6 = cardNode5;
            if ((!checkLock || !cardNode6.action.isLocked()) && (blueprintHitResultHitTestCard = hitTestCard(cardNode6, wx, wy, editable)) != null) {
                return blueprintHitResultHitTestCard;
            }
        }
        return BlueprintHitResult.Background.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int hitTest$lambda$8(CardNode cardNode, CardNode cardNode2) {
        return Intrinsics.compare(cardNode2.zOrder, cardNode.zOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int hitTest$lambda$9(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int hitTest$lambda$10(CardNode cardNode, CardNode cardNode2) {
        return Intrinsics.compare(cardNode2.zOrder, cardNode.zOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int hitTest$lambda$11(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    final PinNode findHitNetFlagPin(CardNode card, float wx, float wy) {
        PinNode pinNodeFindHitNetFlagInList = findHitNetFlagInList(card.topPins, wx, wy);
        if (pinNodeFindHitNetFlagInList != null) {
            return pinNodeFindHitNetFlagInList;
        }
        PinNode pinNodeFindHitNetFlagInList2 = findHitNetFlagInList(card.bottomPins, wx, wy);
        if (pinNodeFindHitNetFlagInList2 != null) {
            return pinNodeFindHitNetFlagInList2;
        }
        PinNode pinNodeFindHitNetFlagInList3 = findHitNetFlagInList(card.leftPins, wx, wy);
        return pinNodeFindHitNetFlagInList3 == null ? findHitNetFlagInList(card.rightPins, wx, wy) : pinNodeFindHitNetFlagInList3;
    }

    final PinNode findHitNetFlagInList(ArrayList<PinNode> pins, float wx, float wy) {
        int size = pins.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return null;
            }
            PinNode pinNode = pins.get(size);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            if (pinNode2.netName.length() > 0 && pinNode2.netFlagWorldRect.contains(wx, wy)) {
                return pinNode2;
            }
        }
    }

    final BlueprintHitResult hitTestCard(CardNode card, float wx, float wy, boolean editable) {
        CardButtonHit cardButtonHit;
        if (!card.worldRect.contains(wx, wy)) {
            return null;
        }
        if (!editable) {
            return new BlueprintHitResult.CardBody(card);
        }
        float f = wx - card.worldRect.left;
        float f2 = wy - card.worldRect.top;
        // 运行结果角标命中：右上角状态点（与渲染坐标一致），点击弹详情，优先于按钮与针脚
        if (!card.isMemo
                && top.bogey.touch_tool.bean.save.setting.SettingSaver.BLUEPRINT_RUN_BADGE.get()
                && top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().get(card.actionId) != null) {
            float g = this.gridSize;
            float dotX = card.worldRect.getWidth() - (0.9f * g);
            float dotY = 0.9f * g;
            float hitR = 0.42f * g * 2.6f;
            float dx = f - dotX;
            float dy = f2 - dotY;
            if ((dx * dx + dy * dy) <= hitR * hitR) {
                return new BlueprintHitResult.RunBadge(card);
            }
        }
        int size = card.buttons.size();
        do {
            size--;
            if (-1 < size) {
                CardButtonHit cardButtonHit2 = card.buttons.get(size);
                Intrinsics.checkNotNullExpressionValue(cardButtonHit2, "get(...)");
                cardButtonHit = cardButtonHit2;
            } else {
                BlueprintHitResult blueprintHitResultHitTestPins = hitTestPins(card, card.topPins, f, f2);
                if (blueprintHitResultHitTestPins == null && (blueprintHitResultHitTestPins = hitTestPins(card, card.bottomPins, f, f2)) == null && (blueprintHitResultHitTestPins = hitTestPins(card, card.leftPins, f, f2)) == null) {
                    blueprintHitResultHitTestPins = hitTestPins(card, card.rightPins, f, f2);
                }
                return blueprintHitResultHitTestPins != null ? blueprintHitResultHitTestPins : new BlueprintHitResult.CardBody(card);
            }
        } while (!cardButtonHit.localRect.contains(f, f2));
        if (cardButtonHit.kind == CardButtonKind.RESIZE_MEMO) {
            return new BlueprintHitResult.MemoResizeHandle(card);
        }
        return new BlueprintHitResult.CardButton(card, cardButtonHit);
    }

    final BlueprintHitResult hitTestPins(CardNode card, ArrayList<PinNode> pins, float lx, float ly) {
        int size = pins.size();
        for (int i = 0; i < size; i++) {
            PinNode pinNode = pins.get(i);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            if (!pinNode2.removeLocalRect.isEmpty() && pinNode2.removeLocalRect.contains(lx, ly)) {
                return new BlueprintHitResult.PinRemoveButton(card, pinNode2);
            }
            if (!pinNode2.copyLocalRect.isEmpty() && pinNode2.copyLocalRect.contains(lx, ly)) {
                return new BlueprintHitResult.PinCopyButton(card, pinNode2);
            }
            if (!pinNode2.insertLocalRect.isEmpty() && pinNode2.insertLocalRect.contains(lx, ly)) {
                return new BlueprintHitResult.PinInsertButton(card, pinNode2);
            }
            if (pinNode2.pin.linkAble() && !pinNode2.slotHitRect.isEmpty() && pinNode2.slotHitRect.contains(lx, ly)) {
                return new BlueprintHitResult.PinSlot(card, pinNode2);
            }
            if (!pinNode2.pickerLocalRect.isEmpty() && pinNode2.pickerLocalRect.contains(lx, ly)) {
                return new BlueprintHitResult.PinPickerIcon(card, pinNode2);
            }
            if (!pinNode2.widgetLocalRect.isEmpty() && pinNode2.widgetLocalRect.contains(lx, ly)) {
                return new BlueprintHitResult.PinWidgetArea(card, pinNode2);
            }
        }
        return null;
    }

    public final CardNode findLinkableCardAt(float wx, float wy, boolean checkLock) {
        this.spatialGrid.queryPoint(wx, wy, this.pointHitCandidates);
        if (this.pointHitCandidates.size() > 1) {
            CollectionsKt.sortWith(this.pointHitCandidates, new BlueprintScene$$ExternalSyntheticLambda6(new BlueprintScene$$ExternalSyntheticLambda5()));
        }
        int size = this.pointHitCandidates.size();
        for (int i = 0; i < size; i++) {
            CardNode cardNode = this.pointHitCandidates.get(i);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            if (!(checkLock && cardNode2.action.isLocked()) && cardNode2.worldRect.contains(wx, wy)) {
                return cardNode2;
            }
        }
        for (int size2 = this.memoNodes.size() - 1; -1 < size2; size2--) {
            CardNode cardNode3 = this.memoNodes.get(size2);
            Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
            CardNode cardNode4 = cardNode3;
            if (!(checkLock && cardNode4.action.isLocked()) && cardNode4.worldRect.contains(wx, wy)) {
                return cardNode4;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findLinkableCardAt$lambda$12(CardNode cardNode, CardNode cardNode2) {
        return Intrinsics.compare(cardNode2.zOrder, cardNode.zOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findLinkableCardAt$lambda$13(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public final PinNode findLinkablePinAt(CardNode card, float wx, float wy) {
        Intrinsics.checkNotNullParameter(card, "card");
        float f = wx - card.worldRect.left;
        float f2 = wy - card.worldRect.top;
        PinNode pinNodeFindLinkablePinInList = findLinkablePinInList(card.topPins, f, f2);
        if (pinNodeFindLinkablePinInList != null) {
            return pinNodeFindLinkablePinInList;
        }
        PinNode pinNodeFindLinkablePinInList2 = findLinkablePinInList(card.bottomPins, f, f2);
        if (pinNodeFindLinkablePinInList2 != null) {
            return pinNodeFindLinkablePinInList2;
        }
        PinNode pinNodeFindLinkablePinInList3 = findLinkablePinInList(card.leftPins, f, f2);
        return pinNodeFindLinkablePinInList3 == null ? findLinkablePinInList(card.rightPins, f, f2) : pinNodeFindLinkablePinInList3;
    }

    final PinNode findLinkablePinInList(ArrayList<PinNode> list, float lx, float ly) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            PinNode pinNode = list.get(i);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            if (pinNode2.pin.linkAble() && pinNode2.slotHitRect.contains(lx, ly)) {
                return pinNode2;
            }
        }
        return null;
    }

    public final boolean computeAllCardsBounds(BoxF out) {
        Intrinsics.checkNotNullParameter(out, "out");
        if (!this.allBoundsDirty) {
            out.set(this.cachedAllBounds);
            return !out.isEmpty();
        }
        this.cachedAllBounds.setEmpty();
        int size = this.memoNodes.size();
        for (int i = 0; i < size; i++) {
            this.cachedAllBounds.union(this.memoNodes.get(i).worldRect);
        }
        int size2 = this.regularNodes.size();
        for (int i2 = 0; i2 < size2; i2++) {
            this.cachedAllBounds.union(this.regularNodes.get(i2).worldRect);
        }
        this.allBoundsDirty = false;
        out.set(this.cachedAllBounds);
        return !out.isEmpty();
    }

    public final boolean computeSelectedCardsBounds(BoxF out) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.setEmpty();
        if (this.selectedIds.isEmpty()) {
            return false;
        }
        Iterator<String> it = this.selectedIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            CardNode cardNode = this.nodeMap.get(next);
            if (cardNode != null) {
                out.union(cardNode.worldRect);
            }
        }
        return !out.isEmpty();
    }

    public final List<Action> getSelectedActions() {
        ArrayList arrayList = new ArrayList(this.selectedIds.size());
        Iterator<String> it = this.selectedIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            CardNode cardNode = this.nodeMap.get(next);
            if (cardNode != null) {
                arrayList.add(cardNode.action);
            }
        }
        return arrayList;
    }

    public final List<Action> getSelectedActionsCopy() {
        Action action;
        Action action2;
        Pin pinByUid;
        Pin pinById;
        Action action3;
        Pin pinByUid2;
        Action action4;
        HashMap map = new HashMap(this.selectedIds.size());
        HashMap map2 = new HashMap(this.selectedIds.size());
        Iterator<String> it = this.selectedIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            CardNode cardNode = this.nodeMap.get(next);
            if (cardNode != null && (action4 = cardNode.action) != null) {
                map.put(action4.getId(), action4);
                Action actionNewCopy = action4.newCopy();
                map2.put(actionNewCopy.getUid(), actionNewCopy);
            }
        }
        Iterator<String> it2 = this.selectedIds.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            String next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            CardNode cardNode2 = this.nodeMap.get(next2);
            if (cardNode2 != null && (action = cardNode2.action) != null && (action2 = (Action) map2.get(action.getUid())) != null) {
                for (Pin pin : action.getPins()) {
                    if (pin.isLinked() && (pinByUid = action2.getPinByUid(pin.getUid())) != null) {
                        Map<String, String> links = pin.getLinks();
                        Intrinsics.checkNotNullExpressionValue(links, "getLinks(...)");
                        for (Map.Entry<String, String> entry : links.entrySet()) {
                            String key = entry.getKey();
                            Action action5 = (Action) map.get(entry.getValue());
                            if (action5 != null && (pinById = action5.getPinById(key)) != null && (action3 = (Action) map2.get(action5.getUid())) != null && (pinByUid2 = action3.getPinByUid(pinById.getUid())) != null) {
                                pinByUid.directAddLink(pinByUid2);
                                pinByUid2.directAddLink(pinByUid);
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(map2.size());
        for (Object obj : map2.values()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Action action6 = (Action) obj;
            action6.setUid(UUID.randomUUID().toString());
            arrayList.add(action6);
        }
        return arrayList;
    }

    @Override // top.bogey.touch_tool.bean.action.ActionListener
    public void onPinAdded(Pin pin, int index) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        String ownerId = pin.getOwnerId();
        if (ownerId == null) {
            return;
        }
        refreshCard(ownerId, true);
        this.edgeCache.syncCardTopology(this, ownerId);
        Function1<String, Unit> function1 = this.onPinLayoutDirty;
        if (function1 != null) {
            function1.invoke(ownerId);
        }
    }

    @Override // top.bogey.touch_tool.bean.action.ActionListener
    public void onPinRemoved(Pin pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        String ownerId = pin.getOwnerId();
        if (ownerId == null) {
            return;
        }
        if (pin.hasNetName()) {
            String netName = pin.getNetName();
            Task task = this.currentTask;
            if (task != null) {
                task.invalidateNetIndex();
            }
            refreshNetAffectedCards$default(this, CollectionsKt.listOf(netName), ownerId, null, 4, null);
            if (Intrinsics.areEqual(this.activeNetName, netName)) {
                List<Pin> pinsByNetName = task != null ? task.getPinsByNetName(netName) : null;
                if (pinsByNetName == null || pinsByNetName.isEmpty()) {
                    this.activeNetName = "";
                }
            }
        }
        refreshCard(ownerId, true);
        this.edgeCache.syncCardTopology(this, ownerId);
        Function1<String, Unit> function1 = this.onPinLayoutDirty;
        if (function1 != null) {
            function1.invoke(ownerId);
        }
    }

    @Override // top.bogey.touch_tool.bean.action.ActionListener
    public void onPinChanged(Pin pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        String ownerId = pin.getOwnerId();
        if (ownerId == null) {
            return;
        }
        refreshCard(ownerId, true);
        this.edgeCache.syncCardTopology(this, ownerId);
        Function1<String, Unit> function1 = this.onPinLayoutDirty;
        if (function1 != null) {
            function1.invoke(ownerId);
        }
    }

    @Override // top.bogey.touch_tool.ui.blueprint.CardLayoutHelper.CardSizeProvider
    public float getGridSize() {
        return this.gridSize;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.CardLayoutHelper.CardSizeProvider
    public Task getTask() {
        return this.currentTask;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.CardLayoutHelper.CardSizeProvider
    public float getCardWidth(Action action) {
        BoxF boxF;
        Intrinsics.checkNotNullParameter(action, "action");
        CardNode cardNode = this.nodeMap.get(action.getId());
        if (cardNode == null || (boxF = cardNode.worldRect) == null) {
            return 0.0f;
        }
        return boxF.getWidth();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.CardLayoutHelper.CardSizeProvider
    public float getCardHeight(Action action) {
        BoxF boxF;
        Intrinsics.checkNotNullParameter(action, "action");
        CardNode cardNode = this.nodeMap.get(action.getId());
        if (cardNode == null || (boxF = cardNode.worldRect) == null) {
            return 0.0f;
        }
        return boxF.getHeight();
    }
}
