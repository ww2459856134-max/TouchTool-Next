package top.bogey.touch_tool.ui.blueprint.canvas;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposePathEffect;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.LightingColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.ViewUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import top.bogey.touch_tool.R;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.pin.pin_objects.PinObject;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_application.PinApplication;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_execute.PinIconExecute;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_list.PinApplications;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinImage;
import top.bogey.touch_tool.bean.pin.pin_objects.pin_scale_able.PinTouchPath;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;
import top.bogey.touch_tool.ui.blueprint.engine.Camera2D;
import top.bogey.touch_tool.ui.blueprint.engine.CardButtonHit;
import top.bogey.touch_tool.ui.blueprint.engine.CardButtonKind;
import top.bogey.touch_tool.ui.blueprint.engine.CardLayoutEngine;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.ui.blueprint.engine.EdgeRecord;
import top.bogey.touch_tool.ui.blueprint.engine.LinkRouter;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;
import top.bogey.touch_tool.ui.blueprint.engine.PinWidgetKind;
import top.bogey.touch_tool.ui.blueprint.engine.SlotShape;

/* JADX INFO: compiled from: BlueprintRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000´\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 þ\u00012\u00020\u0001:\u0004þ\u0001ÿ\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010l\u001a\u00020I2\u0006\u0010m\u001a\u00020'2\u0006\u0010n\u001a\u00020[J.\u0010o\u001a\u00020I2\u0006\u0010p\u001a\u00020f2\u0006\u0010q\u001a\u00020f2\u0006\u0010r\u001a\u00020f2\u0006\u0010s\u001a\u00020t2\u0006\u0010n\u001a\u00020[JW\u0010u\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020[2\u0006\u0010y\u001a\u00020[2\u0006\u0010s\u001a\u00020t2\u0006\u0010z\u001a\u00020{2\b\u0010|\u001a\u0004\u0018\u00010}2\b\b\u0002\u0010~\u001a\u00020I2\b\b\u0002\u0010\u007f\u001a\u00020I2\t\b\u0002\u0010\u0080\u0001\u001a\u00020IJV\u0010\u0081\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010s\u001a\u00020t2\u0006\u0010z\u001a\u00020{2\b\u0010|\u001a\u0004\u0018\u00010}2\u0006\u0010n\u001a\u00020[2\u0006\u0010\u007f\u001a\u00020I2\u0007\u0010\u0080\u0001\u001a\u00020I2\u0007\u0010\u0082\u0001\u001a\u00020[2\u0007\u0010\u0083\u0001\u001a\u00020[H\u0002J\"\u0010\u0084\u0001\u001a\u00020\u00112\u0006\u0010q\u001a\u00020f2\u0006\u0010r\u001a\u00020f2\u0007\u0010\u0085\u0001\u001a\u00020DH\u0002J\"\u0010\u0086\u0001\u001a\u00020I2\u0006\u0010s\u001a\u00020t2\u0006\u0010n\u001a\u00020[2\u0007\u0010\u0087\u0001\u001a\u00020\u001bH\u0002J\u0019\u0010\u0088\u0001\u001a\u00020I2\u0006\u0010s\u001a\u00020t2\u0006\u0010n\u001a\u00020[H\u0002J1\u0010\u0089\u0001\u001a\u00020I2\u0006\u0010p\u001a\u00020f2\u0006\u0010q\u001a\u00020f2\u0006\u0010r\u001a\u00020f2\u0006\u0010s\u001a\u00020t2\u0006\u0010n\u001a\u00020[H\u0002J3\u0010\u008a\u0001\u001a\u0004\u0018\u00010D2\u0006\u0010p\u001a\u00020f2\u0006\u0010q\u001a\u00020f2\u0006\u0010r\u001a\u00020f2\u0006\u0010s\u001a\u00020t2\u0006\u0010n\u001a\u00020[H\u0002J9\u0010\u008b\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010p\u001a\u00020f2\u0006\u0010q\u001a\u00020f2\u0006\u0010r\u001a\u00020f2\u0006\u0010s\u001a\u00020t2\u0006\u0010n\u001a\u00020[H\u0002J!\u0010\u008c\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010s\u001a\u00020t2\u0006\u0010n\u001a\u00020[H\u0002Jx\u0010\u008d\u0001\u001a\u00020\u00112\u0007\u0010\u008e\u0001\u001a\u00020w2\u0007\u0010\u008f\u0001\u001a\u00020\u001b2\u0006\u0010s\u001a\u00020t2\u0006\u0010n\u001a\u00020[2\u0017\u0010\u0090\u0001\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(2\u0017\u0010\u0091\u0001\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(2\u0007\u0010\u0092\u0001\u001a\u00020I2\u0007\u0010\u0093\u0001\u001a\u00020I2\u0007\u0010\u0094\u0001\u001a\u00020IH\u0002J\u001a\u0010\u0095\u0001\u001a\u00020I2\u0006\u0010m\u001a\u00020'2\u0007\u0010\u0096\u0001\u001a\u00020\u001bH\u0002J-\u0010\u0097\u0001\u001a\u00020I2\u0019\u0010\u0098\u0001\u001a\u0014\u0012\u0005\u0012\u00030\u0099\u00010&j\t\u0012\u0005\u0012\u00030\u0099\u0001`(2\u0007\u0010\u0096\u0001\u001a\u00020\u001bH\u0002J!\u0010\u009a\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010s\u001a\u00020t2\u0006\u0010n\u001a\u00020[H\u0002J\u0011\u0010\u009b\u0001\u001a\u00020\u00112\u0006\u0010n\u001a\u00020[H\u0002J2\u0010\u009c\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020[2\u0006\u0010y\u001a\u00020[2\u0006\u0010z\u001a\u00020{2\u0007\u0010\u009d\u0001\u001a\u00020[H\u0002J?\u0010\u009e\u0001\u001a\u00020f2\u0007\u0010\u009f\u0001\u001a\u00020f2\u0007\u0010 \u0001\u001a\u00020[2\u0007\u0010¡\u0001\u001a\u00020[2\u0007\u0010¢\u0001\u001a\u00020[2\u0007\u0010£\u0001\u001a\u00020[2\u0007\u0010¤\u0001\u001a\u00020IH\u0002J:\u0010¥\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010s\u001a\u00020t2\u0007\u0010¦\u0001\u001a\u00020[2\u0006\u0010n\u001a\u00020[2\u000e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100¨\u0001H\u0002JE\u0010©\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010s\u001a\u00020t2\u0007\u0010¦\u0001\u001a\u00020[2\u0006\u0010n\u001a\u00020[2\u0007\u0010ª\u0001\u001a\u00020I2\u0010\b\u0002\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100¨\u0001H\u0002J\u001c\u0010¬\u0001\u001a\u00030\u00ad\u00012\u0007\u0010®\u0001\u001a\u00020*2\u0007\u0010¯\u0001\u001a\u00020[H\u0002J\u001d\u0010°\u0001\u001a\u00030±\u00012\b\u0010²\u0001\u001a\u00030\u00ad\u00012\u0007\u0010®\u0001\u001a\u00020*H\u0002J2\u0010³\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010s\u001a\u00020t2\u0006\u0010|\u001a\u00020}2\u0007\u0010¦\u0001\u001a\u00020[2\u0006\u0010n\u001a\u00020[H\u0002J$\u0010´\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0007\u0010µ\u0001\u001a\u00020f2\b\u0010¶\u0001\u001a\u00030·\u0001H\u0002J4\u0010¸\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0007\u0010¹\u0001\u001a\u00020\u001b2\u0006\u0010n\u001a\u00020[2\u0007\u0010º\u0001\u001a\u00020f2\u0007\u0010¦\u0001\u001a\u00020[H\u0002J<\u0010»\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010m\u001a\u00020'2\u0006\u0010n\u001a\u00020[2\u0007\u0010¼\u0001\u001a\u00020[2\u0007\u0010½\u0001\u001a\u00020[2\u0007\u0010¾\u0001\u001a\u00020fH\u0002J!\u0010¿\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010m\u001a\u00020'2\u0006\u0010n\u001a\u00020[H\u0002J-\u0010À\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\b\u0010Á\u0001\u001a\u00030Â\u00012\u0006\u0010n\u001a\u00020[2\b\u0010Ã\u0001\u001a\u00030Ä\u0001H\u0002J6\u0010Å\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\b\u0010Æ\u0001\u001a\u00030\u0099\u00012\u0006\u0010n\u001a\u00020[2\b\u0010Ã\u0001\u001a\u00030Ä\u00012\u0007\u0010Ç\u0001\u001a\u00020fH\u0002J5\u0010È\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\b\u0010Æ\u0001\u001a\u00030\u0099\u00012\u0007\u0010É\u0001\u001a\u00020I2\u0006\u0010n\u001a\u00020[2\u0007\u0010Ç\u0001\u001a\u00020fH\u0002J=\u0010Ê\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0007\u0010Ë\u0001\u001a\u00020f2\u0007\u0010¹\u0001\u001a\u00020\u001b2\u0007\u0010Ì\u0001\u001a\u00020f2\u0007\u0010Í\u0001\u001a\u00020f2\u0006\u0010n\u001a\u00020[H\u0002J#\u0010Î\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\b\u0010Æ\u0001\u001a\u00030\u0099\u00012\u0006\u0010n\u001a\u00020[H\u0002J5\u0010Ï\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\b\u0010Æ\u0001\u001a\u00030\u0099\u00012\u0006\u0010n\u001a\u00020[2\u0007\u0010Ç\u0001\u001a\u00020f2\u0007\u0010Ð\u0001\u001a\u00020IH\u0002J>\u0010Ñ\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\b\u0010Æ\u0001\u001a\u00030\u0099\u00012\u0006\u0010n\u001a\u00020[2\u0007\u0010¹\u0001\u001a\u00020\u001b2\u0007\u0010Ç\u0001\u001a\u00020f2\u0007\u0010Ð\u0001\u001a\u00020IH\u0002J©\u0001\u0010Ò\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0007\u0010Ó\u0001\u001a\u00020[2\u0007\u0010Ô\u0001\u001a\u00020[2\u0007\u0010Õ\u0001\u001a\u00020[2\u0007\u0010Ö\u0001\u001a\u00020[2\u0007\u0010×\u0001\u001a\u00020[2\u0007\u0010Ø\u0001\u001a\u00020[2\u0007\u0010Ù\u0001\u001a\u00020[2\u0007\u0010Ú\u0001\u001a\u00020[2\u0007\u0010Û\u0001\u001a\u00020[2\u0006\u0010n\u001a\u00020[2\u0007\u0010Ü\u0001\u001a\u00020[2\u0007\u0010Ý\u0001\u001a\u00020[2\u0007\u0010Þ\u0001\u001a\u00020\u00102\u0007\u0010ß\u0001\u001a\u00020\u00102\u0007\u0010à\u0001\u001a\u00020I2\u0007\u0010á\u0001\u001a\u00020I2\u0007\u0010Ç\u0001\u001a\u00020fH\u0002JG\u0010â\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0007\u0010ã\u0001\u001a\u00020\u00102\u0007\u0010Ô\u0001\u001a\u00020[2\u0007\u0010Ö\u0001\u001a\u00020[2\u0007\u0010ä\u0001\u001a\u00020[2\u0007\u0010å\u0001\u001a\u00020[2\u0007\u0010º\u0001\u001a\u00020fH\u0002J,\u0010æ\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020D2\u0007\u0010¹\u0001\u001a\u00020\u001e2\u0007\u0010ç\u0001\u001a\u00020[H\u0002J,\u0010è\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\b\u0010é\u0001\u001a\u00030ê\u00012\u0007\u0010¹\u0001\u001a\u00020\u001e2\u0006\u0010n\u001a\u00020[H\u0002J,\u0010ë\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\b\u0010Æ\u0001\u001a\u00030\u0099\u00012\u0007\u0010¹\u0001\u001a\u00020\u001e2\u0006\u0010n\u001a\u00020[H\u0002J3\u0010ì\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010m\u001a\u00020'2\u0006\u0010n\u001a\u00020[2\u0007\u0010¼\u0001\u001a\u00020[2\u0007\u0010½\u0001\u001a\u00020[H\u0002JG\u0010í\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0019\u0010\u0098\u0001\u001a\u0014\u0012\u0005\u0012\u00030\u0099\u00010&j\t\u0012\u0005\u0012\u00030\u0099\u0001`(2\u0007\u0010î\u0001\u001a\u00020[2\u0007\u0010ï\u0001\u001a\u00020[2\u0007\u0010ð\u0001\u001a\u00020[H\u0002J5\u0010ñ\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0007\u0010ò\u0001\u001a\u00020f2\u0007\u0010¹\u0001\u001a\u00020\u001b2\u0007\u0010ó\u0001\u001a\u00020f2\u0007\u0010ô\u0001\u001a\u00020[H\u0002J5\u0010õ\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0007\u0010ò\u0001\u001a\u00020f2\u0007\u0010\u0096\u0001\u001a\u00020\u001e2\u0007\u0010ó\u0001\u001a\u00020f2\u0007\u0010ö\u0001\u001a\u00020fH\u0002JL\u0010÷\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010s\u001a\u00020t2\u0006\u0010n\u001a\u00020[2\u000e\u0010ø\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100¨\u00012\u0007\u0010\u0082\u0001\u001a\u00020[2\u0007\u0010\u0083\u0001\u001a\u00020[2\u0007\u0010¾\u0001\u001a\u00020fH\u0002Ju\u0010ù\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010s\u001a\u00020t2\u0006\u0010m\u001a\u00020'2\u0019\u0010\u0098\u0001\u001a\u0014\u0012\u0005\u0012\u00030\u0099\u00010&j\t\u0012\u0005\u0012\u00030\u0099\u0001`(2\u0006\u0010n\u001a\u00020[2\u0007\u0010¼\u0001\u001a\u00020[2\u0007\u0010½\u0001\u001a\u00020[2\u0007\u0010¾\u0001\u001a\u00020f2\t\b\u0002\u0010ú\u0001\u001a\u00020\u001b2\t\b\u0002\u0010û\u0001\u001a\u00020IH\u0002J`\u0010ü\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010s\u001a\u00020t2\u0006\u0010m\u001a\u00020'2\b\u0010Æ\u0001\u001a\u00030\u0099\u00012\u0006\u0010n\u001a\u00020[2\u0007\u0010¼\u0001\u001a\u00020[2\u0007\u0010½\u0001\u001a\u00020[2\u0007\u0010¾\u0001\u001a\u00020f2\u0007\u0010ú\u0001\u001a\u00020\u001b2\u0007\u0010û\u0001\u001a\u00020IH\u0002JL\u0010ý\u0001\u001a\u00020\u00112\u0006\u0010v\u001a\u00020w2\u0006\u0010s\u001a\u00020t2\u0007\u0010¦\u0001\u001a\u00020[2\u0006\u0010n\u001a\u00020[2\u000e\u0010ø\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100¨\u00012\u0007\u0010\u0082\u0001\u001a\u00020[2\u0007\u0010\u0083\u0001\u001a\u00020[H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010%\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u0012\u0012\u0004\u0012\u00020*0&j\b\u0012\u0004\u0012\u00020*`(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010+\u001a\u0012\u0012\u0004\u0012\u00020*0&j\b\u0012\u0004\u0012\u00020*`(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010-\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00100\u001a\u0012\u0012\u0004\u0012\u00020\u001001j\b\u0012\u0004\u0012\u00020\u0010`2X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00107\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00108\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u001001j\b\u0012\u0004\u0012\u00020\u0010`2X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u001001j\b\u0012\u0004\u0012\u00020\u0010`2X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010<\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010=\u001a\u0012\u0012\u0004\u0012\u00020\u001001j\b\u0012\u0004\u0012\u00020\u0010`2X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010C\u001a\u0012\u0012\u0004\u0012\u00020D0&j\b\u0012\u0004\u0012\u00020D`(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020BX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020BX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010H\u001a\u00020I8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010J\u001a\u00020I8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u00020L8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020[X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\\\u001a\u0004\u0018\u00010]X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010_X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010i\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010j\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010k\u001a\u00020f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0080\u0002"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintRenderer;", "", "context", "Landroid/content/Context;", "palette", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintThemePalette;", "bitmapCache", "Ltop/bogey/touch_tool/ui/blueprint/canvas/PinBitmapCache;", "renderCache", "Ltop/bogey/touch_tool/ui/blueprint/canvas/CardRenderCache;", "perfConfig", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintPerfConfig;", "tileCache", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTileCache;", "onAsyncAssetReady", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/content/Context;Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintThemePalette;Ltop/bogey/touch_tool/ui/blueprint/canvas/PinBitmapCache;Ltop/bogey/touch_tool/ui/blueprint/canvas/CardRenderCache;Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintPerfConfig;Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTileCache;Lkotlin/jvm/functions/Function1;)V", "getRenderCache", "()Ltop/bogey/touch_tool/ui/blueprint/canvas/CardRenderCache;", "getPerfConfig", "()Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintPerfConfig;", "getTileCache", "()Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTileCache;", "viewportWorld", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "selectedBoundsWorld", "tempRectF", "Landroid/graphics/RectF;", "tempRectF2", "tempRectF3", "cardClipPath", "Landroid/graphics/Path;", "tempSrcRect", "Landroid/graphics/Rect;", "visibleCards", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "Lkotlin/collections/ArrayList;", "visibleEdges", "Ltop/bogey/touch_tool/ui/blueprint/engine/EdgeRecord;", "selectedEdges", "netFlagViewportWorld", "netFlagCandidateCards", "bottomOnlyRadii", "", "draggingCardIds", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "tileBakeWorld", "tileBakeQueryWorld", "tileBakeNetWorld", "tileContentBounds", "tileBakeCards", "tileBakeNetCards", "tileDstRectF", "dynamicCardIds", "dynamicRegularIds", "dynamicRenderList", "staticEdgeExcludedIds", "visibleTileRange", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTilePolicy$TileRange;", "patchDirtyWorldTmp", "readyTileCoords", "", "readyTileBitmaps", "Landroid/graphics/Bitmap;", "coldTileCoords", "pendingBakeCoords", "pendingBakeDistSq", "hasUncachedVisibleCards", "", "hasPendingVisibleTiles", "frameStats", "Ltop/bogey/touch_tool/ui/blueprint/canvas/UiFrameStats;", "minorLineBuf", "majorLineBuf", "axisLineBuf", "previewRouter", "Ltop/bogey/touch_tool/ui/blueprint/engine/LinkRouter;", "previewCoords", "previewPath", "shieldPath", "touchMiniPath", "flagPath", "ratsnestPath", "ratsOutCoords", "ratsInCoords", "cachedCornerRadius", "", "cornerPathEffect", "Landroid/graphics/CornerPathEffect;", "dashPathEffect", "Landroid/graphics/ComposePathEffect;", "ratsnestDashEffect", "Landroid/graphics/DashPathEffect;", "orphanFlagDashEffect", "selectedColorFilter", "Landroid/graphics/LightingColorFilter;", "cachedFilterMul", "", "cachedFilterAdd", "activeBitmapRequestCardId", "activeEditActionId", "activeEditPinId", "activeEditSubField", "prewarmCard", "card", "gridSize", "prewarmTile", "bucket", "tx", "ty", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "draw", "canvas", "Landroid/graphics/Canvas;", "viewW", "viewH", "camera", "Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;", "gesture", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine;", "forceLod0", "isScaling", "isFlinging", "drawTileModeWorld", "dragOffsetX", "dragOffsetY", "appendReadyTile", "bmp", "fillRegularContentBounds", "out", "canStayInTileModeWhileScaling", "isTileRegionEmptyOfRegularCards", "bakeTileAt", "drawSingleColdTileClipRect", "drawUnclippedStaticRegularFallback", "drawStaticRegularCardsAndFlags", "targetCanvas", "queryWorld", "cards", "netCards", "hasNetFlags", "useRenderCache", "skipSettling", "hasAnyNetFlagIntersecting", "rect", "hasAnyNetFlagInList", "pins", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "drawActiveNetFlagsOverlay", "ensureEffects", "drawDynamicGrid", "baseGridSize", "appendLine", "idx", "x1", "y1", "x2", "y2", "major", "drawEdgesForCardSet", "scale", "cardIds", "", "drawEdges", "selectedOnly", "excludedCardIds", "obtainEdgeHolder", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintRenderer$EdgeRenderHolder;", "edge", "cornerR", "obtainEdgeShader", "Landroid/graphics/LinearGradient;", "holder", "drawActiveDragPreview", "drawPreviewCoords", "count", "paint", "Landroid/graphics/Paint;", "drawDashedWorldRect", "box", "color", "drawMemoCard", "dx", "dy", "lod", "drawRegularCardLod0Local", "drawToolbarButton", "btn", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;", "expandType", "Ltop/bogey/touch_tool/bean/action/Action$ExpandType;", "drawVerticalPin", "pinNode", "cardBgColor", "drawHorizontalPin", "isRight", "drawOutlinedCircleIconButton", "iconRes", "iconTint", "strokeColor", "drawSlot", "drawWidgetCapsule", "isEditingPin", "drawValueAreaWidget", "drawValueAreaField", "boundsTop", "left", "top", "right", "bottom", "cr", "strokeW", "hintSize", "valueSize", "cx", "safeMaxW", "hint", "value", "disabled", "focused", "drawTextInBox", "text", "centerY", "textSize", "drawBitmapFitInside", "pad", "drawTouchMiniPreview", "touch", "Ltop/bogey/touch_tool/bean/pin/pin_objects/pin_scale_able/PinTouchPath;", "drawAppIconsPreview", "drawRegularCardLod1", "drawPinDots", "cardLeft", "cardTop", "r", "drawIconInBox", "resId", "tint", "inset", "drawIconInRectF", "alpha", "drawNetLabelFlags", "draggingIds", "drawNetFlagsForPinList", "clipWorld", "suppressActiveHighlight", "drawSingleNetFlag", "drawActiveNetRatsnest", "Companion", "EdgeRenderHolder", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintRenderer {
    static final int MAX_DYNAMIC_SELECTED_CARDS = 8;
    static final int WATERMARK_ALPHA = 20;
    String activeBitmapRequestCardId;
    public String activeEditActionId;
    public String activeEditPinId;
    public int activeEditSubField;
    float[] axisLineBuf;
    final PinBitmapCache bitmapCache;
    final float[] bottomOnlyRadii;
    float cachedCornerRadius;
    int cachedFilterAdd;
    int cachedFilterMul;
    final Path cardClipPath;
    int[] coldTileCoords;
    final Context context;
    CornerPathEffect cornerPathEffect;
    ComposePathEffect dashPathEffect;
    final HashSet<String> draggingCardIds;
    final HashSet<String> dynamicCardIds;
    final HashSet<String> dynamicRegularIds;
    final ArrayList<CardNode> dynamicRenderList;
    final Path flagPath;
    public final UiFrameStats frameStats;
    public boolean hasPendingVisibleTiles;
    public boolean hasUncachedVisibleCards;
    float[] majorLineBuf;
    float[] minorLineBuf;
    final ArrayList<CardNode> netFlagCandidateCards;
    final BoxF netFlagViewportWorld;
    final Function1<String, Unit> onAsyncAssetReady;
    DashPathEffect orphanFlagDashEffect;
    final BlueprintThemePalette palette;
    final BoxF patchDirtyWorldTmp;
    int[] pendingBakeCoords;
    float[] pendingBakeDistSq;
    final BlueprintPerfConfig perfConfig;
    final float[] previewCoords;
    final Path previewPath;
    final LinkRouter previewRouter;
    final float[] ratsInCoords;
    final float[] ratsOutCoords;
    DashPathEffect ratsnestDashEffect;
    final Path ratsnestPath;
    final ArrayList<Bitmap> readyTileBitmaps;
    int[] readyTileCoords;
    final CardRenderCache renderCache;
    final BoxF selectedBoundsWorld;
    LightingColorFilter selectedColorFilter;
    final ArrayList<EdgeRecord> selectedEdges;
    final Path shieldPath;
    final HashSet<String> staticEdgeExcludedIds;
    final RectF tempRectF;
    final RectF tempRectF2;
    final RectF tempRectF3;
    final Rect tempSrcRect;
    final ArrayList<CardNode> tileBakeCards;
    final ArrayList<CardNode> tileBakeNetCards;
    final BoxF tileBakeNetWorld;
    final BoxF tileBakeQueryWorld;
    final BoxF tileBakeWorld;
    final BlueprintTileCache tileCache;
    final BoxF tileContentBounds;
    final RectF tileDstRectF;
    /** 跨桶复用时 bucket1 瓦片的四分之一源矩形 */
    final Rect crossSrcRect;
    final Path touchMiniPath;
    final BoxF viewportWorld;
    final ArrayList<CardNode> visibleCards;
    final ArrayList<EdgeRecord> visibleEdges;
    final BlueprintTilePolicy.TileRange visibleTileRange;
    /** 跨桶预热用的临时瓦片范围 */
    final BlueprintTilePolicy.TileRange prewarmRange;
    /** 捏合缩放手势帧快照：手势开始渲染一帧整屏位图，期间只做位图变换，满帧流畅 */
    Bitmap gestureSnapshot;
    float snapshotScale = 1.0f;
    float snapshotTx;
    float snapshotTy;
    final android.graphics.Matrix snapshotMatrix = new android.graphics.Matrix();
    final Paint snapshotBitmapPaint = new Paint(2);
    boolean snapshotCaptureBusy;
    /** 当前瓦片金字塔活动桶（0=0.36 中距，1=0.18 远距） */
    public int activeTileBucket = 0;
    /** 手势期简化是否生效（供可见卡片数量二次判定） */
    private boolean gestureSimplifyActive = false;
    /** 可见卡片不超过此数时，手势期间也保持 LOD0 全细节 */
    private static final int GESTURE_LOD0_MAX_CARDS = 100;

    /* JADX INFO: compiled from: BlueprintRenderer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 0)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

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
            int[] iArr2 = new int[CardButtonKind.values().length];
            try {
                iArr2[CardButtonKind.EDIT_DESC.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CardButtonKind.EXPAND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CardButtonKind.PREVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CardButtonKind.TRIAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CardButtonKind.LOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CardButtonKind.COPY.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CardButtonKind.REMOVE.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[CardButtonKind.OPEN_SUBTASK.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[CardButtonKind.ADD_PARAM.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[CardButtonKind.ADD_EXEC.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[CardButtonKind.INSPECTOR.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PinWidgetKind.values().length];
            try {
                iArr3[PinWidgetKind.AREA.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[PinWidgetKind.POINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[PinWidgetKind.COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[PinWidgetKind.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[PinWidgetKind.TOUCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[PinWidgetKind.APP.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[PinWidgetKind.APPS.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[PinWidgetKind.EXECUTE_ICON.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[PinWidgetKind.ADD.ordinal()] = 9;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[PinWidgetKind.BOOLEAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[PinWidgetKind.SELECT.ordinal()] = 11;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[PinWidgetKind.MULTI_SELECT.ordinal()] = 12;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[PinWidgetKind.VALUE_AREA.ordinal()] = 13;
            } catch (NoSuchFieldError unused27) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[SlotShape.values().length];
            try {
                iArr4[SlotShape.NORMAL_CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr4[SlotShape.EXECUTE_SHIELD.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr4[SlotShape.LIST_BOX.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr4[SlotShape.MAP_SPLIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused31) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BlueprintRenderer(Context context, BlueprintThemePalette palette, PinBitmapCache bitmapCache, CardRenderCache renderCache, BlueprintPerfConfig perfConfig, BlueprintTileCache tileCache, Function1<String, Unit> onAsyncAssetReady) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(bitmapCache, "bitmapCache");
        Intrinsics.checkNotNullParameter(renderCache, "renderCache");
        Intrinsics.checkNotNullParameter(perfConfig, "perfConfig");
        Intrinsics.checkNotNullParameter(tileCache, "tileCache");
        Intrinsics.checkNotNullParameter(onAsyncAssetReady, "onAsyncAssetReady");
        this.context = context;
        this.palette = palette;
        this.bitmapCache = bitmapCache;
        this.renderCache = renderCache;
        this.perfConfig = perfConfig;
        this.tileCache = tileCache;
        this.onAsyncAssetReady = onAsyncAssetReady;
        this.viewportWorld = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.selectedBoundsWorld = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.tempRectF = new RectF();
        this.tempRectF2 = new RectF();
        this.tempRectF3 = new RectF();
        this.cardClipPath = new Path();
        this.tempSrcRect = new Rect();
        this.visibleCards = new ArrayList<>(64);
        this.visibleEdges = new ArrayList<>(128);
        this.selectedEdges = new ArrayList<>(32);
        this.netFlagViewportWorld = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.netFlagCandidateCards = new ArrayList<>(64);
        this.bottomOnlyRadii = new float[8];
        this.draggingCardIds = new HashSet<>(16);
        this.tileBakeWorld = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.tileBakeQueryWorld = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.tileBakeNetWorld = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.tileContentBounds = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.tileBakeCards = new ArrayList<>(64);
        this.tileBakeNetCards = new ArrayList<>(64);
        this.tileDstRectF = new RectF();
        this.crossSrcRect = new Rect();
        this.dynamicCardIds = new HashSet<>(16);
        this.dynamicRegularIds = new HashSet<>(16);
        this.dynamicRenderList = new ArrayList<>(16);
        this.staticEdgeExcludedIds = new HashSet<>(16);
        this.visibleTileRange = new BlueprintTilePolicy.TileRange(0, 0, 0, 0, 15, null);
        this.prewarmRange = new BlueprintTilePolicy.TileRange(0, 0, 0, 0, 15, null);
        this.patchDirtyWorldTmp = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.readyTileCoords = new int[128];
        this.readyTileBitmaps = new ArrayList<>(64);
        this.coldTileCoords = new int[128];
        this.pendingBakeCoords = new int[128];
        this.pendingBakeDistSq = new float[64];
        this.frameStats = new UiFrameStats();
        this.minorLineBuf = new float[1024];
        this.majorLineBuf = new float[512];
        this.axisLineBuf = new float[8];
        this.previewRouter = new LinkRouter();
        this.previewCoords = new float[32];
        this.previewPath = new Path();
        this.shieldPath = new Path();
        this.touchMiniPath = new Path();
        this.flagPath = new Path();
        this.ratsnestPath = new Path();
        this.ratsOutCoords = new float[64];
        this.ratsInCoords = new float[64];
        this.cachedCornerRadius = -1.0f;
        this.activeBitmapRequestCardId = "";
        this.activeEditActionId = "";
        this.activeEditPinId = "";
        this.activeEditSubField = -1;
    }

    public final CardRenderCache getRenderCache() {
        return this.renderCache;
    }

    public /* synthetic */ BlueprintRenderer(Context context, BlueprintThemePalette blueprintThemePalette, PinBitmapCache pinBitmapCache, CardRenderCache cardRenderCache, BlueprintPerfConfig blueprintPerfConfig, BlueprintTileCache blueprintTileCache, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, blueprintThemePalette, pinBitmapCache, cardRenderCache, (i & 16) != 0 ? new BlueprintPerfConfig() : blueprintPerfConfig, (i & 32) != 0 ? new BlueprintTileCache(0, 0, 3, null) : blueprintTileCache, function1);
    }

    public final BlueprintPerfConfig getPerfConfig() {
        return this.perfConfig;
    }

    public final BlueprintTileCache getTileCache() {
        return this.tileCache;
    }

    /* JADX INFO: compiled from: BlueprintRenderer.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001a\u0010\u001d\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010 \u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0013R\u001a\u0010#\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001a\u0010&\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u000b\"\u0004\b(\u0010\rR\u001a\u0010)\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u000b\"\u0004\b+\u0010\r¨\u0006,"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintRenderer$EdgeRenderHolder;", "", "<init>", "()V", "path", "Landroid/graphics/Path;", "getPath", "()Landroid/graphics/Path;", "builtVersion", "", "getBuiltVersion", "()I", "setBuiltVersion", "(I)V", "builtCornerR", "", "getBuiltCornerR", "()F", "setBuiltCornerR", "(F)V", "shader", "Landroid/graphics/LinearGradient;", "getShader", "()Landroid/graphics/LinearGradient;", "setShader", "(Landroid/graphics/LinearGradient;)V", "sx", "getSx", "setSx", "sy", "getSy", "setSy", "ex", "getEx", "setEx", "ey", "getEy", "setEy", "c1", "getC1", "setC1", "c2", "getC2", "setC2", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    static final class EdgeRenderHolder {
        int c1;
        int c2;
        float ex;
        float ey;
        LinearGradient shader;
        float sx;
        float sy;
        final Path path = new Path();
        int builtVersion = -1;
        float builtCornerR = -1.0f;

        public final Path getPath() {
            return this.path;
        }

        public final int getBuiltVersion() {
            return this.builtVersion;
        }

        public final void setBuiltVersion(int i) {
            this.builtVersion = i;
        }

        public final float getBuiltCornerR() {
            return this.builtCornerR;
        }

        public final void setBuiltCornerR(float f) {
            this.builtCornerR = f;
        }

        public final LinearGradient getShader() {
            return this.shader;
        }

        public final void setShader(LinearGradient linearGradient) {
            this.shader = linearGradient;
        }

        public final float getSx() {
            return this.sx;
        }

        public final void setSx(float f) {
            this.sx = f;
        }

        public final float getSy() {
            return this.sy;
        }

        public final void setSy(float f) {
            this.sy = f;
        }

        public final float getEx() {
            return this.ex;
        }

        public final void setEx(float f) {
            this.ex = f;
        }

        public final float getEy() {
            return this.ey;
        }

        public final void setEy(float f) {
            this.ey = f;
        }

        public final int getC1() {
            return this.c1;
        }

        public final void setC1(int i) {
            this.c1 = i;
        }

        public final int getC2() {
            return this.c2;
        }

        public final void setC2(int i) {
            this.c2 = i;
        }
    }

    public final boolean prewarmCard(CardNode card, float gridSize) {
        Intrinsics.checkNotNullParameter(card, "card");
        if (this.activeEditActionId.length() <= 0 || !Intrinsics.areEqual(card.actionId, this.activeEditActionId)) {
            return this.renderCache.prewarmCard(card, this.palette.themeVersion, new BlueprintRenderer$$ExternalSyntheticLambda1(this, gridSize));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prewarmCard$lambda$0(BlueprintRenderer blueprintRenderer, float f, Canvas localCanvas, CardNode c) {
        Intrinsics.checkNotNullParameter(localCanvas, "localCanvas");
        Intrinsics.checkNotNullParameter(c, "c");
        blueprintRenderer.drawRegularCardLod0Local(localCanvas, c, f);
        return Unit.INSTANCE;
    }

    public final boolean prewarmTile(int bucket, int tx, int ty, BlueprintScene scene, float gridSize) {
        CardNode cardNode;
        Intrinsics.checkNotNullParameter(scene, "scene");
        boolean z = false;
        if (this.tileCache.getFreshTile(bucket, tx, ty) == null && !this.tileCache.isKnownEmpty(bucket, tx, ty)) {
            if (this.tileCache.getRemainingBitmapCapacity() <= 0) {
                return false;
            }
            this.dynamicRegularIds.clear();
            int size = scene.selectedIds.size();
            z = true;
            if (1 <= size && size < 9) {
                Iterator<String> it = scene.selectedIds.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    String next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    String str = next;
                    CardNode cardNode2 = scene.nodeMap.get(str);
                    if (cardNode2 != null && !cardNode2.isMemo) {
                        this.dynamicRegularIds.add(str);
                    }
                }
            }
            if (this.activeEditActionId.length() > 0 && (cardNode = scene.nodeMap.get(this.activeEditActionId)) != null && !cardNode.isMemo) {
                this.dynamicRegularIds.add(this.activeEditActionId);
            }
            this.tileCache.syncExcludedCards(this.dynamicRegularIds, scene, gridSize);
            bakeTileAt(bucket, tx, ty, scene, gridSize);
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0395  */
    /* JADX WARN: Code duplicated, block: B:140:0x03ce  */
    public final void draw(Canvas canvas, float viewW, float viewH, BlueprintScene scene, Camera2D camera, BlueprintGestureMachine gesture, boolean forceLod0, boolean isScaling, boolean isFlinging) {
        float f;
        float f2;
        float f3;
        String str;
        Camera2D camera2D;
        long j;
        boolean zDrawCachedOnly;
        int i;
        String activeResizingMemoId;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(camera, "camera");
        float f4 = 0.0f;
        if (viewW <= 0.0f || viewH <= 0.0f) {
            return;
        }
        // === 手势帧快照：捏合缩放期间用整屏位图按相机差值变换贴出 ===
        // 手势开始时离屏渲染一帧（内容全细节），之后每帧只做一次 drawBitmap，
        // 彻底消除缩放过程中的全量重绘卡顿；放大过多时重拍快照保清晰度
        if (isScaling && !isFlinging && !this.snapshotCaptureBusy) {
            if (this.gestureSnapshot == null || this.gestureSnapshot.isRecycled()) {
                this.snapshotCaptureBusy = true;
                try {
                    int bw = (int) viewW;
                    int bh = (int) viewH;
                    if (bw > 0 && bh > 0) {
                        Bitmap snapBmp = Bitmap.createBitmap(bw, bh, Bitmap.Config.ARGB_8888);
                        draw(new Canvas(snapBmp), viewW, viewH, scene, camera, gesture, forceLod0, isScaling, isFlinging);
                        this.gestureSnapshot = snapBmp;
                        this.snapshotScale = camera.scale;
                        this.snapshotTx = camera.tx;
                        this.snapshotTy = camera.ty;
                    }
                } finally {
                    this.snapshotCaptureBusy = false;
                }
                if (this.gestureSnapshot != null) {
                    canvas.drawBitmap(this.gestureSnapshot, 0.0f, 0.0f, (Paint) null);
                    return;
                }
            } else {
                float k = camera.scale / this.snapshotScale;
                if (k > 1.6f || k < 0.5f) {
                    // 变焦幅度过大：丢弃旧快照重拍，避免放大后明显发糊
                    this.gestureSnapshot = null;
                    draw(canvas, viewW, viewH, scene, camera, gesture, forceLod0, isScaling, isFlinging);
                    return;
                }
                // 快照像素 x 对应世界坐标 (x - t0x)/s0，目标屏幕 s*p + t：
                // x' = k*x + (tx - k*t0x)
                this.snapshotMatrix.reset();
                this.snapshotMatrix.postScale(k, k);
                this.snapshotMatrix.postTranslate(camera.tx - k * this.snapshotTx, camera.ty - k * this.snapshotTy);
                canvas.drawBitmap(this.gestureSnapshot, this.snapshotMatrix, this.snapshotBitmapPaint);
                return;
            }
        } else if (!isScaling && this.gestureSnapshot != null) {
            this.gestureSnapshot = null;
        }
        this.hasUncachedVisibleCards = false;
        this.hasPendingVisibleTiles = false;
        this.frameStats.resetFrame();
        this.frameStats.totalCards = scene.regularNodes.size() + scene.memoNodes.size();
        this.frameStats.totalEdges = scene.getEdgeCache().edges.size();
        this.frameStats.scale = camera.scale;
        float f5 = scene.gridSize;
        ensureEffects(f5);
        long jNanoTime = System.nanoTime();
        drawDynamicGrid(canvas, viewW, viewH, camera, f5);
        this.frameStats.gridNs = System.nanoTime() - jNanoTime;
        int dshSaveCount = canvas.save();
        canvas.translate(camera.tx, camera.ty);
        canvas.scale(camera.scale, camera.scale);
        camera.fillViewportWorldRect(viewW, viewH, this.viewportWorld);
        float f6 = f5;
        float f7 = -(f6 * 2.0f);
        this.viewportWorld.inset(f7, f7);
        boolean z = gesture != null && gesture.getState() == BlueprintGestureMachine.State.DRAG_CARD;
        if (z) {
            Intrinsics.checkNotNull(gesture);
            f = gesture.dragVisualDeltaWorldX;
        } else {
            f = 0.0f;
        }
        if (z) {
            Intrinsics.checkNotNull(gesture);
            f2 = gesture.dragVisualDeltaWorldY;
        } else {
            f2 = 0.0f;
        }
        this.draggingCardIds.clear();
        if (z) {
            Iterator<String> it = scene.selectedIds.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str2 = next;
                CardNode cardNode = scene.nodeMap.get(str2);
                if (cardNode != null && !cardNode.action.isLocked()) {
                    this.draggingCardIds.add(str2);
                }
            }
        }
        long jNanoTime2 = System.nanoTime();
        scene.getEdgeCache().flushDirtyGeometries(scene, f6);
        if (!z || this.draggingCardIds.isEmpty()) {
            f3 = f2;
        } else {
            f3 = f2;
            scene.getEdgeCache().updateDraggingEdges(scene, f6, this.draggingCardIds, f, f3);
        }
        this.frameStats.edgeFlushNs = System.nanoTime() - jNanoTime2;
        // 用户偏好：任何情况下不简化。LOD 恒为 0（全细节），
        // 远视角清晰度由瓦片缓存保障，常规路径不再按缩放降级为 LOD1
        this.gestureSimplifyActive = false;
        int iResolveLod = 0;
        this.frameStats.lod = iResolveLod;
        this.dynamicCardIds.clear();
        if (!this.draggingCardIds.isEmpty()) {
            this.dynamicCardIds.addAll(this.draggingCardIds);
        }
        if (!scene.selectedIds.isEmpty() && scene.selectedIds.size() <= 8) {
            this.dynamicCardIds.addAll(scene.selectedIds);
        }
        if (gesture != null && (activeResizingMemoId = gesture.getActiveResizingMemoId()) != null && activeResizingMemoId.length() > 0) {
            this.dynamicCardIds.add(activeResizingMemoId);
        }
        if (this.activeEditActionId.length() > 0) {
            this.dynamicCardIds.add(this.activeEditActionId);
        }
        boolean zShouldUseTileMode = BlueprintTilePolicy.INSTANCE.shouldUseTileMode(camera.scale, iResolveLod, forceLod0, this.perfConfig.disableTileCache);
        if (zShouldUseTileMode && isScaling) {
            zShouldUseTileMode = canStayInTileModeWhileScaling(scene, f6);
        }
        this.frameStats.tileMode = zShouldUseTileMode;
        if (zShouldUseTileMode) {
            drawTileModeWorld(canvas, scene, camera, gesture, f6, isScaling, isFlinging, f, f3);
            canvas.restoreToCount(dshSaveCount);
            return;
        }
        if (this.tileCache.hasExcludedCards()) {
            this.tileCache.syncExcludedCards(SetsKt.emptySet(), scene, f6);
        }
        int size = scene.memoNodes.size();
        int i2 = 0;
        while (true) {
            str = "get(...)";
            if (i2 >= size) {
                break;
            }
            CardNode cardNode2 = scene.memoNodes.get(i2);
            Intrinsics.checkNotNullExpressionValue(cardNode2, "get(...)");
            CardNode cardNode3 = cardNode2;
            float f8 = this.draggingCardIds.contains(cardNode3.actionId) ? f : f4;
            float f9 = this.draggingCardIds.contains(cardNode3.actionId) ? f3 : f4;
            if (this.viewportWorld.intersects(cardNode3.worldRect.left + f8, cardNode3.worldRect.top + f9, cardNode3.worldRect.right + f8, cardNode3.worldRect.bottom + f9)) {
                float f10 = f8;
                i = iResolveLod;
                drawMemoCard(canvas, cardNode3, f6, f10, f9, i);
            } else {
                i = iResolveLod;
            }
            i2++;
            iResolveLod = i;
            f4 = 0.0f;
        }
        int i3 = iResolveLod;
        if (!this.perfConfig.hideEdges) {
            long jNanoTime3 = System.nanoTime();
            drawEdges$default(this, canvas, scene, camera.scale, f6, false, null, 32, null);
            this.frameStats.edgesNs += System.nanoTime() - jNanoTime3;
        }
        long jNanoTime4 = System.nanoTime();
        scene.getSpatialGrid().queryRect(this.viewportWorld, this.visibleCards);
        if (this.visibleCards.size() > 1) {
            CollectionsKt.sortWith(this.visibleCards, new BlueprintRenderer$$ExternalSyntheticLambda5(new BlueprintRenderer$$ExternalSyntheticLambda4()));
        }
        this.renderCache.ensureCapacityForVisibleCount(this.visibleCards.size());
        // 手势期简化仅在可见卡片较多时生效：卡片不多就升回 LOD0 全细节，
        // 避免捏合缩放在 0.3~0.5 区间"糊一下"（瓦片未就绪时走常规路径的场景）
        if (i3 != 0 && this.gestureSimplifyActive && this.visibleCards.size() <= GESTURE_LOD0_MAX_CARDS) {
            i3 = 0;
            this.frameStats.lod = 0;
        }
        this.frameStats.cardsQueryNs = System.nanoTime() - jNanoTime4;
        boolean z2 = this.renderCache.isSupported(canvas) && !this.perfConfig.disableRenderNode;
        long jNanoTime5 = System.nanoTime();
        int size2 = this.visibleCards.size();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i8 < size2) {
            CardNode cardNode4 = this.visibleCards.get(i8);
            String str3 = str;
            Intrinsics.checkNotNullExpressionValue(cardNode4, str3);
            CardNode cardNode5 = cardNode4;
            int i9 = i8;
            if (cardNode5.isMemo) {
                j = jNanoTime5;
                str = str3;
                size2 = size2;
            } else {
                str = str3;
                boolean zContains = this.draggingCardIds.contains(cardNode5.actionId);
                float f11 = zContains ? f : 0.0f;
                float f12 = zContains ? f3 : 0.0f;
                j = jNanoTime5;
                if (this.viewportWorld.intersects(cardNode5.worldRect.left + f11, cardNode5.worldRect.top + f12, cardNode5.worldRect.right + f11, cardNode5.worldRect.bottom + f12)) {
                    int i10 = i4 + 1;
                    if (i3 == 0) {
                        if (this.activeEditActionId.length() <= 0 || !Intrinsics.areEqual(cardNode5.actionId, this.activeEditActionId)) {
                            f6 = f6;
                            if (z2) {
                                if (f11 != 0.0f) {
                                    canvas.save();
                                    canvas.translate(f11, f12);
                                    zDrawCachedOnly = this.renderCache.drawCachedOnly(canvas, cardNode5, this.palette.themeVersion);
                                    canvas.restore();
                                } else {
                                    if (!(f12 == 0.0f)) {
                                        canvas.save();
                                        canvas.translate(f11, f12);
                                        zDrawCachedOnly = this.renderCache.drawCachedOnly(canvas, cardNode5, this.palette.themeVersion);
                                        canvas.restore();
                                    } else {
                                        zDrawCachedOnly = this.renderCache.drawCachedOnly(canvas, cardNode5, this.palette.themeVersion);
                                    }
                                }
                                if (zDrawCachedOnly) {
                                    i7++;
                                } else {
                                    if (f11 == 0.0f) {
                                        if (!(f12 == 0.0f)) {
                                            canvas.save();
                                            canvas.translate(f11, f12);
                                            this.renderCache.drawCard(canvas, cardNode5, this.palette.themeVersion, new BlueprintRenderer$$ExternalSyntheticLambda6(this, f6));
                                            canvas.restore();
                                        } else {
                                            this.renderCache.drawCard(canvas, cardNode5, this.palette.themeVersion, new BlueprintRenderer$$ExternalSyntheticLambda7(this, f6));
                                        }
                                    } else {
                                        canvas.save();
                                        canvas.translate(f11, f12);
                                        this.renderCache.drawCard(canvas, cardNode5, this.palette.themeVersion, new BlueprintRenderer$$ExternalSyntheticLambda6(this, f6));
                                        canvas.restore();
                                    }
                                    i6++;
                                }
                            } else {
                                canvas.save();
                                canvas.translate(cardNode5.worldRect.left + f11, cardNode5.worldRect.top + f12);
                                drawRegularCardLod0Local(canvas, cardNode5, f6);
                                canvas.restore();
                                i5++;
                            }
                            i4 = i10;
                            i9 = i9;
                        } else {
                            canvas.save();
                            canvas.translate(cardNode5.worldRect.left + f11, cardNode5.worldRect.top + f12);
                            f6 = f6;
                            drawRegularCardLod0Local(canvas, cardNode5, f6);
                            canvas.restore();
                            i5++;
                        }
                        i4 = i10;
                        i9 = i9;
                    } else {
                        f6 = f6;
                        i7 = i7;
                        float f13 = f11;
                        i9 = i9;
                        drawRegularCardLod1(canvas, cardNode5, f6, f13, f12);
                        i5++;
                        i4 = i10;
                        i6 = i6;
                        i7 = i7;
                    }
                }
                i8 = i9 + 1;
                size2 = size2;
                jNanoTime5 = j;
                f6 = f6;
            }
            i6 = i6;
            i5 = i5;
            i7 = i7;
            i8 = i9 + 1;
            size2 = size2;
            jNanoTime5 = j;
            f6 = f6;
        }
        float f14 = f6;
        this.frameStats.cardsDrawNs = System.nanoTime() - jNanoTime5;
        this.frameStats.visibleCards = i4;
        this.frameStats.cacheHits = i7;
        this.frameStats.coldRecords = i6;
        this.frameStats.directDraws = i5;
        long jNanoTime6 = System.nanoTime();
        drawNetLabelFlags(canvas, scene, f14, this.draggingCardIds, f, f3, i3);
        this.frameStats.netFlagsNs = System.nanoTime() - jNanoTime6;
        if (this.perfConfig.hideEdges || scene.selectedIds.isEmpty()) {
            camera2D = camera;
        } else {
            long jNanoTime7 = System.nanoTime();
            camera2D = camera;
            drawEdges$default(this, canvas, scene, camera2D.scale, f14, true, null, 32, null);
            this.frameStats.edgesNs += System.nanoTime() - jNanoTime7;
        }
        if (gesture != null && (gesture.getState() == BlueprintGestureMachine.State.DRAG_PIN || gesture.getState() == BlueprintGestureMachine.State.DRAG_LINK)) {
            drawActiveDragPreview(canvas, scene, gesture, camera2D.scale, f14);
        }
        if (scene.activeNetName.length() > 0 && i3 == 0) {
            drawActiveNetRatsnest(canvas, scene, camera2D.scale, f14, this.draggingCardIds, f, f3);
        }
        if (gesture != null && gesture.getState() == BlueprintGestureMachine.State.MARQUEE_SELECT) {
            drawDashedWorldRect(canvas, gesture.marqueeWorldRect, f14, this.palette.colorPrimaryVariant, camera2D.scale);
        } else if (!scene.selectedIds.isEmpty() && scene.computeSelectedCardsBounds(this.selectedBoundsWorld)) {
            this.selectedBoundsWorld.offset(f, f3);
            float f15 = -f14;
            this.selectedBoundsWorld.inset(f15, f15);
            drawDashedWorldRect(canvas, this.selectedBoundsWorld, f14, this.palette.colorPrimaryVariant, camera2D.scale);
        }
        drawRunBadgeOverlay(canvas, scene, f6);
        canvas.restoreToCount(dshSaveCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int draw$lambda$2(CardNode cardNode, CardNode cardNode2) {
        return Intrinsics.compare(cardNode.zOrder, cardNode2.zOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int draw$lambda$3(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit draw$lambda$4(BlueprintRenderer blueprintRenderer, float f, Canvas localCanvas, CardNode c) {
        Intrinsics.checkNotNullParameter(localCanvas, "localCanvas");
        Intrinsics.checkNotNullParameter(c, "c");
        blueprintRenderer.drawRegularCardLod0Local(localCanvas, c, f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit draw$lambda$5(BlueprintRenderer blueprintRenderer, float f, Canvas localCanvas, CardNode c) {
        Intrinsics.checkNotNullParameter(localCanvas, "localCanvas");
        Intrinsics.checkNotNullParameter(c, "c");
        blueprintRenderer.drawRegularCardLod0Local(localCanvas, c, f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:231:0x01f6 A[EDGE_INSN: B:231:0x01f6->B:56:0x01f6 BREAK  A[LOOP:3: B:42:0x0177->B:54:0x01e4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x01e4 A[LOOP:3: B:42:0x0177->B:54:0x01e4, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v20, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    final void drawTileModeWorld(Canvas canvas, BlueprintScene scene, Camera2D camera, BlueprintGestureMachine gesture, float gridSize, boolean isScaling, boolean isFlinging, float dragOffsetX, float dragOffsetY) {
        String str;
        String str2;
        int i;
        int i2;
        int i3;
        int r15 = 0;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        CardNode cardNode;
        Camera2D camera2D;
        int i8;
        String str3;
        Canvas canvas2 = canvas;
        float f2 = gridSize;
        int size = scene.memoNodes.size();
        int i9 = 0;
        while (true) {
            str = "get(...)";
            if (i9 >= size) {
                break;
            }
            CardNode cardNode2 = scene.memoNodes.get(i9);
            Intrinsics.checkNotNullExpressionValue(cardNode2, "get(...)");
            CardNode cardNode3 = cardNode2;
            float f3 = this.draggingCardIds.contains(cardNode3.actionId) ? dragOffsetX : 0.0f;
            float f4 = this.draggingCardIds.contains(cardNode3.actionId) ? dragOffsetY : 0.0f;
            if (this.viewportWorld.intersects(cardNode3.worldRect.left + f3, cardNode3.worldRect.top + f4, cardNode3.worldRect.right + f3, cardNode3.worldRect.bottom + f4)) {
                drawMemoCard(canvas, cardNode3, gridSize, f3, f4, 0);
            }
            i9++;
        }
        this.staticEdgeExcludedIds.clear();
        this.staticEdgeExcludedIds.addAll(scene.selectedIds);
        this.staticEdgeExcludedIds.addAll(this.draggingCardIds);
        if (!this.perfConfig.hideEdges) {
            long jNanoTime = System.nanoTime();
            drawEdges(canvas, scene, camera.scale, gridSize, false, this.staticEdgeExcludedIds);
            this.frameStats.edgesNs += System.nanoTime() - jNanoTime;
        }
        this.dynamicRegularIds.clear();
        Iterator<String> it = this.dynamicCardIds.iterator();
        String str4 = "iterator(...)";
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            str2 = "next(...)";
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str5 = next;
            CardNode cardNode4 = scene.nodeMap.get(str5);
            if (cardNode4 != null && !cardNode4.isMemo) {
                this.dynamicRegularIds.add(str5);
            }
        }
        this.tileCache.syncExcludedCards(this.dynamicRegularIds, scene, f2);
        // 按当前缩放解析活动桶（带滞回），全帧统一使用
        int i10 = BlueprintTilePolicy.INSTANCE.resolveBucket(camera.scale);
        this.activeTileBucket = i10;
        if (!scene.regularNodes.isEmpty() && fillRegularContentBounds(scene, f2, this.tileContentBounds)) {
            BlueprintTilePolicy.INSTANCE.computeClippedTileRange(this.viewportWorld, this.tileContentBounds, i10, this.visibleTileRange);
            i = 0;
        } else {
            i = 0;
            this.visibleTileRange.minTx = 0;
            this.visibleTileRange.maxTx = -1;
            this.visibleTileRange.minTy = 0;
            this.visibleTileRange.maxTy = -1;
        }
        this.tileCache.ensureBitmapCapacity(RangesKt.coerceAtLeast((this.visibleTileRange.maxTx - this.visibleTileRange.minTx) + 1, i) * RangesKt.coerceAtLeast((this.visibleTileRange.maxTy - this.visibleTileRange.minTy) + 1, i));
        long jNanoTime2 = System.nanoTime();
        this.readyTileBitmaps.clear();
        float centerX = this.viewportWorld.getCenterX();
        float centerY = this.viewportWorld.getCenterY();
        int i11 = this.visibleTileRange.minTy;
        int i12 = this.visibleTileRange.maxTy;
        String str6 = "copyOf(...)";
        if (i11 <= i12) {
            int i13 = i;
            int i14 = i13;
            // 修复：移植版此双重循环的列推进条件被反编译弄反（非最后一列即 break），
            // 导致每行只有第一列瓦片被检查/烘焙/绘制，其余列的卡片整块消失。
            // 这里重写为标准的行列完整遍历。
            for (int ty = i11; ty <= i12; ty++) {
                for (int tx = this.visibleTileRange.minTx; tx <= this.visibleTileRange.maxTx; tx++) {
                    Bitmap freshTile = this.tileCache.getFreshTile(i10, tx, ty);
                    if (freshTile != null) {
                        appendReadyTile(tx, ty, freshTile);
                    } else if (!this.tileCache.isKnownEmpty(i10, tx, ty)) {
                        // 跨桶复用：另一桶有现成瓦片时直接缩放贴图覆盖（仅用 fresh，
                        // 内容保证最新），不再入队烘焙，缩放过渡期避免全量重绘卡顿
                        if (tryDrawCrossBucketTile(canvas2, i10, tx, ty)) {
                            i14++;
                            continue;
                        }
                        int i17 = i13 * 2;
                        int i18 = i17 + 1;
                        int[] iArr = this.pendingBakeCoords;
                        if (i18 >= iArr.length) {
                            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
                            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, str6);
                            this.pendingBakeCoords = iArrCopyOf;
                            float[] fArr = this.pendingBakeDistSq;
                            float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length * 2);
                            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, str6);
                            this.pendingBakeDistSq = fArrCopyOf;
                        }
                        BlueprintTilePolicy.INSTANCE.fillTileWorldRect(i10, tx, ty, this.tileBakeWorld);
                        float centerX2 = this.tileBakeWorld.getCenterX() - centerX;
                        float centerY2 = this.tileBakeWorld.getCenterY() - centerY;
                        int[] iArr2 = this.pendingBakeCoords;
                        iArr2[i17] = tx;
                        iArr2[i18] = ty;
                        this.pendingBakeDistSq[i13] = (centerX2 * centerX2) + (centerY2 * centerY2);
                        i13++;
                    }
                    i14++;
                }
            }
            i2 = i13;
            i3 = i14;
        } else {
            str6 = "copyOf(...)";
            str4 = "iterator(...)";
            str2 = "next(...)";
            str = str;
            i2 = 0;
            i3 = 0;
        }
        if (i2 > 0) {
            for (int i19 = 1; i19 < i2; i19++) {
                float f5 = this.pendingBakeDistSq[i19];
                int[] iArr3 = this.pendingBakeCoords;
                int i20 = i19 * 2;
                int i21 = iArr3[i20];
                int i22 = iArr3[i20 + 1];
                int i23 = i19 - 1;
                while (i23 >= 0) {
                    float[] fArr2 = this.pendingBakeDistSq;
                    float f6 = fArr2[i23];
                    if (f6 <= f5) {
                        break;
                    }
                    int i24 = i23 + 1;
                    fArr2[i24] = f6;
                    int[] iArr4 = this.pendingBakeCoords;
                    int i25 = i24 * 2;
                    int i26 = i23 * 2;
                    iArr4[i25] = iArr4[i26];
                    iArr4[i25 + 1] = iArr4[i26 + 1];
                    i23--;
                }
                int i27 = i23 + 1;
                this.pendingBakeDistSq[i27] = f5;
                int[] iArr5 = this.pendingBakeCoords;
                int i28 = i27 * 2;
                iArr5[i28] = i21;
                iArr5[i28 + 1] = i22;
            }
            if (isScaling) {
                i8 = 0;
            } else if (isFlinging) {
                i8 = 1;
            } else {
                i8 = (gesture == null || gesture.getState() == BlueprintGestureMachine.State.NONE) ? 3 : 2;
            }
            long jNanoTime3 = System.nanoTime();
            int i29 = 0;
            int i30 = 0;
            int i31 = 0;
            int i32 = 0;
            while (i30 < i2) {
                int[] iArr6 = this.pendingBakeCoords;
                int i33 = i30 * 2;
                int i34 = iArr6[i33];
                int i35 = iArr6[i33 + 1];
                boolean z = (isScaling || isFlinging || i29 != 0) ? false : true;
                // 缩放期间也允许烤 1 张：瓦片在缩放过程中持续补齐，
                // 配合跨桶复用把过渡期全量重绘的范围压到最小
                int bakeLimit = isScaling ? 1 : i8;
                if (i29 < bakeLimit && (z || System.nanoTime() - jNanoTime3 < BlueprintTilePolicy.BAKE_BUDGET_NS)) {
                    String str7 = str6;
                    int i36 = i29;
                    Bitmap bitmapBakeTileAt = bakeTileAt(i10, i34, i35, scene, gridSize);
                    if (bitmapBakeTileAt == null || bitmapBakeTileAt.isRecycled()) {
                        i29 = i36;
                    } else {
                        appendReadyTile(i34, i35, bitmapBakeTileAt);
                        i29 = i36 + 1;
                    }
                    Unit unit = Unit.INSTANCE;
                    str3 = str7;
                } else {
                    String str8 = str6;
                    int i37 = i29;
                    if (!isScaling) {
                        this.hasPendingVisibleTiles = true;
                    }
                    Bitmap staleTile = this.tileCache.getStaleTile(i10, i34, i35);
                    if (staleTile != null) {
                        appendReadyTile(i34, i35, staleTile);
                        Unit unit2 = Unit.INSTANCE;
                        str3 = str8;
                    } else {
                        int i38 = i32 * 2;
                        int i39 = i38 + 1;
                        int[] iArr7 = this.coldTileCoords;
                        if (i39 >= iArr7.length) {
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr7, iArr7.length * 2);
                            str3 = str8;
                            Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, str3);
                            this.coldTileCoords = iArrCopyOf2;
                        } else {
                            str3 = str8;
                        }
                        int[] iArr8 = this.coldTileCoords;
                        iArr8[i38] = i34;
                        iArr8[i39] = i35;
                        Integer.valueOf(i32);
                        i32++;
                    }
                    Integer.valueOf(i31);
                    i31++;
                    i29 = i37;
                }
                i30++;
                str6 = str3;
            }
            r15 = 1;
            i5 = i29;
            i6 = i31;
            i7 = i32;
            i4 = 3;
        } else {
            r15 = 1;
            i4 = 3;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        // 空白帧兜底：本帧既没有现成瓦片可贴、也没有冷瓦片直绘，但确实存在待烘焙的
        // 非空瓦片时，属于异常状态，强制走全量绘制，保证画面永远不会因瓦片失效而空白
        // 跨桶预热：当前桶无待烘焙瓦片且不在缩放时，为另一桶烤 1 张视口内瓦片，
        // 让跨桶切换时几乎总有现成瓦片可复用，避免过渡期全量重绘
        if (i2 == 0 && !isScaling && this.tileCache.getRemainingBitmapCapacity() > 0) {
            int otherBucket = i10 == 0 ? 1 : 0;
            BlueprintTilePolicy.INSTANCE.computeClippedTileRange(this.viewportWorld, this.tileContentBounds, otherBucket, this.prewarmRange);
            if (!this.prewarmRange.isEmpty()) {
                boolean baked = false;
                for (int pty = this.prewarmRange.minTy; pty <= this.prewarmRange.maxTy && !baked; pty++) {
                    for (int ptx = this.prewarmRange.minTx; ptx <= this.prewarmRange.maxTx; ptx++) {
                        if (this.tileCache.getFreshTile(otherBucket, ptx, pty) == null && !this.tileCache.isKnownEmpty(otherBucket, ptx, pty)) {
                            bakeTileAt(otherBucket, ptx, pty, scene, gridSize);
                            baked = true;
                            break;
                        }
                    }
                }
            }
        }
        if (i7 > i4 || (i2 > 0 && i7 == 0 && this.readyTileBitmaps.isEmpty() && !isScaling)) {
            drawUnclippedStaticRegularFallback(canvas2, scene, f2);
        } else {
            // 存在未就绪瓦片时先全量兜底再叠瓦片：缩放进入未烘焙区域时
            // 卡片先以真实内容显示，瓦片烤好后无缝覆盖，不再"消失后跳回"
            if (i2 > 0) {
                drawUnclippedStaticRegularFallback(canvas2, scene, f2);
            }
            int size2 = this.readyTileBitmaps.size();
            for (int i40 = 0; i40 < size2; i40++) {
                int[] iArr9 = this.readyTileCoords;
                int i41 = i40 * 2;
                BlueprintTilePolicy.INSTANCE.fillTileWorldRect(i10, iArr9[i41], iArr9[i41 + r15], this.tileBakeWorld);
                this.tileDstRectF.set(this.tileBakeWorld.left, this.tileBakeWorld.top, this.tileBakeWorld.right, this.tileBakeWorld.bottom);
                canvas2.drawBitmap(this.readyTileBitmaps.get(i40), this.tileCache.tileSrcRect, this.tileDstRectF, this.palette.tileBitmapPaint);
            }
            for (int i42 = 0; i42 < i7; i42++) {
                int[] iArr10 = this.coldTileCoords;
                int i43 = i42 * 2;
                drawSingleColdTileClipRect(canvas, 0, iArr10[i43], iArr10[i43 + r15], scene, gridSize);
            }
        }
        this.readyTileBitmaps.clear();
        this.frameStats.cardsDrawNs = System.nanoTime() - jNanoTime2;
        this.frameStats.tileHits = i3;
        this.frameStats.tileBakes = i5;
        this.frameStats.tileFallbacks = i6;
        this.frameStats.tileCold = i7;
        // 落定判定用当前活动桶：硬编码 bucket0 会让远桶时落定状态错乱
        this.tileCache.pruneSettledCards(this.activeTileBucket, scene, this.viewportWorld);
        Set<String> settlingCardIds = this.tileCache.getSettlingCardIds();
        Set<String> set = settlingCardIds;
        if (!set.isEmpty() && !isScaling) {
            this.hasPendingVisibleTiles = r15 != 0;
        }
        if (this.dynamicRegularIds.isEmpty() && set.isEmpty()) {
            f = f2;
        } else {
            this.dynamicRenderList.clear();
            Iterator<String> it2 = this.dynamicRegularIds.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, str4);
            while (it2.hasNext()) {
                String next2 = it2.next();
                String str9 = str2;
                Intrinsics.checkNotNullExpressionValue(next2, str9);
                CardNode cardNode5 = scene.nodeMap.get(next2);
                if (cardNode5 != null && !cardNode5.isMemo) {
                    this.dynamicRenderList.add(cardNode5);
                }
                str2 = str9;
            }
            for (String str10 : settlingCardIds) {
                if (!this.dynamicRegularIds.contains(str10) && (cardNode = scene.nodeMap.get(str10)) != null && !cardNode.isMemo) {
                    this.dynamicRenderList.add(cardNode);
                }
            }
            if (this.dynamicRenderList.size() > r15) {
                CollectionsKt.sortWith(this.dynamicRenderList, new BlueprintRenderer$$ExternalSyntheticLambda14(new BlueprintRenderer$$ExternalSyntheticLambda13()));
            }
            int r14 = (!this.renderCache.isSupported(canvas2) || this.perfConfig.disableRenderNode) ? 0 : r15;
            int size3 = this.dynamicRenderList.size();
            int i44 = 0;
            int r16 = r14;
            while (i44 < size3) {
                CardNode cardNode6 = this.dynamicRenderList.get(i44);
                String str11 = str;
                Intrinsics.checkNotNullExpressionValue(cardNode6, str11);
                CardNode cardNode7 = cardNode6;
                boolean zContains = this.draggingCardIds.contains(cardNode7.actionId);
                float f7 = zContains ? dragOffsetX : 0.0f;
                float f8 = zContains ? dragOffsetY : 0.0f;
                if (this.viewportWorld.intersects(cardNode7.worldRect.left + f7, cardNode7.worldRect.top + f8, cardNode7.worldRect.right + f7, cardNode7.worldRect.bottom + f8)) {
                    boolean z2 = this.activeEditActionId.length() > 0 && Intrinsics.areEqual(cardNode7.actionId, this.activeEditActionId);
                    if (r16 == 0 || z2) {
                        canvas.save();
                        canvas2.translate(cardNode7.worldRect.left + f7, cardNode7.worldRect.top + f8);
                        drawRegularCardLod0Local(canvas2, cardNode7, f2);
                        canvas.restore();
                    } else if (f7 != 0.0f || f8 != 0.0f) {
                        canvas.save();
                        canvas2.translate(f7, f8);
                        this.renderCache.drawCard(canvas2, cardNode7, this.palette.themeVersion, new BlueprintRenderer$$ExternalSyntheticLambda15(this, f2));
                        canvas.restore();
                    } else {
                        this.renderCache.drawCard(canvas2, cardNode7, this.palette.themeVersion, new BlueprintRenderer$$ExternalSyntheticLambda16(this, f2));
                    }
                    if (cardNode7.hasVisibleNetFlags) {
                        float f9 = f8;
                        float f10 = f7;
                        drawNetFlagsForPinList(canvas, scene, cardNode7, cardNode7.topPins, gridSize, f10, f9, 0, this.viewportWorld, false);
                        drawNetFlagsForPinList(canvas, scene, cardNode7, cardNode7.bottomPins, gridSize, f10, f9, 0, this.viewportWorld, false);
                        drawNetFlagsForPinList(canvas, scene, cardNode7, cardNode7.leftPins, gridSize, f10, f9, 0, this.viewportWorld, false);
                        drawNetFlagsForPinList(canvas, scene, cardNode7, cardNode7.rightPins, gridSize, f10, f9, 0, this.viewportWorld, false);
                    }
                }
                i44++;
                canvas2 = canvas;
                f2 = f2;
                size3 = size3;
                str = str11;
                r16 = r16;
            }
            f = f2;
            this.dynamicRenderList.clear();
        }
        if (this.perfConfig.hideEdges || this.staticEdgeExcludedIds.isEmpty()) {
            camera2D = camera;
        } else {
            long jNanoTime4 = System.nanoTime();
            camera2D = camera;
            drawEdgesForCardSet(canvas, scene, camera2D.scale, gridSize, this.staticEdgeExcludedIds);
            this.frameStats.edgesNs += System.nanoTime() - jNanoTime4;
        }
        if (gesture != null && (gesture.getState() == BlueprintGestureMachine.State.DRAG_PIN || gesture.getState() == BlueprintGestureMachine.State.DRAG_LINK)) {
            drawActiveDragPreview(canvas, scene, gesture, camera2D.scale, gridSize);
        }
        if (scene.activeNetName.length() > 0) {
            drawActiveNetFlagsOverlay(canvas, scene, f);
            drawActiveNetRatsnest(canvas, scene, camera2D.scale, gridSize, this.draggingCardIds, dragOffsetX, dragOffsetY);
        }
        if (gesture != null && gesture.getState() == BlueprintGestureMachine.State.MARQUEE_SELECT) {
            drawDashedWorldRect(canvas, gesture.marqueeWorldRect, gridSize, this.palette.colorPrimaryVariant, camera2D.scale);
            return;
        }
        if (scene.selectedIds.isEmpty() || !scene.computeSelectedCardsBounds(this.selectedBoundsWorld)) {
            return;
        }
        this.selectedBoundsWorld.offset(dragOffsetX, dragOffsetY);
        float f11 = -f;
        this.selectedBoundsWorld.inset(f11, f11);
        drawDashedWorldRect(canvas, this.selectedBoundsWorld, gridSize, this.palette.colorPrimaryVariant, camera2D.scale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int drawTileModeWorld$lambda$6(CardNode cardNode, CardNode cardNode2) {
        return Intrinsics.compare(cardNode.zOrder, cardNode2.zOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int drawTileModeWorld$lambda$7(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawTileModeWorld$lambda$8(BlueprintRenderer blueprintRenderer, float f, Canvas localCanvas, CardNode c) {
        Intrinsics.checkNotNullParameter(localCanvas, "localCanvas");
        Intrinsics.checkNotNullParameter(c, "c");
        blueprintRenderer.drawRegularCardLod0Local(localCanvas, c, f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawTileModeWorld$lambda$9(BlueprintRenderer blueprintRenderer, float f, Canvas localCanvas, CardNode c) {
        Intrinsics.checkNotNullParameter(localCanvas, "localCanvas");
        Intrinsics.checkNotNullParameter(c, "c");
        blueprintRenderer.drawRegularCardLod0Local(localCanvas, c, f);
        return Unit.INSTANCE;
    }

    final void appendReadyTile(int tx, int ty, Bitmap bmp) {
        int size = this.readyTileBitmaps.size() * 2;
        int i = size + 1;
        int[] iArr = this.readyTileCoords;
        if (i >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.readyTileCoords = iArrCopyOf;
        }
        int[] iArr2 = this.readyTileCoords;
        iArr2[size] = tx;
        iArr2[i] = ty;
        this.readyTileBitmaps.add(bmp);
    }

    final boolean fillRegularContentBounds(BlueprintScene scene, float gridSize, BoxF out) {
        if (!scene.computeAllCardsBounds(out)) {
            return false;
        }
        float f = -(gridSize * (!scene.netFlagPins.isEmpty() ? 14.0f : 2.0f));
        out.inset(f, f);
        return !out.isEmpty();
    }

    final boolean canStayInTileModeWhileScaling(BlueprintScene scene, float gridSize) {
        int i;
        int i2;
        if (scene.regularNodes.isEmpty() || !fillRegularContentBounds(scene, gridSize, this.tileContentBounds)) {
            return true;
        }
        BlueprintTilePolicy.INSTANCE.computeClippedTileRange(this.viewportWorld, this.tileContentBounds, this.activeTileBucket, this.visibleTileRange);
        if (this.visibleTileRange.isEmpty()) {
            return true;
        }
        int i3 = this.visibleTileRange.minTy;
        int i4 = this.visibleTileRange.maxTy;
        int i5 = 0;
        if (i3 <= i4) {
            int i6 = 0;
            while (true) {
                int i7 = this.visibleTileRange.minTx;
                int i8 = this.visibleTileRange.maxTx;
                if (i7 <= i8) {
                    while (true) {
                        if (this.tileCache.getFreshTile(this.activeTileBucket, i7, i3) != null || this.tileCache.isKnownEmpty(this.activeTileBucket, i7, i3) || this.tileCache.getStaleTile(this.activeTileBucket, i7, i3) != null) {
                            i5++;
                        } else if (isTileRegionEmptyOfRegularCards(this.activeTileBucket, i7, i3, scene, gridSize)) {
                            this.tileCache.markEmpty(this.activeTileBucket, i7, i3);
                            i5++;
                        } else {
                            i6++;
                        }
                        if (i7 == i8) {
                            break;
                        }
                        i7++;
                    }
                }
                if (i3 == i4) {
                    break;
                }
                i3++;
            }
            i = i5;
            i2 = i6;
        } else {
            i = 0;
            i2 = 0;
        }
        return BlueprintTilePolicy.shouldStayInTileModeWhileScaling$default(BlueprintTilePolicy.INSTANCE, i, i2, 0, 4, null);
    }

    final boolean isTileRegionEmptyOfRegularCards(int bucket, int tx, int ty, BlueprintScene scene, float gridSize) {
        boolean z;
        BlueprintTilePolicy.INSTANCE.fillTileWorldRect(bucket, tx, ty, this.tileBakeWorld);
        this.tileBakeQueryWorld.set(this.tileBakeWorld);
        float f = -(2.0f * gridSize);
        this.tileBakeQueryWorld.inset(f, f);
        scene.getSpatialGrid().queryRect(this.tileBakeQueryWorld, this.tileBakeCards);
        int size = this.tileBakeCards.size();
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            }
            CardNode cardNode = this.tileBakeCards.get(i);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            if (!cardNode2.isMemo && this.tileBakeQueryWorld.intersects(cardNode2.worldRect)) {
                z = false;
                break;
            }
            i++;
        }
        // 只有查询确实返回了候选卡片、且都不相交时才允许标记空瓦片；
        // 空间索引偶发滞后返回空列表时宁可多烘焙一次，也不能把有卡片的瓦片标成空
        if (size == 0) {
            this.tileBakeCards.clear();
            return false;
        }
        this.tileBakeCards.clear();
        if (!z) {
            return false;
        }
        if (scene.netFlagPins.isEmpty()) {
            return z;
        }
        this.tileBakeNetWorld.set(this.tileBakeQueryWorld);
        float f2 = -(gridSize * 14.0f);
        this.tileBakeNetWorld.inset(f2, f2);
        scene.getSpatialGrid().queryRect(this.tileBakeNetWorld, this.tileBakeNetCards);
        int size2 = this.tileBakeNetCards.size();
        for (int i2 = 0; i2 < size2; i2++) {
            CardNode cardNode3 = this.tileBakeNetCards.get(i2);
            Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
            CardNode cardNode4 = cardNode3;
            if (cardNode4.hasVisibleNetFlags && !cardNode4.isMemo && hasAnyNetFlagIntersecting(cardNode4, this.tileBakeQueryWorld)) {
                this.tileBakeNetCards.clear();
                return z2;
            }
        }
        z2 = z;
        this.tileBakeNetCards.clear();
        return z2;
    }

    final Bitmap bakeTileAt(int bucket, int tx, int ty, BlueprintScene scene, float gridSize) {
        boolean z;
        Bitmap bitmapPatchTile;
        if (this.tileCache.hasPartialDirtyPatch(bucket, tx, ty, this.patchDirtyWorldTmp) && (bitmapPatchTile = this.tileCache.patchTile(bucket, tx, ty, this.patchDirtyWorldTmp, new BlueprintRenderer$$ExternalSyntheticLambda0(this, gridSize, scene))) != null) {
            return bitmapPatchTile;
        }
        BlueprintTilePolicy.INSTANCE.fillTileWorldRect(bucket, tx, ty, this.tileBakeWorld);
        this.tileBakeQueryWorld.set(this.tileBakeWorld);
        float f = -(2.0f * gridSize);
        this.tileBakeQueryWorld.inset(f, f);
        scene.getSpatialGrid().queryRect(this.tileBakeQueryWorld, this.tileBakeCards);
        int size = this.tileBakeCards.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            CardNode cardNode = this.tileBakeCards.get(i);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            if (!cardNode2.isMemo && !this.dynamicRegularIds.contains(cardNode2.actionId) && this.tileBakeQueryWorld.intersects(cardNode2.worldRect)) {
                z = true;
                break;
            }
            i++;
        }
        this.tileBakeNetCards.clear();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (!scene.netFlagPins.isEmpty()) {
            this.tileBakeNetWorld.set(this.tileBakeQueryWorld);
            float f2 = -(14.0f * gridSize);
            this.tileBakeNetWorld.inset(f2, f2);
            scene.getSpatialGrid().queryRect(this.tileBakeNetWorld, this.tileBakeNetCards);
            int size2 = this.tileBakeNetCards.size();
            for (int i2 = 0; i2 < size2; i2++) {
                CardNode cardNode3 = this.tileBakeNetCards.get(i2);
                Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
                CardNode cardNode4 = cardNode3;
                if (cardNode4.hasVisibleNetFlags && !cardNode4.isMemo && !this.dynamicRegularIds.contains(cardNode4.actionId) && hasAnyNetFlagIntersecting(cardNode4, this.tileBakeQueryWorld)) {
                    booleanRef.element = true;
                    break;
                }
            }
        }
        if (!z && !booleanRef.element) {
            this.tileBakeCards.clear();
            this.tileBakeNetCards.clear();
            return this.tileCache.bakeTile(bucket, tx, ty, true, new BlueprintRenderer$$ExternalSyntheticLambda11());
        }
        if (z && this.tileBakeCards.size() > 1) {
            CollectionsKt.sortWith(this.tileBakeCards, new BlueprintRenderer$$ExternalSyntheticLambda18(new BlueprintRenderer$$ExternalSyntheticLambda17()));
        }
        Bitmap bitmapBakeTile = this.tileCache.bakeTile(bucket, tx, ty, false, new BlueprintRenderer$$ExternalSyntheticLambda19(BlueprintTilePolicy.INSTANCE.bucketScale(bucket), this, scene, gridSize, booleanRef));
        this.tileBakeCards.clear();
        this.tileBakeNetCards.clear();
        return bitmapBakeTile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bakeTileAt$lambda$12(BlueprintRenderer blueprintRenderer, float f, BlueprintScene blueprintScene, Canvas patchCanvas, BoxF patchClipWorld) {
        boolean z;
        Intrinsics.checkNotNullParameter(patchCanvas, "patchCanvas");
        Intrinsics.checkNotNullParameter(patchClipWorld, "patchClipWorld");
        blueprintRenderer.tileBakeQueryWorld.set(patchClipWorld);
        float f2 = -(2.0f * f);
        blueprintRenderer.tileBakeQueryWorld.inset(f2, f2);
        blueprintScene.getSpatialGrid().queryRect(blueprintRenderer.tileBakeQueryWorld, blueprintRenderer.tileBakeCards);
        int size = blueprintRenderer.tileBakeCards.size();
        for (int i = 0; i < size; i++) {
            CardNode cardNode = blueprintRenderer.tileBakeCards.get(i);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            if (!cardNode2.isMemo && !blueprintRenderer.dynamicRegularIds.contains(cardNode2.actionId) && blueprintRenderer.tileBakeQueryWorld.intersects(cardNode2.worldRect)) {
                if (blueprintRenderer.tileBakeCards.size() <= 1) {
                    break;
                }
                CollectionsKt.sortWith(blueprintRenderer.tileBakeCards, new BlueprintRenderer$$ExternalSyntheticLambda21(new BlueprintRenderer$$ExternalSyntheticLambda20()));
                break;
            }
        }
        blueprintRenderer.tileBakeNetCards.clear();
        if (blueprintScene.netFlagPins.isEmpty()) {
            z = false;
        } else {
            blueprintRenderer.tileBakeNetWorld.set(blueprintRenderer.tileBakeQueryWorld);
            float f3 = -(14.0f * f);
            blueprintRenderer.tileBakeNetWorld.inset(f3, f3);
            blueprintScene.getSpatialGrid().queryRect(blueprintRenderer.tileBakeNetWorld, blueprintRenderer.tileBakeNetCards);
            int size2 = blueprintRenderer.tileBakeNetCards.size();
            for (int i2 = 0; i2 < size2; i2++) {
                CardNode cardNode3 = blueprintRenderer.tileBakeNetCards.get(i2);
                Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
                CardNode cardNode4 = cardNode3;
                if (cardNode4.hasVisibleNetFlags && !cardNode4.isMemo && !blueprintRenderer.dynamicRegularIds.contains(cardNode4.actionId) && blueprintRenderer.hasAnyNetFlagIntersecting(cardNode4, blueprintRenderer.tileBakeQueryWorld)) {
                    z = true;
                }
            }
            z = false;
        }
        blueprintRenderer.drawStaticRegularCardsAndFlags(patchCanvas, blueprintRenderer.tileBakeQueryWorld, blueprintScene, f, blueprintRenderer.tileBakeCards, blueprintRenderer.tileBakeNetCards, z, false, false);
        blueprintRenderer.tileBakeCards.clear();
        blueprintRenderer.tileBakeNetCards.clear();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int bakeTileAt$lambda$12$lambda$10(CardNode cardNode, CardNode cardNode2) {
        return Intrinsics.compare(cardNode.zOrder, cardNode2.zOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int bakeTileAt$lambda$12$lambda$11(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bakeTileAt$lambda$13(Canvas it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int bakeTileAt$lambda$14(CardNode cardNode, CardNode cardNode2) {
        return Intrinsics.compare(cardNode.zOrder, cardNode2.zOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int bakeTileAt$lambda$15(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bakeTileAt$lambda$16(float f, BlueprintRenderer blueprintRenderer, BlueprintScene blueprintScene, float f2, Ref.BooleanRef booleanRef, Canvas tileCanvas) {
        Intrinsics.checkNotNullParameter(tileCanvas, "tileCanvas");
        tileCanvas.save();
        tileCanvas.scale(f, f);
        tileCanvas.translate(-blueprintRenderer.tileBakeWorld.left, -blueprintRenderer.tileBakeWorld.top);
        blueprintRenderer.drawStaticRegularCardsAndFlags(tileCanvas, blueprintRenderer.tileBakeQueryWorld, blueprintScene, f2, blueprintRenderer.tileBakeCards, blueprintRenderer.tileBakeNetCards, booleanRef.element, false, false);
        tileCanvas.restore();
        return Unit.INSTANCE;
    }

    /** 跨桶复用：当前桶瓦片未就绪时，用另一桶的 fresh 瓦片缩放贴图覆盖该瓦片区域，成功返回 true */
    private boolean tryDrawCrossBucketTile(Canvas canvas, int bucket, int tx, int ty) {
        if (bucket == 0) {
            // 用 bucket1 瓦片的对应四分之一覆盖 bucket0 瓦片（内容放大略糊，但细节完整且最新）
            Bitmap t = this.tileCache.getFreshTile(1, tx >> 1, ty >> 1);
            if (t == null || t.isRecycled()) {
                return false;
            }
            BlueprintTilePolicy.INSTANCE.fillTileWorldRect(0, tx, ty, this.tileBakeWorld);
            int sx = (tx & 1) * 256;
            int sy = (ty & 1) * 256;
            this.crossSrcRect.set(sx, sy, sx + 256, sy + 256);
            this.tileDstRectF.set(this.tileBakeWorld.left, this.tileBakeWorld.top, this.tileBakeWorld.right, this.tileBakeWorld.bottom);
            canvas.drawBitmap(t, this.crossSrcRect, this.tileDstRectF, this.palette.tileBitmapPaint);
            return true;
        }
        // bucket1 瓦片区域由 4 张 bucket0 瓦片组成，需全部 fresh 才覆盖
        for (int j = 0; j < 2; j++) {
            for (int k = 0; k < 2; k++) {
                Bitmap t = this.tileCache.getFreshTile(0, tx * 2 + k, ty * 2 + j);
                if (t == null || t.isRecycled()) {
                    return false;
                }
            }
        }
        BlueprintTilePolicy.INSTANCE.fillTileWorldRect(1, tx, ty, this.tileBakeWorld);
        float halfW = (this.tileBakeWorld.right - this.tileBakeWorld.left) / 2f;
        float halfH = (this.tileBakeWorld.bottom - this.tileBakeWorld.top) / 2f;
        for (int j = 0; j < 2; j++) {
            for (int k = 0; k < 2; k++) {
                Bitmap t = this.tileCache.getFreshTile(0, tx * 2 + k, ty * 2 + j);
                this.tileDstRectF.set(
                        this.tileBakeWorld.left + k * halfW,
                        this.tileBakeWorld.top + j * halfH,
                        this.tileBakeWorld.left + (k + 1) * halfW,
                        this.tileBakeWorld.top + (j + 1) * halfH);
                canvas.drawBitmap(t, this.tileCache.tileSrcRect, this.tileDstRectF, this.palette.tileBitmapPaint);
            }
        }
        return true;
    }

    final void drawSingleColdTileClipRect(Canvas canvas, int bucket, int tx, int ty, BlueprintScene scene, float gridSize) {
        BlueprintTilePolicy.INSTANCE.fillTileWorldRect(bucket, tx, ty, this.tileBakeWorld);
        this.tileDstRectF.set(this.tileBakeWorld.left, this.tileBakeWorld.top, this.tileBakeWorld.right, this.tileBakeWorld.bottom);
        this.tileBakeQueryWorld.set(this.tileBakeWorld);
        float f = -(2.0f * gridSize);
        this.tileBakeQueryWorld.inset(f, f);
        scene.getSpatialGrid().queryRect(this.tileBakeQueryWorld, this.tileBakeCards);
        if (this.tileBakeCards.size() > 1) {
            CollectionsKt.sortWith(this.tileBakeCards, new BlueprintRenderer$$ExternalSyntheticLambda12(new BlueprintRenderer$$ExternalSyntheticLambda10()));
        }
        this.tileBakeNetCards.clear();
        if (!scene.netFlagPins.isEmpty()) {
            this.tileBakeNetWorld.set(this.tileBakeQueryWorld);
            float f2 = -(14.0f * gridSize);
            this.tileBakeNetWorld.inset(f2, f2);
            scene.getSpatialGrid().queryRect(this.tileBakeNetWorld, this.tileBakeNetCards);
        }
        canvas.save();
        canvas.clipRect(this.tileDstRectF);
        BoxF boxF = this.tileBakeQueryWorld;
        ArrayList<CardNode> arrayList = this.tileBakeCards;
        ArrayList<CardNode> arrayList2 = this.tileBakeNetCards;
        drawStaticRegularCardsAndFlags(canvas, boxF, scene, gridSize, arrayList, arrayList2, !arrayList2.isEmpty(), this.renderCache.isSupported(canvas) && !this.perfConfig.disableRenderNode, true);
        canvas.restore();
        this.tileBakeCards.clear();
        this.tileBakeNetCards.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int drawSingleColdTileClipRect$lambda$17(CardNode cardNode, CardNode cardNode2) {
        return Intrinsics.compare(cardNode.zOrder, cardNode2.zOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int drawSingleColdTileClipRect$lambda$18(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    final void drawUnclippedStaticRegularFallback(Canvas canvas, BlueprintScene scene, float gridSize) {
        scene.getSpatialGrid().queryRect(this.viewportWorld, this.tileBakeCards);
        if (this.tileBakeCards.size() > 1) {
            CollectionsKt.sortWith(this.tileBakeCards, new BlueprintRenderer$$ExternalSyntheticLambda3(new BlueprintRenderer$$ExternalSyntheticLambda2()));
        }
        this.tileBakeNetCards.clear();
        if (!scene.netFlagPins.isEmpty()) {
            this.tileBakeNetWorld.set(this.viewportWorld);
            float f = -(14.0f * gridSize);
            this.tileBakeNetWorld.inset(f, f);
            scene.getSpatialGrid().queryRect(this.tileBakeNetWorld, this.tileBakeNetCards);
        }
        BoxF boxF = this.viewportWorld;
        ArrayList<CardNode> arrayList = this.tileBakeCards;
        ArrayList<CardNode> arrayList2 = this.tileBakeNetCards;
        drawStaticRegularCardsAndFlags(canvas, boxF, scene, gridSize, arrayList, arrayList2, !arrayList2.isEmpty(), this.renderCache.isSupported(canvas) && !this.perfConfig.disableRenderNode, true);
        this.tileBakeCards.clear();
        this.tileBakeNetCards.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int drawUnclippedStaticRegularFallback$lambda$19(CardNode cardNode, CardNode cardNode2) {
        return Intrinsics.compare(cardNode.zOrder, cardNode2.zOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int drawUnclippedStaticRegularFallback$lambda$20(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    final void drawStaticRegularCardsAndFlags(Canvas targetCanvas, BoxF queryWorld, BlueprintScene scene, float gridSize, ArrayList<CardNode> cards, ArrayList<CardNode> netCards, boolean hasNetFlags, boolean useRenderCache, boolean skipSettling) {
        BlueprintRenderer blueprintRenderer = this;
        int size = cards.size();
        for (int i = 0; i < size; i++) {
            CardNode cardNode = cards.get(i);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            if (!cardNode2.isMemo && !blueprintRenderer.dynamicRegularIds.contains(cardNode2.actionId) && (!skipSettling || !blueprintRenderer.tileCache.isSettling(cardNode2.actionId))) {
                if (queryWorld.intersects(cardNode2.worldRect)) {
                    if (useRenderCache) {
                        blueprintRenderer.renderCache.drawCard(targetCanvas, cardNode2, blueprintRenderer.palette.themeVersion, new BlueprintRenderer$$ExternalSyntheticLambda22(blueprintRenderer, gridSize));
                    } else {
                        targetCanvas.save();
                        targetCanvas.translate(cardNode2.worldRect.left, cardNode2.worldRect.top);
                        blueprintRenderer.drawRegularCardLod0Local(targetCanvas, cardNode2, gridSize);
                        targetCanvas.restore();
                    }
                }
            }
        }
        if (hasNetFlags) {
            int i2 = 0;
            for (int size2 = netCards.size(); i2 < size2; size2 = size2) {
                CardNode cardNode3 = netCards.get(i2);
                Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
                CardNode cardNode4 = cardNode3;
                if (cardNode4.hasVisibleNetFlags && !cardNode4.isMemo && !blueprintRenderer.dynamicRegularIds.contains(cardNode4.actionId) && (!skipSettling || !blueprintRenderer.tileCache.isSettling(cardNode4.actionId))) {
                    drawNetFlagsForPinList(targetCanvas, scene, cardNode4, cardNode4.topPins, gridSize, 0.0f, 0.0f, 0, queryWorld, true);
                    drawNetFlagsForPinList(targetCanvas, scene, cardNode4, cardNode4.bottomPins, gridSize, 0.0f, 0.0f, 0, queryWorld, true);
                    drawNetFlagsForPinList(targetCanvas, scene, cardNode4, cardNode4.leftPins, gridSize, 0.0f, 0.0f, 0, queryWorld, true);
                    drawNetFlagsForPinList(targetCanvas, scene, cardNode4, cardNode4.rightPins, gridSize, 0.0f, 0.0f, 0, queryWorld, true);
                }
                i2++;
                blueprintRenderer = this;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawStaticRegularCardsAndFlags$lambda$21(BlueprintRenderer blueprintRenderer, float f, Canvas localCanvas, CardNode c) {
        Intrinsics.checkNotNullParameter(localCanvas, "localCanvas");
        Intrinsics.checkNotNullParameter(c, "c");
        blueprintRenderer.drawRegularCardLod0Local(localCanvas, c, f);
        return Unit.INSTANCE;
    }

    final boolean hasAnyNetFlagIntersecting(CardNode card, BoxF rect) {
        return hasAnyNetFlagInList(card.topPins, rect) || hasAnyNetFlagInList(card.bottomPins, rect) || hasAnyNetFlagInList(card.leftPins, rect) || hasAnyNetFlagInList(card.rightPins, rect);
    }

    final boolean hasAnyNetFlagInList(ArrayList<PinNode> pins, BoxF rect) {
        int size = pins.size();
        for (int i = 0; i < size; i++) {
            PinNode pinNode = pins.get(i);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            if (pinNode2.netName.length() > 0 && !pinNode2.netFlagWorldRect.isEmpty() && rect.intersects(pinNode2.netFlagWorldRect)) {
                return true;
            }
        }
        return false;
    }

    final void drawActiveNetFlagsOverlay(Canvas canvas, BlueprintScene scene, float gridSize) {
        String str = scene.activeNetName;
        if (str.length() == 0 || scene.netFlagPins.isEmpty()) {
            return;
        }
        int size = scene.netFlagPins.size();
        for (int i = 0; i < size; i++) {
            PinNode pinNode = scene.netFlagPins.get(i);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            if (Intrinsics.areEqual(pinNode2.netName, str)) {
                CardNode cardNode = scene.netFlagCards.get(i);
                Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
                CardNode cardNode2 = cardNode;
                if (!this.dynamicCardIds.contains(cardNode2.actionId) && !this.tileCache.isSettling(cardNode2.actionId)) {
                    drawSingleNetFlag(canvas, scene, cardNode2, pinNode2, gridSize, 0.0f, 0.0f, 0, this.viewportWorld, false);
                }
            }
        }
    }

    final void ensureEffects(float gridSize) {
        float f = 2 * gridSize * 0.5f;
        if (this.cornerPathEffect == null || Math.abs(f - this.cachedCornerRadius) > 0.01f) {
            this.cachedCornerRadius = f;
            CornerPathEffect cornerPathEffect = new CornerPathEffect(f);
            this.cornerPathEffect = cornerPathEffect;
            this.dashPathEffect = new ComposePathEffect(cornerPathEffect, new DashPathEffect(new float[]{gridSize, gridSize}, 0.0f));
            this.ratsnestDashEffect = new DashPathEffect(new float[]{0.65f * gridSize, 0.45f * gridSize}, 0.0f);
            this.orphanFlagDashEffect = new DashPathEffect(new float[]{0.4f * gridSize, gridSize * 0.3f}, 0.0f);
        }
        if (this.selectedColorFilter != null && this.cachedFilterMul == this.palette.selectedPinMul && this.cachedFilterAdd == this.palette.selectedPinAdd) {
            return;
        }
        this.cachedFilterMul = this.palette.selectedPinMul;
        this.cachedFilterAdd = this.palette.selectedPinAdd;
        this.selectedColorFilter = new LightingColorFilter(this.palette.selectedPinMul, this.palette.selectedPinAdd);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:61:0x016a  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    final void drawDynamicGrid(Canvas canvas, float viewW, float viewH, Camera2D camera, float baseGridSize) {
        float cell = camera.scale * baseGridSize;
        if (cell <= 0.1f) {
            return;
        }
        // 格子太小就按 10 / 50 格合并，避免一屏画几千条线
        int step = cell >= 16.0f ? 1 : (cell >= 4.5f ? 10 : 50);
        float minorStep = cell * step;

        int minorCount = 0;
        int majorCount = 0;

        int firstCol = (int) Math.floor((-camera.tx) / minorStep);
        int lastCol = (int) Math.ceil((viewW - camera.tx) / minorStep);
        for (int j = firstCol; j <= lastCol; j++) {
            if (j == 0) continue; // 原点单独画坐标轴
            float x = camera.tx + (j * minorStep);
            boolean major = step > 1 || (j % 10 == 0);
            if (major) {
                majorCount = appendLine(majorCount, x, 0.0f, x, viewH, true);
            } else {
                minorCount = appendLine(minorCount, x, 0.0f, x, viewH, false);
            }
        }

        int firstRow = (int) Math.floor((-camera.ty) / minorStep);
        int lastRow = (int) Math.ceil((viewH - camera.ty) / minorStep);
        for (int j = firstRow; j <= lastRow; j++) {
            if (j == 0) continue;
            float y = camera.ty + (j * minorStep);
            boolean major = step > 1 || (j % 10 == 0);
            if (major) {
                majorCount = appendLine(majorCount, 0.0f, y, viewW, y, true);
            } else {
                minorCount = appendLine(minorCount, 0.0f, y, viewW, y, false);
            }
        }

        Paint paint = this.palette.gridPaint;
        paint.setColor(this.palette.colorPrimaryVariant);
        if (minorCount > 0) {
            paint.setAlpha(40);
            paint.setStrokeWidth(0.75f);
            canvas.drawLines(this.minorLineBuf, 0, minorCount, paint);
        }
        if (majorCount > 0) {
            paint.setAlpha(70);
            paint.setStrokeWidth(1.6f);
            canvas.drawLines(this.majorLineBuf, 0, majorCount, paint);
        }

        // 坐标轴（世界原点），窗口内才画
        int axisCount = 0;
        if (camera.tx >= -4.0f && camera.tx <= viewW + 4.0f) {
            this.axisLineBuf[0] = camera.tx;
            this.axisLineBuf[1] = 0.0f;
            this.axisLineBuf[2] = camera.tx;
            this.axisLineBuf[3] = viewH;
            axisCount = 4;
        }
        if (camera.ty >= -4.0f && camera.ty <= viewH + 4.0f) {
            this.axisLineBuf[axisCount] = 0.0f;
            this.axisLineBuf[axisCount + 1] = camera.ty;
            this.axisLineBuf[axisCount + 2] = viewW;
            this.axisLineBuf[axisCount + 3] = camera.ty;
            axisCount += 4;
        }
        if (axisCount > 0) {
            paint.setAlpha(110);
            paint.setStrokeWidth(4.0f);
            canvas.drawLines(this.axisLineBuf, 0, axisCount, paint);
        }
    }

    final int appendLine(int idx, float x1, float y1, float x2, float y2, boolean major) {
        float[] fArrCopyOf = major ? this.majorLineBuf : this.minorLineBuf;
        int i = idx + 4;
        if (i > fArrCopyOf.length) {
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, fArrCopyOf.length * 2);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            if (major) {
                this.majorLineBuf = fArrCopyOf;
            } else {
                this.minorLineBuf = fArrCopyOf;
            }
        }
        fArrCopyOf[idx] = x1;
        fArrCopyOf[idx + 1] = y1;
        fArrCopyOf[idx + 2] = x2;
        fArrCopyOf[idx + 3] = y2;
        return i;
    }

    final void drawEdgesForCardSet(Canvas canvas, BlueprintScene scene, float scale, float gridSize, Set<String> cardIds) {
        if (scene.getEdgeCache().edges.isEmpty() || cardIds.isEmpty()) {
            return;
        }
        scene.getEdgeCache().collectEdgesForCards(cardIds, this.selectedEdges);
        if (this.selectedEdges.isEmpty()) {
            return;
        }
        Paint paint = this.palette.linkPaint;
        paint.setStrokeWidth(Math.max(gridSize * 0.5f, 1.5f / scale));
        paint.setPathEffect(null);
        paint.setColorFilter(this.selectedColorFilter);
        float f = scale < 0.16f ? 0.0f : this.cachedCornerRadius;
        int size = this.selectedEdges.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            EdgeRecord edgeRecord = this.selectedEdges.get(i2);
            Intrinsics.checkNotNullExpressionValue(edgeRecord, "get(...)");
            EdgeRecord edgeRecord2 = edgeRecord;
            if (edgeRecord2.pointCount >= 2 && this.viewportWorld.intersects(edgeRecord2.worldBounds)) {
                EdgeRenderHolder edgeRenderHolderObtainEdgeHolder = obtainEdgeHolder(edgeRecord2, f);
                if (edgeRecord2.sameClass) {
                    paint.setShader(null);
                    paint.setColor(this.palette.resolveKeyColor(edgeRecord2.endColorKey));
                } else {
                    paint.setColor(-1);
                    paint.setShader(obtainEdgeShader(edgeRenderHolderObtainEdgeHolder, edgeRecord2));
                }
                canvas.drawPath(edgeRenderHolderObtainEdgeHolder.getPath(), paint);
                i++;
            }
        }
        this.frameStats.visibleEdges += i;
        paint.setShader(null);
        paint.setColorFilter(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void drawEdges$default(BlueprintRenderer blueprintRenderer, Canvas canvas, BlueprintScene blueprintScene, float f, float f2, boolean z, Set set, int i, Object obj) {
        if ((i & 32) != 0) {
            set = blueprintScene.selectedIds;
        }
        blueprintRenderer.drawEdges(canvas, blueprintScene, f, f2, z, set);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    final void drawEdges(Canvas canvas, BlueprintScene scene, float scale, float gridSize, boolean selectedOnly, Set<String> excludedCardIds) {
        ArrayList<EdgeRecord> arrayList;
        EdgeRenderHolder edgeRenderHolderObtainEdgeHolder;
        if (scene.getEdgeCache().edges.isEmpty()) {
            return;
        }
        if (selectedOnly) {
            scene.getEdgeCache().collectEdgesForCards(scene.selectedIds, this.selectedEdges);
            arrayList = this.selectedEdges;
        } else {
            scene.getEdgeCache().queryVisibleEdges(this.viewportWorld, this.visibleEdges);
            arrayList = this.visibleEdges;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Paint paint = this.palette.linkPaint;
        paint.setStrokeWidth(Math.max(gridSize * (selectedOnly ? 0.5f : 0.25f), 1.5f / scale));
        paint.setPathEffect(null);
        paint.setColorFilter(selectedOnly ? this.selectedColorFilter : null);
        float f = scale < 0.16f ? 0.0f : this.cachedCornerRadius;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            EdgeRecord edgeRecord = arrayList.get(i2);
            Intrinsics.checkNotNullExpressionValue(edgeRecord, "get(...)");
            EdgeRecord edgeRecord2 = edgeRecord;
            if (!selectedOnly) {
                if (!excludedCardIds.contains(edgeRecord2.fromActionId) && !excludedCardIds.contains(edgeRecord2.toActionId)) {
                    edgeRenderHolderObtainEdgeHolder = obtainEdgeHolder(edgeRecord2, f);
                    if (edgeRecord2.sameClass) {
                        paint.setShader(null);
                        paint.setColor(this.palette.resolveKeyColor(edgeRecord2.endColorKey));
                    } else {
                        paint.setColor(-1);
                        paint.setShader(obtainEdgeShader(edgeRenderHolderObtainEdgeHolder, edgeRecord2));
                    }
                    canvas.drawPath(edgeRenderHolderObtainEdgeHolder.getPath(), paint);
                    i++;
                }
            } else if (edgeRecord2.pointCount >= 2 && this.viewportWorld.intersects(edgeRecord2.worldBounds)) {
                edgeRenderHolderObtainEdgeHolder = obtainEdgeHolder(edgeRecord2, f);
                if (edgeRecord2.sameClass) {
                    paint.setShader(null);
                    paint.setColor(this.palette.resolveKeyColor(edgeRecord2.endColorKey));
                } else {
                    paint.setColor(-1);
                    paint.setShader(obtainEdgeShader(edgeRenderHolderObtainEdgeHolder, edgeRecord2));
                }
                canvas.drawPath(edgeRenderHolderObtainEdgeHolder.getPath(), paint);
                i++;
            }
        }
        this.frameStats.visibleEdges += i;
        paint.setShader(null);
        paint.setColorFilter(null);
    }

    final EdgeRenderHolder obtainEdgeHolder(EdgeRecord edge, float cornerR) {
        Object obj = edge.renderCacheTag;
        EdgeRenderHolder edgeRenderHolder = obj instanceof EdgeRenderHolder ? (EdgeRenderHolder) obj : null;
        if (edgeRenderHolder == null) {
            edgeRenderHolder = new EdgeRenderHolder();
            edge.renderCacheTag = edgeRenderHolder;
        }
        if (edgeRenderHolder.getBuiltVersion() != edge.geomVersion || Math.abs(edgeRenderHolder.getBuiltCornerR() - cornerR) > 0.05f) {
            Path path = edgeRenderHolder.getPath();
            path.rewind();
            int i = edge.pointCount;
            float[] fArr = edge.coords;
            int i2 = 2;
            int i3 = 1;
            if (i == 2) {
                path.moveTo(fArr[0], fArr[1]);
                path.lineTo(fArr[2], fArr[3]);
            } else if (i >= 3) {
                path.moveTo(fArr[0], fArr[1]);
                if (cornerR <= 0.5f) {
                    for (int i4 = 1; i4 < i; i4++) {
                        int i5 = i4 * 2;
                        path.lineTo(fArr[i5], fArr[i5 + 1]);
                    }
                } else {
                    int i6 = i - 1;
                    int i7 = 1;
                    while (i7 < i6) {
                        int i8 = i7 * 2;
                        float f = fArr[i8];
                        float f2 = fArr[i8 + i3];
                        int i9 = (i7 - 1) * i2;
                        float f3 = fArr[i9];
                        float f4 = fArr[i9 + i3];
                        int i10 = i7 + 1;
                        int i11 = i10 * 2;
                        float f5 = fArr[i11];
                        float f6 = fArr[i11 + i3];
                        float f7 = f - f3;
                        float f8 = f2 - f4;
                        float fHypot = (float) Math.hypot(f7, f8);
                        float f9 = f5 - f;
                        float f10 = f6 - f2;
                        int i12 = i6;
                        float[] fArr2 = fArr;
                        float fHypot2 = (float) Math.hypot(f9, f10);
                        if (fHypot > 0.5f && fHypot2 > 0.5f) {
                            float fMin = Math.min(cornerR, Math.min(fHypot, fHypot2) * 0.45f);
                            path.lineTo(f - ((f7 / fHypot) * fMin), f2 - ((f8 / fHypot) * fMin));
                            path.quadTo(f, f2, ((f9 / fHypot2) * fMin) + f, ((f10 / fHypot2) * fMin) + f2);
                        } else {
                            path.lineTo(f, f2);
                        }
                        fArr = fArr2;
                        i7 = i10;
                        i6 = i12;
                        i2 = 2;
                        i3 = 1;
                    }
                    float[] fArr3 = fArr;
                    int i13 = i6 * 2;
                    path.lineTo(fArr3[i13], fArr3[i13 + 1]);
                }
            }
            edgeRenderHolder.setBuiltVersion(edge.geomVersion);
            edgeRenderHolder.setBuiltCornerR(cornerR);
        }
        return edgeRenderHolder;
    }

    final LinearGradient obtainEdgeShader(EdgeRenderHolder holder, EdgeRecord edge) {
        int iResolveKeyColor = this.palette.resolveKeyColor(edge.startColorKey);
        int iResolveKeyColor2 = this.palette.resolveKeyColor(edge.endColorKey);
        if (holder.getShader() == null || holder.getSx() != edge.startWorldX || holder.getSy() != edge.startWorldY || holder.getEx() != edge.endWorldX || holder.getEy() != edge.endWorldY || holder.getC1() != iResolveKeyColor || holder.getC2() != iResolveKeyColor2) {
            holder.setSx(edge.startWorldX);
            holder.setSy(edge.startWorldY);
            holder.setEx(edge.endWorldX);
            holder.setEy(edge.endWorldY);
            holder.setC1(iResolveKeyColor);
            holder.setC2(iResolveKeyColor2);
            holder.setShader(new LinearGradient(edge.startWorldX, edge.startWorldY, edge.endWorldX, edge.endWorldY, iResolveKeyColor, iResolveKeyColor2, Shader.TileMode.CLAMP));
        }
        LinearGradient shader = holder.getShader();
        Intrinsics.checkNotNull(shader);
        return shader;
    }

    final void drawActiveDragPreview(Canvas canvas, BlueprintScene scene, BlueprintGestureMachine gesture, float scale, float gridSize) {
        PinNode pinNode;
        int iRoute;
        CardNode cardNode;
        CardNode cardNode2;
        CardNode cardNode3;
        int iRoute2;
        CardNode cardNode4;
        CardNode cardNode5;
        Paint paint = this.palette.linkPaint;
        paint.setStrokeWidth(Math.max(0.25f * gridSize, 1.5f / scale));
        paint.setPathEffect(this.cornerPathEffect);
        paint.setColorFilter(null);
        PinNode pinNode2 = gesture.hoverTargetPin;
        PinNode pinNode3 = gesture.activeDragPin;
        if (pinNode3 == null) {
            return;
        }
        if (gesture.getState() == BlueprintGestureMachine.State.DRAG_PIN) {
            CardNode cardNode6 = scene.nodeMap.get(pinNode3.pin.getOwnerId());
            if (cardNode6 == null) {
                return;
            }
            float f = pinNode3.slotLocalX + cardNode6.worldRect.left;
            float f2 = cardNode6.worldRect.top + pinNode3.slotLocalY;
            float currentWorldX = (pinNode2 == null || (cardNode5 = scene.nodeMap.get(pinNode2.pin.getOwnerId())) == null) ? gesture.getCurrentWorldX() : cardNode5.worldRect.left + pinNode2.slotLocalX;
            float f3 = currentWorldX;
            float currentWorldY = (pinNode2 == null || (cardNode4 = scene.nodeMap.get(pinNode2.pin.getOwnerId())) == null) ? gesture.getCurrentWorldY() : cardNode4.worldRect.top + pinNode2.slotLocalY;
            float f4 = currentWorldY;
            if (pinNode2 != null) {
                int iResolvePinLineColor = this.palette.resolvePinLineColor(pinNode3);
                int iResolvePinLineColor2 = this.palette.resolvePinLineColor(pinNode2);
                if (pinNode3.pin.isSameClass(pinNode2.pin)) {
                    paint.setShader(null);
                    paint.setColor(iResolvePinLineColor);
                } else {
                    paint.setColor(-1);
                    paint.setShader(new LinearGradient(f, f2, f3, f4, iResolvePinLineColor, iResolvePinLineColor2, Shader.TileMode.CLAMP));
                }
            } else {
                paint.setShader(null);
                paint.setColor(this.palette.colorPrimaryInverse);
            }
            if (pinNode3.pin.isOut()) {
                iRoute2 = this.previewRouter.route(gridSize, f, f2, f3, f4, pinNode3.pin.isVertical(), this.previewCoords);
            } else {
                iRoute2 = this.previewRouter.route(gridSize, f3, f4, f, f2, pinNode3.pin.isVertical(), this.previewCoords);
            }
            drawPreviewCoords(canvas, iRoute2, paint);
        } else if (gesture.getState() == BlueprintGestureMachine.State.DRAG_LINK) {
            paint.setShader(null);
            BlueprintThemePalette blueprintThemePalette = this.palette;
            paint.setColor(pinNode2 != null ? blueprintThemePalette.resolvePinLineColor(pinNode2) : blueprintThemePalette.colorPrimaryInverse);
            float currentWorldX2 = (pinNode2 == null || (cardNode2 = scene.nodeMap.get(pinNode2.pin.getOwnerId())) == null) ? gesture.getCurrentWorldX() : cardNode2.worldRect.left + pinNode2.slotLocalX;
            float f5 = currentWorldX2;
            float currentWorldY2 = (pinNode2 == null || (cardNode = scene.nodeMap.get(pinNode2.pin.getOwnerId())) == null) ? gesture.getCurrentWorldY() : cardNode.worldRect.top + pinNode2.slotLocalY;
            float f6 = currentWorldY2;
            for (Map.Entry<String, String> entry : gesture.detachedLinks.entrySet()) {
                String key = entry.getKey();
                CardNode cardNode7 = scene.nodeMap.get(entry.getValue());
                if (cardNode7 != null && (pinNode = cardNode7.pinNodeMap.get(key)) != null) {
                    float f7 = cardNode7.worldRect.left + pinNode.slotLocalX;
                    float f8 = cardNode7.worldRect.top + pinNode.slotLocalY;
                    if (pinNode.pin.isOut()) {
                        iRoute = this.previewRouter.route(gridSize, f7, f8, f5, f6, pinNode.pin.isVertical(), this.previewCoords);
                    } else {
                        iRoute = this.previewRouter.route(gridSize, f5, f6, f7, f8, pinNode.pin.isVertical(), this.previewCoords);
                    }
                    drawPreviewCoords(canvas, iRoute, paint);
                }
            }
        }
        if (pinNode2 != null && (cardNode3 = scene.nodeMap.get(pinNode2.pin.getOwnerId())) != null) {
            float f9 = cardNode3.worldRect.left + pinNode2.slotLocalX;
            float f10 = cardNode3.worldRect.top + pinNode2.slotLocalY;
            Paint paint2 = this.palette.strokePaint;
            paint2.setColor(this.palette.colorPrimary);
            paint2.setStrokeWidth(0.28f * gridSize);
            canvas.drawCircle(f9, f10, 1.1f * gridSize, paint2);
        }
        paint.setShader(null);
        paint.setPathEffect(null);
    }

    final void drawPreviewCoords(Canvas canvas, int count, Paint paint) {
        if (count < 2) {
            return;
        }
        this.previewPath.rewind();
        Path path = this.previewPath;
        float[] fArr = this.previewCoords;
        path.moveTo(fArr[0], fArr[1]);
        for (int i = 1; i < count; i++) {
            Path path2 = this.previewPath;
            float[] fArr2 = this.previewCoords;
            int i2 = i * 2;
            path2.lineTo(fArr2[i2], fArr2[i2 + 1]);
        }
        canvas.drawPath(this.previewPath, paint);
    }

    final void drawDashedWorldRect(Canvas canvas, BoxF box, float gridSize, int color, float scale) {
        Paint paint = this.palette.linkPaint;
        paint.setShader(null);
        paint.setColorFilter(null);
        paint.setColor(color);
        paint.setStrokeWidth(Math.max(gridSize * 0.35f, 1.5f / scale));
        paint.setPathEffect(this.dashPathEffect);
        this.tempRectF.set(box.left, box.top, box.right, box.bottom);
        canvas.drawRect(this.tempRectF, paint);
        paint.setPathEffect(null);
    }

    /** 运行角标叠加层：直接按世界坐标画在卡片之上，不经过卡片位图缓存。 */
    private void drawRunBadgeOverlay(Canvas canvas, BlueprintScene scene, float gridSize) {
        if (!top.bogey.touch_tool.bean.save.setting.SettingSaver.BLUEPRINT_RUN_BADGE.get()) return;
        for (CardNode card : scene.nodeMap.values()) {
            if (card.isMemo) continue;
            if (!this.viewportWorld.intersects(card.worldRect.left, card.worldRect.top, card.worldRect.right, card.worldRect.bottom)) continue;
            top.bogey.touch_tool.bean.other.run.ActionRunResult result =
                    top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().get(card.actionId);
            if (result == null) continue;
            boolean stale = result.timestamp < top.bogey.touch_tool.bean.other.run.RunResultSaver
                    .getInstance().getRunBeginTime(result.taskId);
            int color;
            String text;
            if (stale) {
                color = 0xFF8C8C88;
                text = "";
            } else if (result.status == top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_RUNNING) {
                // 运行中：蓝色点，实时跟随执行进度
                color = 0xFF1565C0;
                text = "";
            } else if (result.status == top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_SUCCESS) {
                color = 0xFF2E7D32;
                text = top.bogey.touch_tool.bean.other.run.ActionRunResult.formatDuration(result.duration);
            } else if (result.status == top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_UNACHIEVED) {
                // 未达成用红色
                color = 0xFFE24B4A;
                text = "未达成";
            } else {
                // 异常用橙色，和未达成区分开
                color = 0xFFED6C02;
                text = "异常";
            }
            float right = card.worldRect.right;
            float top = card.worldRect.top;
            float radius = 0.42f * gridSize;
            // 右上角：状态点贴在卡片右上，耗时文字在点左侧
            float dotX = right - (0.9f * gridSize);
            float dotY = top + (0.9f * gridSize);
            this.palette.fillPaint.setColor(color);
            this.palette.fillPaint.setAlpha(230);
            canvas.drawCircle(dotX, dotY, radius, this.palette.fillPaint);
            this.palette.fillPaint.setAlpha(255);
            if (text.length() == 0) continue;
            this.palette.bodyTextPaint.setColor(0xFF4A4A46);
            this.palette.bodyTextPaint.setTextSize(0.95f * gridSize);
            float baseline = dotY - ((this.palette.bodyTextPaint.ascent() + this.palette.bodyTextPaint.descent()) * 0.5f);
            float textWidth = this.palette.bodyTextPaint.measureText(text);
            canvas.drawText(text, dotX - radius - (0.3f * gridSize) - textWidth, baseline, this.palette.bodyTextPaint);
        }
    }

    /**
     * 运行角标：卡片右下角一个状态点 + 耗时。
     * 绿色=成功、红色=异常/未达成、灰色=上一轮残留（本轮还没执行到）。
     */
    private void drawRunBadge(Canvas canvas, CardNode card, float gridSize, float width, float height) {
        if (!top.bogey.touch_tool.bean.save.setting.SettingSaver.BLUEPRINT_RUN_BADGE.get()) return;
        top.bogey.touch_tool.bean.other.run.ActionRunResult result =
                top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().get(card.actionId);
        if (result == null) return;

        boolean stale = result.timestamp < top.bogey.touch_tool.bean.other.run.RunResultSaver
                .getInstance().getRunBeginTime(result.taskId);
        int color;
        String text;
        if (stale) {
            color = 0xFF8C8C88;
            text = "";
        } else if (result.status == top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_RUNNING) {
            color = 0xFF1565C0;
            text = "";
        } else if (result.status == top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_SUCCESS) {
            color = 0xFF2E7D32;
            text = top.bogey.touch_tool.bean.other.run.ActionRunResult.formatDuration(result.duration);
        } else if (result.status == top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_UNACHIEVED) {
            color = 0xFFE24B4A;
            text = "未达成";
        } else {
            color = 0xFFE24B4A;
            text = "异常";
        }

        float radius = 0.42f * gridSize;
        float dotX = width - (1.0f * gridSize);
        float dotY = height - (1.0f * gridSize);
        this.palette.fillPaint.setColor(color);
        this.palette.fillPaint.setAlpha(230);
        canvas.drawCircle(dotX, dotY, radius, this.palette.fillPaint);
        this.palette.fillPaint.setAlpha(255);

        if (text.length() == 0) return;
        this.palette.bodyTextPaint.setColor(0xFF75756F);
        this.palette.bodyTextPaint.setTextSize(0.95f * gridSize);
        float textWidth = this.palette.bodyTextPaint.measureText(text);
        float baseline = dotY - ((this.palette.bodyTextPaint.ascent() + this.palette.bodyTextPaint.descent()) * 0.5f);
        canvas.drawText(text, dotX - radius - (0.3f * gridSize) - textWidth, baseline, this.palette.bodyTextPaint);
    }

    final void drawMemoCard(Canvas canvas, CardNode card, float gridSize, float dx, float dy, int lod) {
        int i;
        float f;
        float f2;
        float f3;
        float f4 = card.worldRect.left + dx;
        float f5 = card.worldRect.top + dy;
        float width = card.worldRect.getWidth();
        float height = card.worldRect.getHeight();
        float f6 = gridSize * 1.0f;
        float f7 = f4 + width;
        float f8 = f5 + height;
        this.tempRectF.set(f4, f5, f7, f8);
        this.palette.fillPaint.setColor(card.selected ? this.palette.colorSecondaryContainer : this.palette.colorSurfaceVariant);
        this.palette.fillPaint.setAlpha(card.selected ? 210 : 175);
        canvas.drawRoundRect(this.tempRectF, f6, f6, this.palette.fillPaint);
        this.palette.fillPaint.setAlpha(255);
        if (lod == 0) {
            canvas.save();
            canvas.translate(f4, f5);
            this.cardClipPath.rewind();
            this.tempRectF3.set(0.0f, 0.0f, width, height);
            this.cardClipPath.addRoundRect(this.tempRectF3, f6, f6, Path.Direction.CW);
            canvas.clipPath(this.cardClipPath);
            float f9 = 4.0f * gridSize;
            this.tempRectF2.set((width - f9) * 0.5f, 0.0f, (width + f9) * 0.5f, f9);
            drawIconInRectF(canvas, R.drawable.icon_edit, this.tempRectF2, this.palette.colorSecondary, 20);
            int i2 = 0;
            for (int size = card.buttons.size(); i2 < size; size = size) {
                CardButtonHit cardButtonHit = card.buttons.get(i2);
                Intrinsics.checkNotNullExpressionValue(cardButtonHit, "get(...)");
                CardButtonHit cardButtonHit2 = cardButtonHit;
                if (cardButtonHit2.kind == CardButtonKind.RESIZE_MEMO) {
                    drawIconInBox(canvas, R.drawable.icon_line_curve, cardButtonHit2.localRect, this.palette.colorOutlineVariant, gridSize * 0.35f);
                } else {
                    drawToolbarButton(canvas, cardButtonHit2, gridSize, card.expandType);
                }
                i2++;
            }
            float f10 = card.descTop;
            float fMax = Math.max(2.5f * gridSize, card.descHeight);
            float f11 = f10 + fMax;
            if (f11 <= height) {
                this.tempRectF2.set(0.0f, f10, width, f11);
                this.palette.fillPaint.setColor(this.palette.colorPrimary);
                canvas.drawRect(this.tempRectF2, this.palette.fillPaint);
                this.palette.bodyTextPaint.setColor(this.palette.colorOnPrimary);
                this.palette.bodyTextPaint.setTextSize(1.33f * gridSize);
                float f12 = 1.75f * gridSize;
                float f13 = 0.67f * gridSize;
                if (card.memoLines.isEmpty()) {
                    String string = this.context.getString(R.string.blueprint_memo_placeholder);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    canvas.drawText(string, f13, (f10 + (fMax * 0.5f)) - ((this.palette.bodyTextPaint.ascent() + this.palette.bodyTextPaint.descent()) * 0.5f), this.palette.bodyTextPaint);
                    f = f8;
                } else {
                    f = f8;
                    float fMax2 = (f10 + Math.max(f13 * 0.6f, (fMax - (card.memoLines.size() * f12)) * 0.5f)) - this.palette.bodyTextPaint.ascent();
                    int i3 = 0;
                    for (int size2 = card.memoLines.size(); i3 < size2 && fMax2 <= f11 - (0.25f * gridSize); size2 = size2) {
                        canvas.drawText(card.memoLines.get(i3), f13, fMax2, this.palette.bodyTextPaint);
                        fMax2 += f12;
                        i3++;
                    }
                }
                float f14 = f11 + f13;
                float f15 = height - f13;
                if (f15 - f14 > 1.5f * gridSize) {
                    this.tempRectF2.set(f13, f14, width - f13, f15);
                    this.palette.fillPaint.setColor(this.palette.colorSurface);
                    this.palette.fillPaint.setAlpha(115);
                    float f16 = 0.8f * gridSize;
                    canvas.drawRoundRect(this.tempRectF2, f16, f16, this.palette.fillPaint);
                    i = 255;
                    this.palette.fillPaint.setAlpha(255);
                }
            } else {
                f = f8;
            }
            i = 255;
            canvas.restore();
        } else {
            i = 255;
            f = f8;
        }
        if (card.selected) {
            f2 = 0.11f * gridSize;
            f3 = 2.0f;
        } else {
            f2 = 0.05f * gridSize;
            f3 = 1.0f;
        }
        float fMax3 = Math.max(f3, f2);
        float f17 = 0.5f * fMax3;
        float fMax4 = Math.max(0.0f, f6 - f17);
        this.tempRectF.set(f4 + f17, f5 + f17, f7 - f17, f - f17);
        this.palette.strokePaint.setColor(card.selected ? this.palette.colorPrimary : this.palette.colorPrimaryVariant);
        this.palette.strokePaint.setAlpha(card.selected ? 235 : 150);
        this.palette.strokePaint.setStrokeWidth(fMax3);
        canvas.drawRoundRect(this.tempRectF, fMax4, fMax4, this.palette.strokePaint);
        this.palette.strokePaint.setAlpha(i);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0104  */
    /* JADX WARN: Code duplicated, block: B:24:0x01b9 A[LOOP:0: B:22:0x01b5->B:24:0x01b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x01e8 A[LOOP:1: B:26:0x01e6->B:27:0x01e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0207  */
    /* JADX WARN: Code duplicated, block: B:36:0x0279  */
    /* JADX WARN: Code duplicated, block: B:40:0x028e A[LOOP:3: B:39:0x028c->B:40:0x028e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:48:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:54:0x0321  */
    /* JADX WARN: Code duplicated, block: B:57:0x0332  */
    /* JADX WARN: Code duplicated, block: B:58:0x0337  */
    /* JADX WARN: Code duplicated, block: B:62:0x0379 A[LOOP:4: B:61:0x0377->B:62:0x0379, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:73:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01de A[EDGE_INSN: B:79:0x01de->B:25:0x01de BREAK  A[LOOP:0: B:22:0x01b5->B:24:0x01b9], SYNTHETIC] */
    final void drawRegularCardLod0Local(Canvas canvas, CardNode card, float gridSize) {
        float f;
        float f2;
        int size;
        int i;
        String str;
        int size2;
        int i2 = 0;
        int size3;
        int i3;
        String str2;
        int size4;
        int i4 = 0;
        int size5;
        int i5;
        float fMax;
        int i6;
        int i7;
        int i8;
        PinNode pinNode;
        char c;
        this.activeBitmapRequestCardId = card.actionId;
        float width = card.worldRect.getWidth();
        float height = card.worldRect.getHeight();
        float f3 = gridSize * 1.0f;
        int i9 = card.selected ? this.palette.colorSecondaryContainer : this.palette.colorSurfaceVariant;
        this.tempRectF.set(0.0f, 0.0f, width, height);
        this.palette.fillPaint.setColor(i9);
        canvas.drawRoundRect(this.tempRectF, f3, f3, this.palette.fillPaint);
        if (card.watermarkText.length() > 0) {
            this.palette.centerTextPaint.setColor(this.palette.colorSecondary);
            this.palette.centerTextPaint.setAlpha(20);
            this.palette.centerTextPaint.setTextSize(2.8f * gridSize);
            canvas.drawText(StringsKt.take(card.watermarkText, 2), width * 0.5f, 3.6f * gridSize, this.palette.centerTextPaint);
            this.palette.centerTextPaint.setAlpha(255);
        } else {
            if (card.iconResId != 0) {
                float f4 = 4.0f * gridSize;
                this.tempRectF2.set((width - f4) * 0.5f, 0.0f, (width + f4) * 0.5f, f4);
                drawIconInRectF(canvas, card.iconResId, this.tempRectF2, this.palette.colorSecondary, 20);
            }
            this.palette.rightTextPaint.setColor(this.palette.colorSecondary);
            this.palette.rightTextPaint.setAlpha(28);
            f = 1.33f * gridSize;
            this.palette.rightTextPaint.setTextSize(f);
            f2 = 0.67f * gridSize;
            canvas.drawText(card.posText, width - f2, height - (0.55f * gridSize), this.palette.rightTextPaint);
            this.palette.rightTextPaint.setAlpha(255);
            if (card.ellipsizedTitle.length() > 0) {
                this.palette.titleTextPaint.setColor(this.palette.colorOnSurface);
                this.palette.titleTextPaint.setTextSize(f);
                canvas.drawText(card.ellipsizedTitle, f2, (card.headerTop + (card.headerHeight * 0.5f)) - ((this.palette.titleTextPaint.ascent() + this.palette.titleTextPaint.descent()) * 0.5f), this.palette.titleTextPaint);
            }
            if (card.descHeight > 0.0f && card.ellipsizedDescription.length() > 0) {
                this.tempRectF2.set(0.0f, card.descTop, width, card.descTop + card.descHeight);
                this.palette.fillPaint.setColor(this.palette.colorPrimary);
                canvas.drawRect(this.tempRectF2, this.palette.fillPaint);
                this.palette.centerTextPaint.setColor(this.palette.colorOnPrimary);
                this.palette.centerTextPaint.setTextSize(gridSize * 1.15f);
                canvas.drawText(card.ellipsizedDescription, width * 0.5f, (card.descTop + (card.descHeight * 0.5f)) - ((this.palette.centerTextPaint.ascent() + this.palette.centerTextPaint.descent()) * 0.5f), this.palette.centerTextPaint);
            }
            size = card.topPins.size();
            str = "get(...)";
            for (i = 0; i < size; i++) {
                PinNode pinNode2 = card.topPins.get(i);
                Intrinsics.checkNotNullExpressionValue(pinNode2, "get(...)");
                drawVerticalPin(canvas, pinNode2, gridSize, card.expandType, i9);
            }
            size2 = card.buttons.size();
            for (i2 = 0; i2 < size2; i2++) {
                CardButtonHit cardButtonHit = card.buttons.get(i2);
                Intrinsics.checkNotNullExpressionValue(cardButtonHit, "get(...)");
                drawToolbarButton(canvas, cardButtonHit, gridSize, card.expandType);
            }
            size3 = card.leftPins.size();
            i3 = 0;
            while (i3 < size3) {
                PinNode pinNode3 = card.leftPins.get(i3);
                Intrinsics.checkNotNullExpressionValue(pinNode3, str);
                pinNode = pinNode3;
                String str3 = str;
                int i10 = i3;
                int i11 = size3;
                drawHorizontalPin(canvas, pinNode, false, gridSize, i9);
                if (pinNode.groupBreakAfter || i10 >= card.leftPins.size() - 1) {
                    c = 255;
                } else {
                    float f5 = pinNode.localRowRect.bottom + (0.16f * gridSize);
                    this.palette.strokePaint.setColor(this.palette.colorOutlineVariant);
                    this.palette.strokePaint.setAlpha(110);
                    this.palette.strokePaint.setStrokeWidth(1.5f);
                    float f6 = gridSize * 0.8f;
                    canvas.drawLine(f6, f5, width - f6, f5, this.palette.strokePaint);
                    c = 255;
                    this.palette.strokePaint.setAlpha(255);
                }
                i3 = i10 + 1;
                str = str3;
                size3 = i11;
            }
            str2 = str;
            size4 = card.rightPins.size();
            for (i4 = 0; i4 < size4; i4++) {
                PinNode pinNode4 = card.rightPins.get(i4);
                Intrinsics.checkNotNullExpressionValue(pinNode4, str2);
                drawHorizontalPin(canvas, pinNode4, true, gridSize, i9);
            }
            if (card.errorHeight > 0.0f && card.ellipsizedError.length() > 0) {
                this.tempRectF2.set(0.0f, card.errorTop, width, card.errorTop + card.errorHeight);
                Paint paint = this.palette.fillPaint;
                if (card.errorSeverity >= 3) {
                    i7 = this.palette.colorError;
                } else {
                    i7 = this.palette.colorTertiary;
                }
                paint.setColor(i7);
                if (!card.bottomPins.isEmpty() && card.errorTop + card.errorHeight >= height - f3) {
                    float[] fArr = this.bottomOnlyRadii;
                    fArr[0] = 0.0f;
                    fArr[1] = 0.0f;
                    fArr[2] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[4] = f3;
                    fArr[5] = f3;
                    fArr[6] = f3;
                    fArr[7] = f3;
                    this.cardClipPath.rewind();
                    this.cardClipPath.addRoundRect(this.tempRectF2, this.bottomOnlyRadii, Path.Direction.CW);
                    canvas.drawPath(this.cardClipPath, this.palette.fillPaint);
                } else {
                    canvas.drawRect(this.tempRectF2, this.palette.fillPaint);
                }
                TextPaint textPaint = this.palette.centerTextPaint;
                if (card.errorSeverity >= 3) {
                    i8 = this.palette.colorOnError;
                } else {
                    i8 = this.palette.colorOnTertiary;
                }
                textPaint.setColor(i8);
                this.palette.centerTextPaint.setTextSize(gridSize * 1.15f);
                canvas.drawText(card.ellipsizedError, width * 0.5f, (card.errorTop + (card.errorHeight * 0.5f)) - ((this.palette.centerTextPaint.ascent() + this.palette.centerTextPaint.descent()) * 0.5f), this.palette.centerTextPaint);
            }
            i5 = 0;
            for (size5 = card.bottomPins.size(); i5 < size5; size5 = size5) {
                PinNode pinNode5 = card.bottomPins.get(i5);
                Intrinsics.checkNotNullExpressionValue(pinNode5, str2);
                drawVerticalPin(canvas, pinNode5, gridSize, card.expandType, i9);
                i5++;
            }
            if (card.errorSeverity >= 3) {
                fMax = Math.max(2.5f, 0.14f * gridSize);
            } else if (card.selected) {
                fMax = Math.max(2.0f, 0.11f * gridSize);
            } else {
                fMax = Math.max(1.0f, 0.05f * gridSize);
            }
            float f7 = fMax * 0.5f;
            float fMax2 = Math.max(0.0f, f3 - f7);
            this.tempRectF.set(f7, f7, width - f7, height - f7);
            Paint paint2 = this.palette.strokePaint;
            if (card.errorSeverity >= 3) {
                i6 = this.palette.colorError;
            } else if (card.selected) {
                i6 = this.palette.colorPrimary;
            } else {
                i6 = this.palette.colorPrimaryVariant;
            }
            paint2.setColor(i6);
            this.palette.strokePaint.setStrokeWidth(fMax);
            canvas.drawRoundRect(this.tempRectF, fMax2, fMax2, this.palette.strokePaint);
        }
        this.palette.rightTextPaint.setColor(this.palette.colorSecondary);
        this.palette.rightTextPaint.setAlpha(28);
        f = 1.33f * gridSize;
        this.palette.rightTextPaint.setTextSize(f);
        f2 = 0.67f * gridSize;
        canvas.drawText(card.posText, width - f2, height - (0.55f * gridSize), this.palette.rightTextPaint);
        this.palette.rightTextPaint.setAlpha(255);
        if (card.ellipsizedTitle.length() > 0) {
            this.palette.titleTextPaint.setColor(this.palette.colorOnSurface);
            this.palette.titleTextPaint.setTextSize(f);
            canvas.drawText(card.ellipsizedTitle, f2, (card.headerTop + (card.headerHeight * 0.5f)) - ((this.palette.titleTextPaint.ascent() + this.palette.titleTextPaint.descent()) * 0.5f), this.palette.titleTextPaint);
        }
        if (card.descHeight > 0.0f) {
            this.tempRectF2.set(0.0f, card.descTop, width, card.descTop + card.descHeight);
            this.palette.fillPaint.setColor(this.palette.colorPrimary);
            canvas.drawRect(this.tempRectF2, this.palette.fillPaint);
            this.palette.centerTextPaint.setColor(this.palette.colorOnPrimary);
            this.palette.centerTextPaint.setTextSize(gridSize * 1.15f);
            canvas.drawText(card.ellipsizedDescription, width * 0.5f, (card.descTop + (card.descHeight * 0.5f)) - ((this.palette.centerTextPaint.ascent() + this.palette.centerTextPaint.descent()) * 0.5f), this.palette.centerTextPaint);
        }
        size = card.topPins.size();
        i = 0;
        str = "get(...)";
        while (i < size) {
            PinNode pinNode6 = card.topPins.get(i);
            Intrinsics.checkNotNullExpressionValue(pinNode6, "get(...)");
            drawVerticalPin(canvas, pinNode6, gridSize, card.expandType, i9);
            i++;
        }
        size2 = card.buttons.size();
        while (i2 < size2) {
            CardButtonHit cardButtonHit2 = card.buttons.get(i2);
            Intrinsics.checkNotNullExpressionValue(cardButtonHit2, "get(...)");
            drawToolbarButton(canvas, cardButtonHit2, gridSize, card.expandType);
            i2++;
        }
        size3 = card.leftPins.size();
        i3 = 0;
        while (i3 < size3) {
            PinNode pinNode7 = card.leftPins.get(i3);
            Intrinsics.checkNotNullExpressionValue(pinNode7, str);
            pinNode = pinNode7;
            String str4 = str;
            int i12 = i3;
            int i13 = size3;
            drawHorizontalPin(canvas, pinNode, false, gridSize, i9);
            if (pinNode.groupBreakAfter) {
                c = 255;
            } else {
                c = 255;
            }
            i3 = i12 + 1;
            str = str4;
            size3 = i13;
        }
        str2 = str;
        size4 = card.rightPins.size();
        while (i4 < size4) {
            PinNode pinNode8 = card.rightPins.get(i4);
            Intrinsics.checkNotNullExpressionValue(pinNode8, str2);
            drawHorizontalPin(canvas, pinNode8, true, gridSize, i9);
            i4++;
        }
        if (card.errorHeight > 0.0f) {
            this.tempRectF2.set(0.0f, card.errorTop, width, card.errorTop + card.errorHeight);
            Paint paint3 = this.palette.fillPaint;
            if (card.errorSeverity >= 3) {
                i7 = this.palette.colorError;
            } else {
                i7 = this.palette.colorTertiary;
            }
            paint3.setColor(i7);
            if (!card.bottomPins.isEmpty()) {
                canvas.drawRect(this.tempRectF2, this.palette.fillPaint);
            } else {
                canvas.drawRect(this.tempRectF2, this.palette.fillPaint);
            }
            TextPaint textPaint2 = this.palette.centerTextPaint;
            if (card.errorSeverity >= 3) {
                i8 = this.palette.colorOnError;
            } else {
                i8 = this.palette.colorOnTertiary;
            }
            textPaint2.setColor(i8);
            this.palette.centerTextPaint.setTextSize(gridSize * 1.15f);
            canvas.drawText(card.ellipsizedError, width * 0.5f, (card.errorTop + (card.errorHeight * 0.5f)) - ((this.palette.centerTextPaint.ascent() + this.palette.centerTextPaint.descent()) * 0.5f), this.palette.centerTextPaint);
        }
        i5 = 0;
        size5 = card.bottomPins.size();
        while (i5 < size5) {
            PinNode pinNode9 = card.bottomPins.get(i5);
            Intrinsics.checkNotNullExpressionValue(pinNode9, str2);
            drawVerticalPin(canvas, pinNode9, gridSize, card.expandType, i9);
            i5++;
        }
        if (card.errorSeverity >= 3) {
            fMax = Math.max(2.5f, 0.14f * gridSize);
        } else if (card.selected) {
            fMax = Math.max(2.0f, 0.11f * gridSize);
        } else {
            fMax = Math.max(1.0f, 0.05f * gridSize);
        }
        float f8 = fMax * 0.5f;
        float fMax3 = Math.max(0.0f, f3 - f8);
        this.tempRectF.set(f8, f8, width - f8, height - f8);
        Paint paint4 = this.palette.strokePaint;
        if (card.errorSeverity >= 3) {
            i6 = this.palette.colorError;
        } else if (card.selected) {
            i6 = this.palette.colorPrimary;
        } else {
            i6 = this.palette.colorPrimaryVariant;
        }
        paint4.setColor(i6);
        this.palette.strokePaint.setStrokeWidth(fMax);
        canvas.drawRoundRect(this.tempRectF, fMax3, fMax3, this.palette.strokePaint);
    }

    final void drawToolbarButton(Canvas canvas, CardButtonHit btn, float gridSize, Action.ExpandType expandType) {
        int i;
        int i2;
        BoxF boxF = btn.localRect;
        if (btn.kind == CardButtonKind.KEY_TYPE || btn.kind == CardButtonKind.VALUE_TYPE) {
            float f = 0.25f * gridSize;
            this.tempRectF2.set(boxF.left, boxF.top + f, boxF.right, boxF.bottom - f);
            this.palette.strokePaint.setColor(this.palette.colorOutline);
            this.palette.strokePaint.setStrokeWidth(0.09f * gridSize);
            RectF rectF = this.tempRectF2;
            canvas.drawRoundRect(rectF, rectF.height() * 0.5f, this.tempRectF2.height() * 0.5f, this.palette.strokePaint);
            this.palette.centerTextPaint.setColor(this.palette.colorPrimary);
            this.palette.centerTextPaint.setTextSize(gridSize * 1.0f);
            canvas.drawText(btn.label, this.tempRectF2.centerX(), this.tempRectF2.centerY() - ((this.palette.centerTextPaint.ascent() + this.palette.centerTextPaint.descent()) * 0.5f), this.palette.centerTextPaint);
            return;
        }
        if (btn.confirmDelete || btn.active) {
            float f2 = 0.25f * gridSize;
            this.tempRectF2.set(boxF.left + f2, boxF.top + f2, boxF.right - f2, boxF.bottom - f2);
            this.palette.fillPaint.setColor(btn.confirmDelete ? this.palette.colorError : this.palette.colorPrimary);
            canvas.drawOval(this.tempRectF2, this.palette.fillPaint);
        }
        switch (WhenMappings.$EnumSwitchMapping$1[btn.kind.ordinal()]) {
            case 1:
                i = R.drawable.icon_edit;
                break;
            case 2:
                int i3 = WhenMappings.$EnumSwitchMapping$0[expandType.ordinal()];
                if (i3 == 1) {
                    i = R.drawable.icon_visibility_off;
                } else if (i3 == 2) {
                    i = R.drawable.icon_symptoms;
                } else {
                    if (i3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = R.drawable.icon_visibility;
                }
                break;
            case 3:
                i = R.drawable.icon_my_location;
                break;
            case 4:
                i = R.drawable.icon_play_arrow;
                break;
            case 5:
                i = !btn.active ? R.drawable.icon_lock_open : R.drawable.icon_lock;
                break;
            case 6:
                i = R.drawable.icon_content_copy;
                break;
            case 7:
                i = R.drawable.icon_delete;
                break;
            case 8:
                i = R.drawable.icon_settings;
                break;
            case 9:
                i = R.drawable.icon_add;
                break;
            case 10:
                i = R.drawable.icon_graph_2;
                break;
            case 11:
                i = R.drawable.icon_drag_pan;
                break;
            default:
                i = 0;
                break;
        }
        int i4 = i;
        if (btn.confirmDelete) {
            i2 = this.palette.colorOnError;
        } else {
            i2 = btn.active ? this.palette.colorOnPrimary : this.palette.colorPrimary;
        }
        drawIconInBox(canvas, i4, boxF, i2, gridSize * 0.55f);
    }

    final void drawVerticalPin(Canvas canvas, PinNode pinNode, float gridSize, Action.ExpandType expandType, int cardBgColor) {
        drawSlot(canvas, pinNode, gridSize);
        if (pinNode.ellipsizedTitle.length() > 0) {
            this.palette.centerTextPaint.setColor(this.palette.colorOnSurface);
            this.palette.centerTextPaint.setTextSize(0.92f * gridSize);
            canvas.drawText(pinNode.ellipsizedTitle, pinNode.titleLocalX, pinNode.titleLocalY - ((this.palette.centerTextPaint.ascent() + this.palette.centerTextPaint.descent()) * 0.5f), this.palette.centerTextPaint);
        }
        if (!pinNode.widgetLocalRect.isEmpty() && pinNode.widgetKind != PinWidgetKind.NONE) {
            drawWidgetCapsule(canvas, pinNode, gridSize, cardBgColor, this.activeEditActionId.length() > 0 && Intrinsics.areEqual(this.activeBitmapRequestCardId, this.activeEditActionId) && Intrinsics.areEqual(pinNode.pinId, this.activeEditPinId));
        }
        if (pinNode.removeLocalRect.isEmpty()) {
            return;
        }
        drawOutlinedCircleIconButton(canvas, R.drawable.icon_remove, pinNode.removeLocalRect, this.palette.colorOutline, this.palette.colorOutline, gridSize);
    }

    final void drawHorizontalPin(Canvas canvas, PinNode pinNode, boolean isRight, float gridSize, int cardBgColor) {
        int i;
        drawSlot(canvas, pinNode, gridSize);
        float f = 1.0f * gridSize;
        if (pinNode.ellipsizedTitle.length() > 0) {
            TextPaint textPaint = isRight ? this.palette.rightTextPaint : this.palette.bodyTextPaint;
            textPaint.setColor(this.palette.colorOnSurface);
            textPaint.setTextSize(f);
            canvas.drawText(pinNode.ellipsizedTitle, pinNode.titleLocalX, pinNode.titleLocalY - ((textPaint.ascent() + textPaint.descent()) * 0.5f), textPaint);
        }
        if (!pinNode.widgetLocalRect.isEmpty() && pinNode.widgetKind != PinWidgetKind.NONE) {
            drawWidgetCapsule(canvas, pinNode, gridSize, cardBgColor, this.activeEditActionId.length() > 0 && Intrinsics.areEqual(this.activeBitmapRequestCardId, this.activeEditActionId) && Intrinsics.areEqual(pinNode.pinId, this.activeEditPinId));
        }
        if (!pinNode.pickerLocalRect.isEmpty()) {
            switch (WhenMappings.$EnumSwitchMapping$2[pinNode.widgetKind.ordinal()]) {
                case 1:
                    i = R.drawable.icon_area;
                    break;
                case 2:
                    i = R.drawable.icon_my_location;
                    break;
                case 3:
                    i = R.drawable.icon_palette;
                    break;
                case 4:
                    i = R.drawable.icon_image;
                    break;
                case 5:
                    i = R.drawable.icon_gesture;
                    break;
                case 6:
                case 7:
                    i = R.drawable.icon_apps;
                    break;
                case 8:
                    i = R.drawable.icon_star;
                    break;
                default:
                    i = R.drawable.icon_edit;
                    break;
            }
            drawOutlinedCircleIconButton(canvas, i, pinNode.pickerLocalRect, this.palette.colorPrimary, this.palette.colorOutline, gridSize);
        }
        if (!pinNode.copyLocalRect.isEmpty()) {
            drawIconInBox(canvas, PinClipboard.INSTANCE.canPasteTo(pinNode.pin) ? R.drawable.icon_content_paste : R.drawable.icon_copy, pinNode.copyLocalRect, this.palette.colorPrimary, gridSize * 0.55f);
        }
        if (!pinNode.insertLocalRect.isEmpty()) {
            drawIconInBox(canvas, R.drawable.icon_variables, pinNode.insertLocalRect, this.palette.colorPrimary, gridSize * 0.55f);
        }
        if (pinNode.removeLocalRect.isEmpty()) {
            return;
        }
        drawOutlinedCircleIconButton(canvas, R.drawable.icon_remove, pinNode.removeLocalRect, this.palette.colorPrimary, this.palette.colorOutline, gridSize);
    }

    final void drawOutlinedCircleIconButton(Canvas canvas, int iconRes, BoxF box, int iconTint, int strokeColor, float gridSize) {
        float f = 0.25f * gridSize;
        this.tempRectF2.set(box.left + f, box.top + f, box.right - f, box.bottom - f);
        this.palette.strokePaint.setColor(strokeColor);
        this.palette.strokePaint.setStrokeWidth(0.09f * gridSize);
        canvas.drawOval(this.tempRectF2, this.palette.strokePaint);
        drawIconInBox(canvas, iconRes, box, iconTint, gridSize * 0.55f);
    }

    final void drawSlot(Canvas canvas, PinNode pinNode, float gridSize) {
        float f = pinNode.slotLocalX;
        float f2 = pinNode.slotLocalY;
        float f3 = 0.72f * gridSize;
        int iResolveKeyColor = this.palette.resolveKeyColor(pinNode.pinColorKey);
        float f4 = 0.09f * gridSize;
        int i = WhenMappings.$EnumSwitchMapping$3[pinNode.slotShape.ordinal()];
        if (i == 1) {
            this.tempRectF2.set(f - f3, f2 - f3, f + f3, f2 + f3);
            this.palette.fillPaint.setColor(pinNode.isLinked ? iResolveKeyColor : this.palette.colorSurfaceVariant);
            canvas.drawOval(this.tempRectF2, this.palette.fillPaint);
            this.palette.strokePaint.setColor(iResolveKeyColor);
            this.palette.strokePaint.setStrokeWidth(f4);
            canvas.drawOval(this.tempRectF2, this.palette.strokePaint);
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.tempRectF2.set(f - f3, f2 - f3, f + f3, f2 + f3);
                float f5 = gridSize * 0.34f;
                this.palette.fillPaint.setColor(pinNode.isLinked ? iResolveKeyColor : this.palette.colorSurfaceVariant);
                canvas.drawRoundRect(this.tempRectF2, f5, f5, this.palette.fillPaint);
                this.palette.strokePaint.setColor(iResolveKeyColor);
                this.palette.strokePaint.setStrokeWidth(f4);
                canvas.drawRoundRect(this.tempRectF2, f5, f5, this.palette.strokePaint);
                return;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            int iResolveKeyColor2 = this.palette.resolveKeyColor(pinNode.secondaryColorKey);
            float f6 = gridSize * 0.17f;
            float f7 = f - f3;
            float f8 = (2.0f * f3 * 0.3888889f) + f7;
            float f9 = f2 - f3;
            float f10 = f2 + f3;
            this.tempRectF2.set(f7, f9, f8, f10);
            this.palette.fillPaint.setColor(pinNode.isLinked ? iResolveKeyColor : this.palette.colorSurfaceVariant);
            canvas.drawRoundRect(this.tempRectF2, f6, f6, this.palette.fillPaint);
            this.palette.strokePaint.setColor(iResolveKeyColor);
            this.palette.strokePaint.setStrokeWidth(f4);
            canvas.drawRoundRect(this.tempRectF2, f6, f6, this.palette.strokePaint);
            this.tempRectF2.set(f8, f9, f + f3, f10);
            this.palette.fillPaint.setColor(pinNode.isLinked ? iResolveKeyColor2 : this.palette.colorSurfaceVariant);
            canvas.drawRoundRect(this.tempRectF2, f6, f6, this.palette.fillPaint);
            this.palette.strokePaint.setColor(iResolveKeyColor2);
            canvas.drawRoundRect(this.tempRectF2, f6, f6, this.palette.strokePaint);
            return;
        }
        if (this.perfConfig.hideShield) {
            this.tempRectF2.set(f - f3, f2 - f3, f + f3, f2 + f3);
            this.palette.fillPaint.setColor(pinNode.isLinked ? iResolveKeyColor : this.palette.colorSurfaceVariant);
            canvas.drawOval(this.tempRectF2, this.palette.fillPaint);
            this.palette.strokePaint.setColor(iResolveKeyColor);
            this.palette.strokePaint.setStrokeWidth(f4);
            canvas.drawOval(this.tempRectF2, this.palette.strokePaint);
            return;
        }
        IconSpriteAtlas.SpriteEntry shieldFillSprite = this.palette.getShieldFillSprite();
        IconSpriteAtlas.SpriteEntry shieldStrokeSprite = this.palette.getShieldStrokeSprite();
        if (shieldFillSprite != null && shieldStrokeSprite != null && !shieldFillSprite.getBitmap().isRecycled() && !shieldStrokeSprite.getBitmap().isRecycled()) {
            float f11 = f3 + f4;
            this.tempRectF2.set(f - f11, f2 - f11, f + f11, f2 + f11);
            Paint paint = this.palette.iconBitmapPaint;
            paint.setAlpha(255);
            paint.setColorFilter(this.palette.getIconTintFilter(pinNode.isLinked ? iResolveKeyColor : this.palette.colorSurfaceVariant, 255));
            canvas.drawBitmap(shieldFillSprite.getBitmap(), shieldFillSprite.getSrcRect(), this.tempRectF2, paint);
            paint.setColorFilter(this.palette.getIconTintFilter(iResolveKeyColor, 255));
            canvas.drawBitmap(shieldStrokeSprite.getBitmap(), shieldStrokeSprite.getSrcRect(), this.tempRectF2, paint);
            paint.setColorFilter(null);
            return;
        }
        float f12 = 0.34f * gridSize;
        float f13 = gridSize * 0.68f;
        this.shieldPath.rewind();
        float f14 = f - f3;
        float f15 = f14 + f12;
        float f16 = f2 - f3;
        this.shieldPath.moveTo(f15, f16);
        float f17 = f + f3;
        this.shieldPath.lineTo(f17 - f12, f16);
        float f18 = f12 + f16;
        this.shieldPath.quadTo(f17, f16, f17, f18);
        float f19 = f2 + f3;
        float f20 = f19 - f13;
        this.shieldPath.lineTo(f17, f20);
        this.shieldPath.lineTo(f17 - f13, f19);
        this.shieldPath.lineTo(f13 + f14, f19);
        this.shieldPath.lineTo(f14, f20);
        this.shieldPath.lineTo(f14, f18);
        this.shieldPath.quadTo(f14, f16, f15, f16);
        this.shieldPath.close();
        this.palette.fillPaint.setColor(pinNode.isLinked ? iResolveKeyColor : this.palette.colorSurfaceVariant);
        canvas.drawPath(this.shieldPath, this.palette.fillPaint);
        this.palette.strokePaint.setColor(iResolveKeyColor);
        this.palette.strokePaint.setStrokeWidth(f4);
        canvas.drawPath(this.shieldPath, this.palette.strokePaint);
    }

    final void drawWidgetCapsule(Canvas canvas, PinNode pinNode, float gridSize, int cardBgColor, boolean isEditingPin) {
        Bitmap pinImageBitmap;
        List<PinTouchPath.PathPart> pathParts;
        boolean z;
        BoxF boxF = pinNode.widgetLocalRect;
        if (boxF.isEmpty()) {
        }
        this.tempRectF2.set(boxF.left, boxF.top, boxF.right, boxF.bottom);
        float f = 0.09f * gridSize;
        switch (WhenMappings.$EnumSwitchMapping$2[pinNode.widgetKind.ordinal()]) {
            case 3:
                float fMin = Math.min(this.tempRectF2.height() * 0.5f, gridSize * 0.9f);
                this.palette.strokePaint.setColor(this.palette.colorOutline);
                this.palette.strokePaint.setStrokeWidth(f);
                canvas.drawRoundRect(this.tempRectF2, fMin, fMin, this.palette.strokePaint);
                float fMin2 = Math.min(this.tempRectF2.height() - (gridSize * 0.5f), 1.5f * gridSize);
                float f2 = 0.35f * gridSize;
                float f3 = this.tempRectF2.left + f2;
                float fCenterY = this.tempRectF2.centerY() - (0.5f * fMin2);
                int i = pinNode.colorPreviewInt;
                Paint paint = this.palette.fillPaint;
                if (i == 0) {
                    i = ViewCompat.MEASURED_STATE_MASK;
                }
                paint.setColor(i);
                float f4 = f3 + fMin2;
                float f5 = fMin2 * 0.3f;
                canvas.drawRoundRect(f3, fCenterY, f4, fCenterY + fMin2, f5, f5, this.palette.fillPaint);
                drawTextInBox(canvas, pinNode.ellipsizedSummary, f4 + f2, this.tempRectF2.right - f2, this.tempRectF2.centerY(), gridSize * 0.95f, this.palette.colorOnSurface);
                break;
            case 4:
                float f6 = gridSize * 0.7f;
                this.palette.strokePaint.setColor(this.palette.colorOutline);
                this.palette.strokePaint.setStrokeWidth(f);
                canvas.drawRoundRect(this.tempRectF2, f6, f6, this.palette.strokePaint);
                PinImage pinImage = (PinImage) pinNode.pin.getValue();
                pinImageBitmap = pinImage != null ? this.bitmapCache.getPinImageBitmap(pinNode.pinId + ":" + pinImage.getContentVersion(), pinImage, new BlueprintRenderer$$ExternalSyntheticLambda23(this, this.activeBitmapRequestCardId)) : null;
                if (pinImageBitmap != null && !pinImageBitmap.isRecycled()) {
                    drawBitmapFitInside(canvas, pinImageBitmap, this.tempRectF2, gridSize * 0.25f);
                } else {
                    this.palette.centerTextPaint.setColor(this.palette.colorOnSurfaceVariant);
                    this.palette.centerTextPaint.setTextSize(gridSize * 0.95f);
                    canvas.drawText(pinNode.ellipsizedSummary.length() == 0 ? "..." : pinNode.ellipsizedSummary, this.tempRectF2.centerX(), this.tempRectF2.centerY() - ((this.palette.centerTextPaint.ascent() + this.palette.centerTextPaint.descent()) * 0.5f), this.palette.centerTextPaint);
                }
                break;
            case 5:
                float f7 = gridSize * 0.7f;
                this.palette.strokePaint.setColor(this.palette.colorOutline);
                this.palette.strokePaint.setStrokeWidth(f);
                canvas.drawRoundRect(this.tempRectF2, f7, f7, this.palette.strokePaint);
                PinTouchPath pinTouchPath = (PinTouchPath) pinNode.pin.getValue();
                if (pinTouchPath != null && (pathParts = pinTouchPath.getPathParts()) != null && !pathParts.isEmpty()) {
                    drawTouchMiniPreview(canvas, pinTouchPath, this.tempRectF2, gridSize);
                } else {
                    this.palette.centerTextPaint.setColor(this.palette.colorOnSurfaceVariant);
                    this.palette.centerTextPaint.setTextSize(gridSize * 0.95f);
                    canvas.drawText(pinNode.ellipsizedSummary, this.tempRectF2.centerX(), this.tempRectF2.centerY() - ((this.palette.centerTextPaint.ascent() + this.palette.centerTextPaint.descent()) * 0.5f), this.palette.centerTextPaint);
                }
                break;
            case 6:
            case 7:
                float f8 = gridSize * 0.7f;
                this.palette.strokePaint.setColor(this.palette.colorOutline);
                this.palette.strokePaint.setStrokeWidth(f);
                canvas.drawRoundRect(this.tempRectF2, f8, f8, this.palette.strokePaint);
                drawAppIconsPreview(canvas, pinNode, this.tempRectF2, gridSize);
                break;
            case 8:
                z = isEditingPin && this.activeEditSubField == 0;
                float fMin3 = Math.min(this.tempRectF2.height() * 0.5f, gridSize * 0.9f);
                Paint paint2 = this.palette.strokePaint;
                BlueprintThemePalette blueprintThemePalette = this.palette;
                paint2.setColor(z ? blueprintThemePalette.colorPrimary : blueprintThemePalette.colorOutline);
                Paint paint3 = this.palette.strokePaint;
                if (z) {
                    f = gridSize * 0.14f;
                }
                paint3.setStrokeWidth(f);
                canvas.drawRoundRect(this.tempRectF2, fMin3, fMin3, this.palette.strokePaint);
                PinIconExecute pinIconExecute = (PinIconExecute) pinNode.pin.getValue();
                pinImageBitmap = pinIconExecute != null ? this.bitmapCache.getExecuteIconBitmap(pinIconExecute, new BlueprintRenderer$$ExternalSyntheticLambda24(this, this.activeBitmapRequestCardId)) : null;
                float f9 = gridSize * 0.35f;
                float f10 = this.tempRectF2.left + f9;
                if (pinImageBitmap != null && !pinImageBitmap.isRecycled()) {
                    float fMin4 = Math.min(this.tempRectF2.height() - (gridSize * 0.3f), 1.4f * gridSize);
                    float f11 = 0.5f * fMin4;
                    this.tempRectF3.set(f10, this.tempRectF2.centerY() - f11, f10 + fMin4, this.tempRectF2.centerY() + f11);
                    drawBitmapFitInside(canvas, pinImageBitmap, this.tempRectF3, 0.0f);
                    f10 += fMin4 + (gridSize * 0.25f);
                }
                float f12 = f10;
                if (!z) {
                    drawTextInBox(canvas, pinNode.ellipsizedSummary, f12, this.tempRectF2.right - f9, this.tempRectF2.centerY(), gridSize * 0.95f, this.palette.colorOnSurface);
                }
                break;
            case 9:
                drawOutlinedCircleIconButton(canvas, R.drawable.icon_add, boxF, this.palette.colorPrimary, this.palette.colorOutline, gridSize);
                break;
            case 10:
                float f13 = 1.95f * gridSize;
                float f14 = 3.35f * gridSize;
                float fCenterX = this.tempRectF2.centerX() - (f14 * 0.5f);
                float f15 = f13 * 0.5f;
                float fCenterY2 = this.tempRectF2.centerY() - f15;
                this.tempRectF2.set(fCenterX, fCenterY2, f14 + fCenterX, fCenterY2 + f13);
                if (pinNode.boolValue) {
                    this.palette.fillPaint.setColor(this.palette.colorPrimary);
                    canvas.drawRoundRect(this.tempRectF2, f15, f15, this.palette.fillPaint);
                    this.palette.fillPaint.setColor(this.palette.colorOnPrimary);
                    canvas.drawCircle(this.tempRectF2.right - f15, this.tempRectF2.centerY(), f13 * 0.36f, this.palette.fillPaint);
                } else {
                    this.palette.fillPaint.setColor(this.palette.colorSurfaceContainerHighest);
                    canvas.drawRoundRect(this.tempRectF2, f15, f15, this.palette.fillPaint);
                    this.palette.strokePaint.setColor(this.palette.colorOutline);
                    this.palette.strokePaint.setStrokeWidth(0.13f * gridSize);
                    canvas.drawRoundRect(this.tempRectF2, f15, f15, this.palette.strokePaint);
                    this.palette.fillPaint.setColor(this.palette.colorOutline);
                    canvas.drawCircle(this.tempRectF2.left + f15, this.tempRectF2.centerY(), f13 * 0.25f, this.palette.fillPaint);
                }
                break;
            case 11:
            case 12:
                float fHeight = this.tempRectF2.height() * 0.5f;
                this.palette.strokePaint.setColor(this.palette.colorOutline);
                this.palette.strokePaint.setStrokeWidth(f);
                canvas.drawRoundRect(this.tempRectF2, fHeight, fHeight, this.palette.strokePaint);
                float f16 = gridSize * 1.3f;
                float f17 = (this.tempRectF2.right - f16) - (gridSize * 0.3f);
                drawTextInBox(canvas, pinNode.ellipsizedSummary, this.tempRectF2.left + (0.55f * gridSize), f17, this.tempRectF2.centerY(), gridSize * 1.0f, this.palette.colorPrimary);
                float f18 = 0.5f * f16;
                this.tempRectF3.set(f17, this.tempRectF2.centerY() - f18, f16 + f17, this.tempRectF2.centerY() + f18);
                drawIconInRectF(canvas, R.drawable.icon_keyboard_arrow_down, this.tempRectF3, this.palette.colorPrimary, 255);
                break;
            case 13:
                drawValueAreaWidget(canvas, pinNode, gridSize, boxF, cardBgColor, isEditingPin);
                break;
            default:
                z = isEditingPin && this.activeEditSubField == 0;
                float f19 = gridSize * 1.0f;
                float fMin5 = Math.min(this.tempRectF2.height() * 0.5f, f19);
                if (pinNode.isCustomPin) {
                    this.palette.fillPaint.setColor(this.palette.colorSecondaryContainer);
                    canvas.drawRoundRect(this.tempRectF2, fMin5, fMin5, this.palette.fillPaint);
                }
                Paint paint4 = this.palette.strokePaint;
                BlueprintThemePalette blueprintThemePalette2 = this.palette;
                paint4.setColor(z ? blueprintThemePalette2.colorPrimary : blueprintThemePalette2.colorOutline);
                Paint paint5 = this.palette.strokePaint;
                if (z) {
                    f = gridSize * 0.14f;
                }
                paint5.setStrokeWidth(f);
                canvas.drawRoundRect(this.tempRectF2, fMin5, fMin5, this.palette.strokePaint);
                if (!z) {
                    float f20 = 0.45f * gridSize;
                    drawTextInBox(canvas, pinNode.ellipsizedSummary, this.tempRectF2.left + f20, this.tempRectF2.right - f20, this.tempRectF2.centerY(), f19, this.palette.colorOnSurface);
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawWidgetCapsule$lambda$22(BlueprintRenderer blueprintRenderer, String str) {
        blueprintRenderer.onAsyncAssetReady.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawWidgetCapsule$lambda$23(BlueprintRenderer blueprintRenderer, String str) {
        blueprintRenderer.onAsyncAssetReady.invoke(str);
        return Unit.INSTANCE;
    }

    final void drawValueAreaWidget(Canvas canvas, PinNode pinNode, float gridSize, BoxF box, int cardBgColor, boolean isEditingPin) {
        float f = gridSize * 0.09f;
        float f2 = gridSize * 0.8f;
        float f3 = gridSize * 1.0f;
        float f4 = gridSize * 0.67f;
        float fComputeValueAreaFieldWidth = CardLayoutEngine.INSTANCE.computeValueAreaFieldWidth(box.getWidth(), gridSize);
        float f5 = box.top + (0.48f * gridSize);
        float f6 = box.bottom - (0.14f * gridSize);
        float fMin = Math.min(Math.max(1.5f * gridSize, f6 - f5) * 0.5f, 1.15f * gridSize);
        float f7 = gridSize * 0.85f;
        float f8 = gridSize * 1.25f;
        float fMax = Math.max(1.2f * gridSize, (fComputeValueAreaFieldWidth - f7) - f8);
        boolean z = isEditingPin && this.activeEditSubField == 1;
        boolean z2 = isEditingPin && this.activeEditSubField == 2;
        drawValueAreaField(canvas, box.top, box.left, f5, box.left + fComputeValueAreaFieldWidth, f6, fMin, f, f2, f3, gridSize, box.left + (((fComputeValueAreaFieldWidth + f7) - f8) * 0.5f), fMax, this.palette.valueAreaMinLabel, pinNode.valueAreaMinText, false, z, cardBgColor);
        float f9 = box.left + fComputeValueAreaFieldWidth + f4;
        drawValueAreaField(canvas, box.top, f9, f5, Math.max(f9 + fComputeValueAreaFieldWidth, box.right), f6, fMin, f, f2, f3, gridSize, f9 + (((fComputeValueAreaFieldWidth + f8) - f7) * 0.5f), fMax, this.palette.valueAreaMaxLabel, pinNode.valueAreaMaxText, pinNode.valueAreaLocked, z2, cardBgColor);
        float f10 = 2.2f * gridSize * 0.5f;
        float f11 = box.left + fComputeValueAreaFieldWidth + (f4 * 0.5f);
        float f12 = (f5 + f6) * 0.5f;
        this.tempRectF2.set(f11 - f10, f12 - f10, f11 + f10, f12 + f10);
        float f13 = 0.625f * gridSize;
        this.tempRectF3.set(f11 - f13, f12 - f13, f11 + f13, f12 + f13);
        if (pinNode.valueAreaLocked) {
            this.palette.fillPaint.setColor(this.palette.colorPrimary);
            this.palette.fillPaint.setAlpha(255);
            canvas.drawOval(this.tempRectF2, this.palette.fillPaint);
            drawIconInRectF(canvas, R.drawable.icon_lock, this.tempRectF3, this.palette.colorOnPrimary, 255);
            return;
        }
        this.palette.fillPaint.setColor(cardBgColor);
        this.palette.fillPaint.setAlpha(255);
        canvas.drawOval(this.tempRectF2, this.palette.fillPaint);
        this.palette.strokePaint.setColor(this.palette.colorOutline);
        this.palette.strokePaint.setAlpha(160);
        this.palette.strokePaint.setStrokeWidth(f);
        canvas.drawOval(this.tempRectF2, this.palette.strokePaint);
        this.palette.strokePaint.setAlpha(255);
        drawIconInRectF(canvas, R.drawable.icon_lock_open, this.tempRectF3, this.palette.colorPrimary, 255);
    }

    final void drawValueAreaField(Canvas canvas, float boundsTop, float left, float top2, float right, float bottom, float cr, float strokeW, float hintSize, float valueSize, float gridSize, float cx, float safeMaxW, String hint, String value, boolean disabled, boolean focused, int cardBgColor) {
        int i;
        this.tempRectF2.set(left, top2, right, bottom);
        Paint paint = this.palette.strokePaint;
        if (focused) {
            i = this.palette.colorPrimary;
        } else if (disabled) {
            i = this.palette.colorOutlineVariant;
        } else {
            i = this.palette.colorOutline;
        }
        paint.setColor(i);
        this.palette.strokePaint.setAlpha((focused || !disabled) ? 255 : 165);
        this.palette.strokePaint.setStrokeWidth(focused ? gridSize * 0.14f : strokeW);
        canvas.drawRoundRect(this.tempRectF2, cr, cr, this.palette.strokePaint);
        this.palette.strokePaint.setAlpha(255);
        TextPaint textPaint = this.palette.centerTextPaint;
        BlueprintThemePalette blueprintThemePalette = this.palette;
        textPaint.setColor(focused ? blueprintThemePalette.colorPrimary : blueprintThemePalette.colorOnSurfaceVariant);
        this.palette.centerTextPaint.setAlpha((focused || !disabled) ? 255 : 175);
        this.palette.centerTextPaint.setTextSize(hintSize);
        float fMin = Math.min((right - left) * 0.44f, (this.palette.getValueAreaHintWidth(hint, hintSize) * 0.5f) + (0.14f * gridSize));
        this.tempRectF3.set(cx - fMin, Math.max(boundsTop, top2 - (hintSize * 0.5f)), fMin + cx, (0.45f * hintSize) + top2);
        this.palette.fillPaint.setColor(cardBgColor);
        this.palette.fillPaint.setAlpha(255);
        canvas.drawRect(this.tempRectF3, this.palette.fillPaint);
        canvas.drawText(hint, cx, top2 - ((this.palette.centerTextPaint.ascent() + this.palette.centerTextPaint.descent()) * 0.5f), this.palette.centerTextPaint);
        if (!focused) {
            TextPaint textPaint2 = this.palette.centerTextPaint;
            BlueprintThemePalette blueprintThemePalette2 = this.palette;
            textPaint2.setColor(disabled ? blueprintThemePalette2.colorOnSurfaceVariant : blueprintThemePalette2.colorOnSurface);
            this.palette.centerTextPaint.setAlpha(disabled ? 175 : 255);
            this.palette.centerTextPaint.setTextSize(valueSize);
            float fAscent = ((((0.42f * hintSize) + top2) + bottom) * 0.5f) - ((this.palette.centerTextPaint.ascent() + this.palette.centerTextPaint.descent()) * 0.5f);
            if (this.palette.centerTextPaint.measureText(value) <= safeMaxW) {
                canvas.drawText(value, cx, fAscent, this.palette.centerTextPaint);
            } else {
                canvas.drawText(value, 0, this.palette.centerTextPaint.breakText(value, true, safeMaxW, null), cx, fAscent, (Paint) this.palette.centerTextPaint);
            }
        }
        this.palette.centerTextPaint.setAlpha(255);
    }

    final void drawTextInBox(Canvas canvas, String text, float left, float right, float centerY, float textSize, int color) {
        if (text.length() != 0 && right > left) {
            this.palette.bodyTextPaint.setColor(color);
            this.palette.bodyTextPaint.setTextSize(textSize);
            float fAscent = centerY - ((this.palette.bodyTextPaint.ascent() + this.palette.bodyTextPaint.descent()) * 0.5f);
            float f = right - left;
            if (this.palette.bodyTextPaint.measureText(text) <= f) {
                canvas.drawText(text, left, fAscent, this.palette.bodyTextPaint);
            } else {
                canvas.drawText(text, 0, this.palette.bodyTextPaint.breakText(text, true, f, null), left, fAscent, (Paint) this.palette.bodyTextPaint);
            }
        }
    }

    final void drawBitmapFitInside(Canvas canvas, Bitmap bmp, RectF box, float pad) {
        float width = bmp.getWidth();
        float height = bmp.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = pad * 2.0f;
        float fMin = Math.min(Math.max(1.0f, box.width() - f) / width, Math.max(1.0f, box.height() - f) / height);
        float f2 = width * fMin;
        float f3 = height * fMin;
        float fCenterX = box.centerX() - (f2 * 0.5f);
        float fCenterY = box.centerY() - (0.5f * f3);
        this.tempSrcRect.set(0, 0, bmp.getWidth(), bmp.getHeight());
        this.tempRectF3.set(fCenterX, fCenterY, f2 + fCenterX, f3 + fCenterY);
        canvas.drawBitmap(bmp, this.tempSrcRect, this.tempRectF3, (Paint) null);
    }

    final void drawTouchMiniPreview(Canvas canvas, PinTouchPath touch, RectF box, float gridSize) {
        List<PinTouchPath.PathPart> pathParts = touch.getPathParts();
        if (pathParts == null) {
            return;
        }
        int size = pathParts.size();
        float f = Float.MIN_VALUE;
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        float f4 = Float.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            for (PinTouchPath.PathPoint pathPoint : pathParts.get(i).getPoints()) {
                if (pathPoint.x < f2) {
                    f2 = pathPoint.x;
                }
                if (pathPoint.y < f3) {
                    f3 = pathPoint.y;
                }
                if (pathPoint.x > f) {
                    f = pathPoint.x;
                }
                if (pathPoint.y > f4) {
                    f4 = pathPoint.y;
                }
            }
        }
        if (f2 > f) {
            return;
        }
        float f5 = 0.35f * gridSize * 2.0f;
        float fMax = Math.max(1.0f, box.width() - f5);
        float fMax2 = Math.max(1.0f, box.height() - f5);
        float fMax3 = Math.max(1.0f, f - f2);
        float fMax4 = Math.max(1.0f, f4 - f3);
        float fMin = Math.min(fMax / fMax3, fMax2 / fMax4);
        float fCenterX = box.centerX() - ((fMax3 * fMin) * 0.5f);
        float fCenterY = box.centerY() - ((fMax4 * fMin) * 0.5f);
        this.touchMiniPath.rewind();
        int size2 = pathParts.size();
        boolean z = true;
        for (int i2 = 0; i2 < size2; i2++) {
            for (PinTouchPath.PathPoint pathPoint2 : pathParts.get(i2).getPoints()) {
                float f6 = ((pathPoint2.x - f2) * fMin) + fCenterX;
                float f7 = ((pathPoint2.y - f3) * fMin) + fCenterY;
                if (z) {
                    this.touchMiniPath.moveTo(f6, f7);
                    z = false;
                } else {
                    this.touchMiniPath.lineTo(f6, f7);
                }
            }
        }
        this.palette.strokePaint.setColor(this.palette.colorPrimary);
        this.palette.strokePaint.setStrokeWidth(Math.max(1.5f, 0.14f * gridSize));
        canvas.drawPath(this.touchMiniPath, this.palette.strokePaint);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f8  */
    final void drawAppIconsPreview(Canvas canvas, PinNode pinNode, RectF box, float gridSize) {
        float f;
        int i;
        PinApplications pinApplications;
        Object obj;
        Bitmap appIcon;
        int iMax = Math.max(16, (int) Math.min(box.height() - (0.4f * gridSize), 1.55f * gridSize));
        String str = this.activeBitmapRequestCardId;
        PinBase value = pinNode.pin.getValue();
        float f2 = 0.35f * gridSize;
        float f3 = box.left + f2;
        float fCenterY = box.centerY();
        if (value instanceof PinApplication) {
            String packageName = ((PinApplication) value).getPackageName();
            String str2 = packageName;
            if (str2 == null || str2.length() == 0 || (appIcon = this.bitmapCache.getAppIcon(this.context, packageName, iMax, new BlueprintRenderer$$ExternalSyntheticLambda8(this, str))) == null || appIcon.isRecycled()) {
                f = f3;
                i = 0;
            } else {
                float f4 = iMax;
                float f5 = 0.5f * f4;
                this.tempRectF3.set(f3, fCenterY - f5, f4 + f3, f5 + fCenterY);
                canvas.drawBitmap(appIcon, (Rect) null, this.tempRectF3, (Paint) null);
                i = 1;
                f = f3;
            }
        } else if (value instanceof PinApplications) {
            PinApplications pinApplications2 = (PinApplications) value;
            int iMin = Math.min(3, pinApplications2.size());
            int i2 = 0;
            int i3 = 0;
            while (i2 < iMin) {
                PinObject pinObject = pinApplications2.get(i2);
                PinApplication pinApplication = pinObject instanceof PinApplication ? (PinApplication) pinObject : null;
                if (pinApplication == null) {
                    pinApplications = pinApplications2;
                } else {
                    pinApplications = pinApplications2;
                    Bitmap appIcon2 = this.bitmapCache.getAppIcon(this.context, pinApplication.getPackageName(), iMax, new BlueprintRenderer$$ExternalSyntheticLambda9(this, str));
                    if (appIcon2 != null && !appIcon2.isRecycled()) {
                        float f6 = iMax;
                        float f7 = f6 * 0.5f;
                        iMax = iMax;
                        str = str;
                        this.tempRectF3.set(f3, fCenterY - f7, f3 + f6, fCenterY + f7);
                        obj = null;
                        canvas.drawBitmap(appIcon2, (Rect) null, this.tempRectF3, (Paint) null);
                        f3 += f6 + (gridSize * 0.2f);
                        i3++;
                    }
                    i2++;
                    pinApplications2 = pinApplications;
                    iMax = iMax;
                    str = str;
                }
                obj = null;
                i2++;
                pinApplications2 = pinApplications;
                iMax = iMax;
                str = str;
            }
            f = f3;
            i = i3;
        } else {
            f = f3;
            i = 0;
        }
        if (i == 0) {
            drawTextInBox(canvas, pinNode.ellipsizedSummary, box.left + f2, box.right - f2, fCenterY, gridSize * 0.95f, this.palette.colorOnSurface);
        } else if (value instanceof PinApplications) {
            PinApplications pinApplications3 = (PinApplications) value;
            if (pinApplications3.size() > i) {
                drawTextInBox(canvas, "+" + (pinApplications3.size() - i), f, box.right - (0.2f * gridSize), fCenterY, gridSize * 0.9f, this.palette.colorOnSurface);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawAppIconsPreview$lambda$24(BlueprintRenderer blueprintRenderer, String str) {
        blueprintRenderer.onAsyncAssetReady.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawAppIconsPreview$lambda$25(BlueprintRenderer blueprintRenderer, String str) {
        blueprintRenderer.onAsyncAssetReady.invoke(str);
        return Unit.INSTANCE;
    }

    final void drawRegularCardLod1(Canvas canvas, CardNode card, float gridSize, float dx, float dy) {
        int i;
        float fMax;
        int i2;
        float f = card.worldRect.left + dx;
        float f2 = card.worldRect.top + dy;
        float width = card.worldRect.getWidth();
        float height = card.worldRect.getHeight();
        float f3 = 1.0f * gridSize;
        float f4 = f + width;
        float f5 = f2 + height;
        this.tempRectF.set(f, f2, f4, f5);
        this.palette.fillPaint.setColor(card.selected ? this.palette.colorSecondaryContainer : this.palette.colorSurfaceVariant);
        canvas.drawRoundRect(this.tempRectF, f3, f3, this.palette.fillPaint);
        this.tempRectF2.set(f, f2, f4, Math.min(f5, (0.85f * gridSize) + f2));
        Paint paint = this.palette.fillPaint;
        if (card.errorSeverity >= 3) {
            i = this.palette.colorError;
        } else {
            i = card.selected ? this.palette.colorPrimary : this.palette.colorPrimaryVariant;
        }
        paint.setColor(i);
        float f6 = f3 * 0.5f;
        canvas.drawRoundRect(this.tempRectF2, f6, f6, this.palette.fillPaint);
        if (card.selected || card.errorSeverity >= 3) {
            fMax = Math.max(2.0f, 0.18f * gridSize);
        } else {
            fMax = Math.max(1.2f, 0.1f * gridSize);
        }
        float f7 = fMax * 0.5f;
        float fMax2 = Math.max(0.0f, f3 - f7);
        this.tempRectF.set(f + f7, f2 + f7, f4 - f7, f5 - f7);
        Paint paint2 = this.palette.strokePaint;
        if (card.errorSeverity >= 3) {
            i2 = this.palette.colorError;
        } else {
            i2 = card.selected ? this.palette.colorPrimary : this.palette.colorPrimaryVariant;
        }
        paint2.setColor(i2);
        this.palette.strokePaint.setStrokeWidth(fMax);
        canvas.drawRoundRect(this.tempRectF, fMax2, fMax2, this.palette.strokePaint);
        String str = card.lod1EllipsizedTitle;
        if (str.length() > 0) {
            this.palette.titleTextPaint.setColor(this.palette.colorOnSurface);
            this.palette.titleTextPaint.setTextSize(gridSize * 1.95f);
            canvas.drawText(str, (gridSize * 0.75f) + f, ((height * 0.52f) + f2) - ((this.palette.titleTextPaint.ascent() + this.palette.titleTextPaint.descent()) * 0.5f), this.palette.titleTextPaint);
        } else if (card.title.length() > 0) {
            this.palette.titleTextPaint.setColor(this.palette.colorOnSurface);
            this.palette.titleTextPaint.setTextSize(gridSize * 1.95f);
            canvas.drawText(card.title, 0, this.palette.titleTextPaint.breakText(card.title, true, Math.max(10.0f, width - (1.5f * gridSize)), null), f + (gridSize * 0.75f), ((height * 0.52f) + f2) - ((this.palette.titleTextPaint.ascent() + this.palette.titleTextPaint.descent()) * 0.5f), (Paint) this.palette.titleTextPaint);
        }
        float f8 = gridSize * 0.45f;
        drawPinDots(canvas, card.topPins, f, f2, f8);
        drawPinDots(canvas, card.bottomPins, f, f2, f8);
        drawPinDots(canvas, card.leftPins, f, f2, f8);
        drawPinDots(canvas, card.rightPins, f, f2, f8);
    }

    final void drawPinDots(Canvas canvas, ArrayList<PinNode> pins, float cardLeft, float cardTop, float r) {
        int size = pins.size();
        for (int i = 0; i < size; i++) {
            PinNode pinNode = pins.get(i);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            this.palette.fillPaint.setColor(this.palette.resolveKeyColor(pinNode2.pinColorKey));
            canvas.drawCircle(pinNode2.slotLocalX + cardLeft, pinNode2.slotLocalY + cardTop, r, this.palette.fillPaint);
        }
    }

    final void drawIconInBox(Canvas canvas, int resId, BoxF box, int tint, float inset) {
        this.tempRectF2.set(box.left + inset, box.top + inset, box.right - inset, box.bottom - inset);
        drawIconInRectF(canvas, resId, this.tempRectF2, tint, 255);
    }

    final void drawIconInRectF(Canvas canvas, int resId, RectF rect, int tint, int alpha) {
        if (this.perfConfig.hideIcons || resId == 0 || rect.width() <= 1.0f || rect.height() <= 1.0f) {
            return;
        }
        IconSpriteAtlas.SpriteEntry iconSprite = this.palette.getIconSprite(this.context, resId);
        if (iconSprite != null && !iconSprite.getBitmap().isRecycled()) {
            Paint paint = this.palette.iconBitmapPaint;
            paint.setAlpha(255);
            paint.setColorFilter(this.palette.getIconTintFilter(tint, alpha));
            canvas.drawBitmap(iconSprite.getBitmap(), iconSprite.getSrcRect(), rect, paint);
            paint.setColorFilter(null);
            return;
        }
        Drawable iconDrawable = this.palette.getIconDrawable(this.context, resId);
        if (iconDrawable == null) {
            return;
        }
        iconDrawable.setBounds((int) rect.left, (int) rect.top, (int) rect.right, (int) rect.bottom);
        iconDrawable.setAlpha(255);
        iconDrawable.setColorFilter(this.palette.getIconTintFilter(tint, alpha));
        iconDrawable.draw(canvas);
    }

    final void drawNetLabelFlags(Canvas canvas, BlueprintScene scene, float gridSize, Set<String> draggingIds, float dragOffsetX, float dragOffsetY, int lod) {
        BlueprintRenderer blueprintRenderer = this;
        if (scene.netFlagPins.isEmpty()) {
            return;
        }
        float f = 14.0f * gridSize;
        blueprintRenderer.netFlagViewportWorld.set(blueprintRenderer.viewportWorld.left - f, blueprintRenderer.viewportWorld.top - f, blueprintRenderer.viewportWorld.right + f, blueprintRenderer.viewportWorld.bottom + f);
        scene.getSpatialGrid().queryRect(blueprintRenderer.netFlagViewportWorld, blueprintRenderer.netFlagCandidateCards);
        if (blueprintRenderer.netFlagCandidateCards.isEmpty()) {
            return;
        }
        int size = blueprintRenderer.netFlagCandidateCards.size();
        int i = 0;
        while (i < size) {
            CardNode cardNode = blueprintRenderer.netFlagCandidateCards.get(i);
            Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
            CardNode cardNode2 = cardNode;
            if (cardNode2.hasVisibleNetFlags && !cardNode2.isMemo) {
                boolean zContains = draggingIds.contains(cardNode2.actionId);
                float f2 = zContains ? dragOffsetX : 0.0f;
                float f3 = zContains ? dragOffsetY : 0.0f;
                drawNetFlagsForPinList$default(this, canvas, scene, cardNode2, cardNode2.topPins, gridSize, f2, f3, lod, null, false, ViewUtils.EDGE_TO_EDGE_FLAGS, null);
                drawNetFlagsForPinList$default(this, canvas, scene, cardNode2, cardNode2.bottomPins, gridSize, f2, f3, lod, null, false, ViewUtils.EDGE_TO_EDGE_FLAGS, null);
                drawNetFlagsForPinList$default(this, canvas, scene, cardNode2, cardNode2.leftPins, gridSize, f2, f3, lod, null, false, ViewUtils.EDGE_TO_EDGE_FLAGS, null);
                drawNetFlagsForPinList$default(this, canvas, scene, cardNode2, cardNode2.rightPins, gridSize, f2, f3, lod, null, false, ViewUtils.EDGE_TO_EDGE_FLAGS, null);
            }
            i++;
            blueprintRenderer = this;
        }
    }

    static /* synthetic */ void drawNetFlagsForPinList$default(BlueprintRenderer blueprintRenderer, Canvas canvas, BlueprintScene blueprintScene, CardNode cardNode, ArrayList arrayList, float f, float f2, float f3, int i, BoxF boxF, boolean z, int i2, Object obj) {
        blueprintRenderer.drawNetFlagsForPinList(canvas, blueprintScene, cardNode, arrayList, f, f2, f3, i, (i2 & 256) != 0 ? blueprintRenderer.viewportWorld : boxF, (i2 & 512) != 0 ? false : z);
    }

    final void drawNetFlagsForPinList(Canvas canvas, BlueprintScene scene, CardNode card, ArrayList<PinNode> pins, float gridSize, float dx, float dy, int lod, BoxF clipWorld, boolean suppressActiveHighlight) {
        if (pins.isEmpty()) {
            return;
        }
        int size = pins.size();
        for (int i = 0; i < size; i++) {
            PinNode pinNode = pins.get(i);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            drawSingleNetFlag(canvas, scene, card, pinNode, gridSize, dx, dy, lod, clipWorld, suppressActiveHighlight);
        }
    }

    final void drawSingleNetFlag(Canvas canvas, BlueprintScene scene, CardNode card, PinNode pinNode, float gridSize, float dx, float dy, int lod, BoxF clipWorld, boolean suppressActiveHighlight) {
        float f;
        float f2;
        int i;
        if (pinNode.netName.length() == 0) {
            return;
        }
        BoxF boxF = pinNode.netFlagWorldRect;
        if (boxF.isEmpty()) {
            return;
        }
        float f3 = boxF.left + dx;
        float f4 = boxF.top + dy;
        float f5 = boxF.right + dx;
        float f6 = boxF.bottom + dy;
        if (clipWorld.intersects(f3 - gridSize, f4 - gridSize, f5 + gridSize, f6 + gridSize)) {
            Paint paint = this.palette.strokePaint;
            Paint paint2 = this.palette.fillPaint;
            TextPaint textPaint = this.palette.centerTextPaint;
            float f7 = 0.42f * gridSize;
            float f8 = card.worldRect.left + pinNode.slotLocalX + dx;
            float f9 = card.worldRect.top + pinNode.slotLocalY + dy;
            int iResolvePinLineColor = this.palette.resolvePinLineColor(pinNode);
            boolean z = !suppressActiveHighlight && scene.activeNetName.length() > 0 && Intrinsics.areEqual(scene.activeNetName, pinNode.netName);
            if (pinNode.netHasConflict) {
                iResolvePinLineColor = this.palette.colorError;
            }
            if (lod == 1) {
                paint2.setColor(iResolvePinLineColor);
                paint2.setAlpha(200);
                this.tempRectF2.set(f3, f4, f5, f6);
                float f10 = 0.45f * gridSize;
                canvas.drawRoundRect(this.tempRectF2, f10, f10, paint2);
                paint2.setAlpha(255);
                return;
            }
            this.flagPath.rewind();
            if (!pinNode.isVertical) {
                f = (f4 + f6) * 0.5f;
                if (!pinNode.isOut) {
                    this.flagPath.moveTo(f3, f4);
                    float f11 = f5 - f7;
                    this.flagPath.lineTo(f11, f4);
                    this.flagPath.lineTo(f5, f);
                    this.flagPath.lineTo(f11, f6);
                    this.flagPath.lineTo(f3, f6);
                    this.flagPath.close();
                    f2 = ((f3 + f5) - f7) * 0.5f;
                    f3 = f5;
                } else {
                    this.flagPath.moveTo(f3, f4);
                    float f12 = f5 - f7;
                    this.flagPath.lineTo(f12, f4);
                    this.flagPath.lineTo(f5, f);
                    this.flagPath.lineTo(f12, f6);
                    this.flagPath.lineTo(f3, f6);
                    this.flagPath.close();
                    f2 = ((f5 + f3) - f7) * 0.5f;
                }
                f4 = f;
            } else {
                paint2 = paint2;
                float f13 = (f3 + f5) * 0.5f;
                if (!pinNode.isOut) {
                    this.flagPath.moveTo(f3, f4);
                    this.flagPath.lineTo(f5, f4);
                    float f14 = f6 - f7;
                    this.flagPath.lineTo(f5, f14);
                    this.flagPath.lineTo(f13, f6);
                    this.flagPath.lineTo(f3, f14);
                    this.flagPath.close();
                    f = ((f4 + f6) - f7) * 0.5f;
                    f3 = f13;
                    f2 = f3;
                    f4 = f6;
                } else {
                    this.flagPath.moveTo(f3, f4);
                    this.flagPath.lineTo(f5, f4);
                    float f15 = f6 - f7;
                    this.flagPath.lineTo(f5, f15);
                    this.flagPath.lineTo(f13, f6);
                    this.flagPath.lineTo(f3, f15);
                    this.flagPath.close();
                    f = ((f6 + f4) - f7) * 0.5f;
                    f3 = f13;
                    f2 = f3;
                }
            }
            paint.setColor(iResolvePinLineColor);
            paint.setAlpha(230);
            float f16 = gridSize * 0.14f;
            paint.setStrokeWidth(Math.max(1.5f, f16));
            paint.setPathEffect(null);
            float f17 = f2;
            int i2 = iResolvePinLineColor;
            canvas.drawLine(f8, f9, f3, f4, paint);
            if (z) {
                paint.setColor(i2);
                paint.setAlpha(90);
                paint.setStrokeWidth(0.34f * gridSize);
                canvas.drawPath(this.flagPath, paint);
            }
            Paint paint3 = paint2;
            paint3.setColor(this.palette.colorSurface);
            paint3.setAlpha(242);
            canvas.drawPath(this.flagPath, paint3);
            paint3.setColor(i2);
            if (z) {
                i = 72;
            } else {
                i = pinNode.netHasConflict ? 52 : 36;
            }
            paint3.setAlpha(i);
            canvas.drawPath(this.flagPath, paint3);
            paint3.setAlpha(255);
            paint.setColor(i2);
            paint.setAlpha(240);
            paint.setStrokeWidth(z ? Math.max(2.0f, f16) : Math.max(1.4f, 0.095f * gridSize));
            paint.setPathEffect((!pinNode.netIsOrphan || z) ? null : this.orphanFlagDashEffect);
            canvas.drawPath(this.flagPath, paint);
            paint.setPathEffect(null);
            paint.setAlpha(255);
            if (pinNode.netFlagEllipsized.length() > 0) {
                textPaint.setColor(pinNode.netHasConflict ? this.palette.colorError : this.palette.colorOnSurface);
                textPaint.setTextSize(0.92f * gridSize);
                canvas.drawText(pinNode.netFlagEllipsized, f17, f - ((textPaint.ascent() + textPaint.descent()) * 0.5f), textPaint);
            }
        }
    }

    final void drawActiveNetRatsnest(Canvas canvas, BlueprintScene scene, float scale, float gridSize, Set<String> draggingIds, float dragOffsetX, float dragOffsetY) {
        String str = scene.activeNetName;
        if (str.length() == 0) {
            return;
        }
        int iResolvePinLineColor = this.palette.colorPrimary;
        int size = scene.netFlagPins.size();
        int i = 0;
        int i2 = 0;
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            PinNode pinNode = scene.netFlagPins.get(i3);
            Intrinsics.checkNotNullExpressionValue(pinNode, "get(...)");
            PinNode pinNode2 = pinNode;
            if (Intrinsics.areEqual(pinNode2.netName, str)) {
                CardNode cardNode = scene.netFlagCards.get(i3);
                Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
                CardNode cardNode2 = cardNode;
                boolean zContains = draggingIds.contains(cardNode2.actionId);
                float f = cardNode2.worldRect.left + pinNode2.slotLocalX + (zContains ? dragOffsetX : 0.0f);
                float f2 = cardNode2.worldRect.top + pinNode2.slotLocalY + (zContains ? dragOffsetY : 0.0f);
                if (i == 0 && i2 == 0) {
                    iResolvePinLineColor = pinNode2.netHasConflict ? this.palette.colorError : this.palette.resolvePinLineColor(pinNode2);
                    z = pinNode2.isVertical;
                }
                if (pinNode2.isOut) {
                    int i4 = i * 2;
                    int i5 = i4 + 1;
                    float[] fArr = this.ratsOutCoords;
                    if (i5 < fArr.length) {
                        fArr[i4] = f;
                        fArr[i5] = f2;
                        i++;
                    }
                } else {
                    int i6 = i2 * 2;
                    int i7 = i6 + 1;
                    float[] fArr2 = this.ratsInCoords;
                    if (i7 < fArr2.length) {
                        fArr2[i6] = f;
                        fArr2[i7] = f2;
                        i2++;
                    }
                }
            }
        }
        if (i == 0 || i2 == 0) {
            return;
        }
        Paint paint = this.palette.linkPaint;
        PathEffect pathEffect = null;
        paint.setShader(null);
        paint.setColorFilter(null);
        paint.setColor(iResolvePinLineColor);
        paint.setAlpha(185);
        paint.setStrokeWidth(Math.max(0.24f * gridSize, 1.5f / scale));
        paint.setPathEffect(this.ratsnestDashEffect);
        int i8 = 0;
        while (i8 < i) {
            float[] fArr3 = this.ratsOutCoords;
            int i9 = i8 * 2;
            float f3 = fArr3[i9];
            float f4 = fArr3[i9 + 1];
            int i10 = 0;
            while (i10 < i2) {
                float[] fArr4 = this.ratsInCoords;
                int i11 = i10 * 2;
                float f5 = fArr4[i11];
                float f6 = fArr4[i11 + 1];
                float f7 = (f3 + f5) * 0.5f;
                float f8 = (f4 + f6) * 0.5f;
                int i12 = i8;
                int i13 = i;
                int i14 = i2;
                float fMin = Math.min(6.0f * gridSize, ((float) Math.hypot(f5 - f3, f6 - f4)) * 0.16f);
                if (z) {
                    f7 += fMin;
                }
                if (!z) {
                    f8 -= fMin;
                }
                this.ratsnestPath.rewind();
                this.ratsnestPath.moveTo(f3, f4);
                this.ratsnestPath.quadTo(f7, f8, f5, f6);
                canvas.drawPath(this.ratsnestPath, paint);
                i10++;
                i8 = i12;
                i2 = i14;
                i = i13;
            }
            i8++;
            pathEffect = null;
        }
        paint.setPathEffect(pathEffect);
        paint.setAlpha(255);
    }
}
