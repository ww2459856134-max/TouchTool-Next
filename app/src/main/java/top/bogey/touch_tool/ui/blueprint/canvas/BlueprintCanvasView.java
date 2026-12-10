package top.bogey.touch_tool.ui.blueprint.canvas;

import top.bogey.touch_tool.R;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.action.normal.InputConfigAction;
import top.bogey.touch_tool.bean.action.parent.SyncAction;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.pin.pin_objects.PinBase;
import top.bogey.touch_tool.bean.save.setting.SettingSaver;
import top.bogey.touch_tool.bean.save.task.TaskSaveListener;
import top.bogey.touch_tool.bean.save.task.TaskSaver;
import top.bogey.touch_tool.bean.save.variable.VariableSaveListener;
import top.bogey.touch_tool.bean.save.variable.VariableSaver;
import top.bogey.touch_tool.bean.task.Task;
import top.bogey.touch_tool.bean.task.Variable;
import top.bogey.touch_tool.ui.blueprint.BlueprintView;
import top.bogey.touch_tool.ui.blueprint.CardLayoutHelper;
import top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine;
import top.bogey.touch_tool.ui.blueprint.engine.BlueprintScene;
import top.bogey.touch_tool.ui.blueprint.engine.BoxF;
import top.bogey.touch_tool.ui.blueprint.engine.Camera2D;
import top.bogey.touch_tool.ui.blueprint.engine.CardButtonHit;
import top.bogey.touch_tool.ui.blueprint.engine.CardButtonKind;
import top.bogey.touch_tool.ui.blueprint.engine.CardNode;
import top.bogey.touch_tool.ui.blueprint.engine.PinNode;
import top.bogey.touch_tool.ui.blueprint.pin.PinCachedView;
import top.bogey.touch_tool.ui.blueprint.selecter.select_action.SelectActionByPinDialog;
import top.bogey.touch_tool.utils.AppLog;
import top.bogey.touch_tool.utils.AppUtil;
import top.bogey.touch_tool.utils.DisplayUtil;
import top.bogey.touch_tool.utils.callback.ResultCallback;

/* JADX INFO: compiled from: BlueprintCanvasView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000À\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\b\u0007\n\u0002\b\u0004\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011*\u0006\u0080\u0001\u0087\u0001\u008b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0006\u008c\u0002\u008d\u0002\u008e\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0082\u0001\u001a\u00020\n2\u0007\u0010\u0083\u0001\u001a\u0002012\u0007\u0010\u0084\u0001\u001a\u00020\nH\u0002J\u001b\u0010\u0085\u0001\u001a\u00020\n2\u0007\u0010\u0083\u0001\u001a\u0002012\u0007\u0010\u0084\u0001\u001a\u00020\nH\u0002J\n\u0010\u0097\u0001\u001a\u00030\u0098\u0001H\u0014J\n\u0010\u0099\u0001\u001a\u00030\u0098\u0001H\u0014J\u0016\u0010\u009a\u0001\u001a\u00030\u0098\u00012\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009c\u0001H\u0014J.\u0010\u009d\u0001\u001a\u00030\u0098\u00012\u0007\u0010\u009e\u0001\u001a\u00020\n2\u0007\u0010\u009f\u0001\u001a\u00020\n2\u0007\u0010 \u0001\u001a\u00020\n2\u0007\u0010¡\u0001\u001a\u00020\nH\u0014J\u0014\u0010¢\u0001\u001a\u00030\u0098\u00012\b\u0010£\u0001\u001a\u00030¤\u0001H\u0014J\u0014\u0010¥\u0001\u001a\u00030\u0098\u00012\b\u0010£\u0001\u001a\u00030¤\u0001H\u0002J\u0013\u0010¦\u0001\u001a\u00020.2\b\u0010§\u0001\u001a\u00030¨\u0001H\u0017J\t\u0010©\u0001\u001a\u00020\u0001H\u0016J\u0013\u0010ª\u0001\u001a\u00030\u0098\u00012\u0007\u0010«\u0001\u001a\u00020TH\u0016J\u000b\u0010¬\u0001\u001a\u0004\u0018\u00010TH\u0016J\t\u0010\u00ad\u0001\u001a\u00020\u000eH\u0016J\u0012\u0010®\u0001\u001a\u00030\u0098\u00012\u0006\u0010[\u001a\u00020.H\u0016J\t\u0010¯\u0001\u001a\u00020.H\u0016J\u0013\u0010°\u0001\u001a\u00020.2\b\u0010±\u0001\u001a\u00030²\u0001H\u0016J\u0014\u0010³\u0001\u001a\u00030\u0098\u00012\b\u0010±\u0001\u001a\u00030²\u0001H\u0016J\n\u0010´\u0001\u001a\u00030\u0098\u0001H\u0016J\u0013\u0010µ\u0001\u001a\u00030\u0098\u00012\u0007\u0010¶\u0001\u001a\u00020*H\u0016J\u0014\u0010·\u0001\u001a\u00030\u0098\u00012\b\u0010±\u0001\u001a\u00030²\u0001H\u0016J\n\u0010¸\u0001\u001a\u00030\u0098\u0001H\u0016J\u0011\u0010¹\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010º\u0001H\u0016J\u0011\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010º\u0001H\u0016J\n\u0010¼\u0001\u001a\u00030\u0098\u0001H\u0016J\u0014\u0010½\u0001\u001a\u00030\u0098\u00012\b\u0010±\u0001\u001a\u00030²\u0001H\u0016J\u0013\u0010¾\u0001\u001a\u00030\u0098\u00012\u0007\u0010¿\u0001\u001a\u00020.H\u0016J\n\u0010À\u0001\u001a\u00030\u0098\u0001H\u0016J\n\u0010Á\u0001\u001a\u00030\u0098\u0001H\u0016J\u001c\u0010Â\u0001\u001a\u00030\u0098\u00012\u0007\u0010Ã\u0001\u001a\u00020\u00012\u0007\u0010Ä\u0001\u001a\u00020dH\u0016J\f\u0010Å\u0001\u001a\u0005\u0018\u00010Æ\u0001H\u0016J\u001d\u0010Ç\u0001\u001a\u00030\u0098\u00012\u0011\u0010È\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Æ\u00010É\u0001H\u0016J\n\u0010Ê\u0001\u001a\u00030Ë\u0001H\u0016J\u0016\u0010Ì\u0001\u001a\u000f\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u0002010Í\u0001H\u0016J\n\u0010Î\u0001\u001a\u00030\u0098\u0001H\u0016J\"\u0010Î\u0001\u001a\u00030\u0098\u00012\u0016\u0010Ï\u0001\u001a\u0011\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u000201\u0018\u00010Í\u0001H\u0016J\n\u0010Ð\u0001\u001a\u00030\u0098\u0001H\u0016J\t\u0010Ñ\u0001\u001a\u00020.H\u0016J\t\u0010Ò\u0001\u001a\u00020.H\u0016J\t\u0010Ó\u0001\u001a\u00020.H\u0016J\t\u0010Ô\u0001\u001a\u00020.H\u0016J\u0015\u0010Õ\u0001\u001a\u00030\u0098\u00012\t\u0010Ö\u0001\u001a\u0004\u0018\u00010DH\u0016J\b\u0010×\u0001\u001a\u00030\u0098\u0001J\u0013\u0010Ø\u0001\u001a\u00030\u0098\u00012\t\u0010Ö\u0001\u001a\u0004\u0018\u00010DJ\u0013\u0010Ù\u0001\u001a\u00030\u0098\u00012\u0007\u0010Ú\u0001\u001a\u00020.H\u0016J\t\u0010Û\u0001\u001a\u00020.H\u0016J\u0013\u0010Ü\u0001\u001a\u00030\u0098\u00012\u0007\u0010Ý\u0001\u001a\u00020.H\u0016J\t\u0010Þ\u0001\u001a\u00020.H\u0016J\t\u0010ß\u0001\u001a\u00020.H\u0016J\n\u0010à\u0001\u001a\u00030\u0098\u0001H\u0016J\u0015\u0010á\u0001\u001a\u00030\u0098\u00012\t\u0010«\u0001\u001a\u0004\u0018\u00010TH\u0016J\u0015\u0010â\u0001\u001a\u00030\u0098\u00012\t\u0010«\u0001\u001a\u0004\u0018\u00010TH\u0016J\u0015\u0010ã\u0001\u001a\u00030\u0098\u00012\t\u0010«\u0001\u001a\u0004\u0018\u00010TH\u0016J\u0016\u0010á\u0001\u001a\u00030\u0098\u00012\n\u0010ä\u0001\u001a\u0005\u0018\u00010å\u0001H\u0016J\u0016\u0010â\u0001\u001a\u00030\u0098\u00012\n\u0010ä\u0001\u001a\u0005\u0018\u00010å\u0001H\u0016J\u0016\u0010ã\u0001\u001a\u00030\u0098\u00012\n\u0010ä\u0001\u001a\u0005\u0018\u00010å\u0001H\u0016J\n\u0010æ\u0001\u001a\u00030\u0098\u0001H\u0002J\u0012\u0010ç\u0001\u001a\u00020.2\u0007\u0010«\u0001\u001a\u00020TH\u0002J\u0013\u0010è\u0001\u001a\u00030\u0098\u00012\u0007\u0010¶\u0001\u001a\u00020*H\u0002JE\u0010é\u0001\u001a\u00030\u0098\u00012\b\u0010ê\u0001\u001a\u00030ë\u00012\u0007\u0010ì\u0001\u001a\u00020.2\u0014\u0010í\u0001\u001a\u000f\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0Í\u00012\u0007\u0010î\u0001\u001a\u00020\u000e2\u0007\u0010ï\u0001\u001a\u00020\u000eH\u0002J<\u0010ð\u0001\u001a\u00030\u0098\u00012\u0007\u0010Ä\u0001\u001a\u00020d2\b\u0010ñ\u0001\u001a\u00030ë\u00012\u0007\u0010ò\u0001\u001a\u00020.2\u0014\u0010í\u0001\u001a\u000f\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0Í\u0001H\u0003J\u0013\u0010ó\u0001\u001a\u00030\u0098\u00012\u0007\u0010ô\u0001\u001a\u00020gH\u0002J\n\u0010õ\u0001\u001a\u00030\u0098\u0001H\u0002J\u001b\u0010ö\u0001\u001a\u00020.2\u0007\u0010÷\u0001\u001a\u00020\u000e2\u0007\u0010ø\u0001\u001a\u00020\u000eH\u0002J\u0013\u0010ù\u0001\u001a\u00030\u0098\u00012\u0007\u0010ú\u0001\u001a\u00020QH\u0002J$\u0010û\u0001\u001a\u00030\u0098\u00012\u0007\u0010ü\u0001\u001a\u0002012\u000f\u0010ý\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010þ\u0001H\u0002J\n\u0010ÿ\u0001\u001a\u00030\u0098\u0001H\u0002J\u0013\u0010\u0080\u0002\u001a\u00030\u0098\u00012\u0007\u0010¶\u0001\u001a\u00020*H\u0002J\n\u0010\u0081\u0002\u001a\u00030\u0098\u0001H\u0002J\n\u0010\u0082\u0002\u001a\u00030\u0098\u0001H\u0002J\n\u0010\u0083\u0002\u001a\u00030\u0098\u0001H\u0002J\n\u0010\u0084\u0002\u001a\u00030\u0098\u0001H\u0002J\n\u0010\u0085\u0002\u001a\u00030\u0098\u0001H\u0002J\u0013\u0010\u0086\u0002\u001a\u00030\u0098\u00012\u0007\u0010\u0087\u0002\u001a\u000201H\u0002J\n\u0010\u0088\u0002\u001a\u00030\u0098\u0001H\u0002J\n\u0010\u0089\u0002\u001a\u00030\u0098\u0001H\u0002J\n\u0010\u008a\u0002\u001a\u00030\u0098\u0001H\u0002J\n\u0010\u008b\u0002\u001a\u00030\u0098\u0001H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010(\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010,\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u00102\u001a\n 4*\u0004\u0018\u00010303X\u0082\u0004¢\u0006\u0004\n\u0002\u00105R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010R\u001a\u001e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020U0Sj\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020U`VX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020QX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020YX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020YX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010e\u001a\u0012\u0012\u0004\u0012\u00020g0fj\b\u0012\u0004\u0012\u00020g`hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010i\u001a\u0004\u0018\u00010gX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020QX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010o\u001a\u0012\u0012\u0004\u0012\u00020p0fj\b\u0012\u0004\u0012\u00020p`hX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010q\u001a\u0012\u0012\u0004\u0012\u00020r0fj\b\u0012\u0004\u0012\u00020r`hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010s\u001a\b\u0012\u0004\u0012\u00020p0tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010u\u001a\b\u0012\u0004\u0012\u0002010tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020wX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020{X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020}X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u007f\u001a\u00030\u0080\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0081\u0001R\u0013\u0010\u0086\u0001\u001a\u00030\u0087\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0088\u0001R\u000f\u0010\u0089\u0001\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u008a\u0001\u001a\u00030\u008b\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u008c\u0001R\u000f\u0010\u008d\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u008e\u0001\u001a\u00020.8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u000f\u0010\u0090\u0001\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0093\u0001\u001a\u00030\u0094\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0095\u0001\u001a\u00030\u0096\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u008f\u0002"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView;", "Landroid/view/View;", "Ltop/bogey/touch_tool/ui/blueprint/IBlueprintCanvas;", "Ltop/bogey/touch_tool/bean/save/task/TaskSaveListener;", "Ltop/bogey/touch_tool/bean/save/variable/VariableSaveListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "gridSize", "", "touchSlopPx", "palette", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintThemePalette;", "measurer", "Ltop/bogey/touch_tool/ui/blueprint/canvas/AndroidTextMeasurer;", "stringResolver", "Ltop/bogey/touch_tool/ui/blueprint/canvas/AndroidBlueprintStringResolver;", "bitmapCache", "Ltop/bogey/touch_tool/ui/blueprint/canvas/PinBitmapCache;", "renderCache", "Ltop/bogey/touch_tool/ui/blueprint/canvas/CardRenderCache;", "tileCache", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTileCache;", "perfMonitor", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintPerfMonitor;", "scene", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "getScene", "()Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintScene;", "camera", "Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;", "getCamera", "()Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D;", "gestureMachine", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine;", "deferredAssetInvalidations", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "pendingAssetInvalidations", "assetFlushScheduled", "", "isFlinging", "lastSelfSaveMs", "", "choreographer", "Landroid/view/Choreographer;", "kotlin.jvm.PlatformType", "Landroid/view/Choreographer;", "assetFlushFrameCallback", "Landroid/view/Choreographer$FrameCallback;", "renderer", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintRenderer;", "minimapRenderer", "Ltop/bogey/touch_tool/ui/blueprint/canvas/MinimapOverlayRenderer;", "actionDispatcher", "Ltop/bogey/touch_tool/ui/blueprint/canvas/PinActionDispatcher;", "inlineEditor", "Ltop/bogey/touch_tool/ui/blueprint/canvas/CanvasInlineEditor;", "hadInlineEditOnDown", "mainHandler", "Landroid/os/Handler;", "pendingLongPress", "Ljava/lang/Runnable;", "pendingPinTapTimeout", "overScroller", "Landroid/widget/OverScroller;", "focusAnimator", "Landroid/animation/ValueAnimator;", "animStartCamera", "Ltop/bogey/touch_tool/ui/blueprint/engine/Camera2D$CameraState;", "animTargetCamera", "highlightAnimator", "highlightActionId", "highlightAlpha", "highlightRectWorld", "Ltop/bogey/touch_tool/ui/blueprint/engine/BoxF;", "layoutInfoMap", "Ljava/util/HashMap;", "Ltop/bogey/touch_tool/bean/task/Task;", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$TaskEditLayoutInfo;", "Lkotlin/collections/HashMap;", "allBoundsTmp", "viewLocTmp", "", "childLocTmp", "editable", "loaded", "listenersRegistered", "historyChangedListener", "dirtyMutationListener", "pendingFocusActionId", "pendingFitToScreen", "cacheAreaView", "cacheBoxGroup", "Landroid/view/ViewGroup;", "cachedEntries", "Ljava/util/ArrayList;", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$CachedPinEntry;", "Lkotlin/collections/ArrayList;", "pendingPickedCacheEntry", "draggingFromCache", "edgeScrollActive", "edgeLastScreenX", "edgeLastScreenY", "prewarmViewportBox", "prewarmSpatialTmp", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "prewarmCandidates", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$PrewarmCandidate;", "prewarmQueue", "Lkotlin/collections/ArrayDeque;", "tilePrewarmQueue", "tilePrewarmRange", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintTilePolicy$TileRange;", "prewarmActive", "prewarmTilesFirst", "tilePrewarmSortKeys", "", "tilePrewarmSortDistSq", "", "scaleSettleRunnable", "flingFrameCallback", "top/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$flingFrameCallback$1", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$flingFrameCallback$1;", "drainTilePrewarmQueue", "startNs", "initialRecorded", "drainCardPrewarmQueue", "prewarmFrameCallback", "top/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$prewarmFrameCallback$1", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$prewarmFrameCallback$1;", "prewarmStartRunnable", "edgeFrameCallback", "top/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$edgeFrameCallback$1", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$edgeFrameCallback$1;", "isScaling", "isActivelyScaling", "()Z", "lastScaleFocusX", "lastScaleFocusY", "allowFlingThisGesture", "scaleDetector", "Landroid/view/ScaleGestureDetector;", "gestureDetector", "Landroid/view/GestureDetector;", "onAttachedToWindow", "", "onDetachedFromWindow", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onSizeChanged", "w", "h", "oldw", "oldh", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawFocusHighlight", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "asView", "setTask", AppUtil.TASK_DIR_NAME, "getTask", "getScale", "setEditable", "isLoaded", "addNewAction", "action", "Ltop/bogey/touch_tool/bean/action/Action;", "initActionPos", "removeSelectedCards", "focusCard", "actionId", "addSelectedCard", "cleanSelectedCards", "getSelectedActions", "", "getSelectedActionsCopy", "refreshPinView", "refreshCardLockState", "setSelectedCardsLocked", "locked", "syncCards", "checkCards", "initCacheBoxArea", "areaView", "cacheBox", "takeTaskCapture", "Landroid/graphics/Bitmap;", "takeTaskCaptureAsync", "callback", "Ltop/bogey/touch_tool/utils/callback/ResultCallback;", "createCardSizeProvider", "Ltop/bogey/touch_tool/ui/blueprint/CardLayoutHelper$CardSizeProvider;", "captureActionPositions", "", "onActionsArranged", "beforePositions", "fitToScreen", "undo", "redo", "canUndo", "canRedo", "setHistoryChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "markSelfSaveTriggered", "setDirtyMutationListener", "setMinimapVisible", "visible", "isMinimapVisible", "setTileCacheEnabled", "enabled", "isTileCacheEnabled", "supportsEnhancedFeatures", "destroyCanvas", "onCreate", "onUpdate", "onRemove", "var", "Ltop/bogey/touch_tool/bean/task/Variable;", "onVariableChanged", "hasExternalActionMembershipChange", "refreshCardFull", "showActionSelectorForDroppedPin", "touchedPin", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "isDragLink", "selectedLinks", "screenX", "screenY", "addCachedPinEntry", "pinNode", "isDragPin", "removeCachedPinEntry", "entry", "clearCachedPins", "isScreenPointInCacheArea", "canvasLocalX", "canvasLocalY", "ensureWorldRectVisibleForEdit", "worldBox", "animateCameraToTarget", "durationMs", "computeTarget", "Lkotlin/Function0;", "persistCurrentScale", "startFocusHighlight", "cancelCameraAnimations", "stopFling", "finishFlingCleanup", "cancelPendingAssetInvalidations", "flushDeferredAssetInvalidations", "scheduleIdlePrewarm", "delayMs", "cancelIdlePrewarm", "startIdlePrewarm", "cancelHighlightAnimation", "stopEdgeScroll", "TaskEditLayoutInfo", "CachedPinEntry", "PrewarmCandidate", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BlueprintCanvasView extends View implements IBlueprintCanvas, TaskSaveListener, VariableSaveListener {
    final PinActionDispatcher actionDispatcher;
    final BoxF allBoundsTmp;
    boolean allowFlingThisGesture;
    final Camera2D.CameraState animStartCamera;
    final Camera2D.CameraState animTargetCamera;
    final Choreographer.FrameCallback assetFlushFrameCallback;
    boolean assetFlushScheduled;
    final PinBitmapCache bitmapCache;
    View cacheAreaView;
    ViewGroup cacheBoxGroup;
    final ArrayList<CachedPinEntry> cachedEntries;
    final Camera2D camera;
    final int[] childLocTmp;
    final Choreographer choreographer;
    final HashSet<String> deferredAssetInvalidations;
    Runnable dirtyMutationListener;
    boolean draggingFromCache;
    final BlueprintCanvasView$edgeFrameCallback$1 edgeFrameCallback;
    float edgeLastScreenX;
    float edgeLastScreenY;
    boolean edgeScrollActive;
    boolean editable;
    final BlueprintCanvasView$flingFrameCallback$1 flingFrameCallback;
    ValueAnimator focusAnimator;
    final GestureDetector gestureDetector;
    final BlueprintGestureMachine gestureMachine;
    final float gridSize;
    boolean hadInlineEditOnDown;
    String highlightActionId;
    float highlightAlpha;
    ValueAnimator highlightAnimator;
    final BoxF highlightRectWorld;
    Runnable historyChangedListener;
    CanvasInlineEditor inlineEditor;
    boolean isFlinging;
    boolean isScaling;
    float lastScaleFocusX;
    float lastScaleFocusY;
    long lastSelfSaveMs;
    final HashMap<Task, TaskEditLayoutInfo> layoutInfoMap;
    boolean listenersRegistered;
    boolean loaded;
    final Handler mainHandler;
    final AndroidTextMeasurer measurer;
    final MinimapOverlayRenderer minimapRenderer;
    final OverScroller overScroller;
    final BlueprintThemePalette palette;
    final HashSet<String> pendingAssetInvalidations;
    boolean pendingFitToScreen;
    String pendingFocusActionId;
    Runnable pendingLongPress;
    CachedPinEntry pendingPickedCacheEntry;
    Runnable pendingPinTapTimeout;
    final BlueprintPerfMonitor perfMonitor;
    boolean prewarmActive;
    final ArrayList<PrewarmCandidate> prewarmCandidates;
    final BlueprintCanvasView$prewarmFrameCallback$1 prewarmFrameCallback;
    final ArrayDeque<CardNode> prewarmQueue;
    final ArrayList<CardNode> prewarmSpatialTmp;
    final Runnable prewarmStartRunnable;
    boolean prewarmTilesFirst;
    final BoxF prewarmViewportBox;
    final CardRenderCache renderCache;
    final BlueprintRenderer renderer;
    final ScaleGestureDetector scaleDetector;
    final Runnable scaleSettleRunnable;
    final BlueprintScene scene;
    final AndroidBlueprintStringResolver stringResolver;
    final BlueprintTileCache tileCache;
    final ArrayDeque<Long> tilePrewarmQueue;
    final BlueprintTilePolicy.TileRange tilePrewarmRange;
    float[] tilePrewarmSortDistSq;
    long[] tilePrewarmSortKeys;
    final float touchSlopPx;
    final int[] viewLocTmp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /** 运行结果落库后清掉卡片缓存并重绘，角标才会立刻更新。 */
    private final top.bogey.touch_tool.bean.other.run.RunResultSaver.OnRunResultListener runBadgeListener =
            new top.bogey.touch_tool.bean.other.run.RunResultSaver.OnRunResultListener() {
                @Override
                public void onRunResultRecorded() {
                    post(new Runnable() {
                        @Override
                        public void run() {
                            BlueprintCanvasView.this.renderCache.clear();
                            BlueprintCanvasView.this.invalidate();
                            int matched = 0;
                            for (String id : BlueprintCanvasView.this.scene.nodeMap.keySet()) {
                                if (top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().get(id) != null) matched++;
                            }
                            top.bogey.touch_tool.utils.DevDiag.log("run", "afterRecord matched=" + matched + "/"
                                    + BlueprintCanvasView.this.scene.nodeMap.size()
                                    + " resultIds=" + top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().actionIds()
                                    + " sceneIds=" + BlueprintCanvasView.this.scene.nodeMap.keySet());
                        }
                    });
                }
            };

    public BlueprintCanvasView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().addListener(this.runBadgeListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlueprintCanvasView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public boolean supportsEnhancedFeatures() {
        return true;
    }

    public /* synthetic */ BlueprintCanvasView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlueprintCanvasView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        float fDp2px = DisplayUtil.dp2px(context, 12.0f);
        this.gridSize = fDp2px;
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.touchSlopPx = scaledTouchSlop;
        BlueprintThemePalette blueprintThemePalette = new BlueprintThemePalette(context);
        this.palette = blueprintThemePalette;
        AndroidTextMeasurer androidTextMeasurer = new AndroidTextMeasurer();
        this.measurer = androidTextMeasurer;
        AndroidBlueprintStringResolver androidBlueprintStringResolver = new AndroidBlueprintStringResolver(context);
        this.stringResolver = androidBlueprintStringResolver;
        PinBitmapCache pinBitmapCache = new PinBitmapCache();
        this.bitmapCache = pinBitmapCache;
        CardRenderCache cardRenderCache = new CardRenderCache(0, 1, null);
        this.renderCache = cardRenderCache;
        BlueprintTileCache blueprintTileCache = new BlueprintTileCache(0, 0, 3, null);
        this.tileCache = blueprintTileCache;
        BlueprintPerfMonitor blueprintPerfMonitor = new BlueprintPerfMonitor();
        this.perfMonitor = blueprintPerfMonitor;
        BlueprintScene blueprintScene = new BlueprintScene(fDp2px, androidTextMeasurer, androidBlueprintStringResolver);
        this.scene = blueprintScene;
        Camera2D camera2D = new Camera2D(fDp2px * 5.0f, fDp2px * 5.0f, 0.75f);
        this.camera = camera2D;
        BlueprintGestureMachine blueprintGestureMachine = new BlueprintGestureMachine(blueprintScene, camera2D, scaledTouchSlop);
        this.gestureMachine = blueprintGestureMachine;
        this.deferredAssetInvalidations = new HashSet<>(16);
        this.pendingAssetInvalidations = new HashSet<>(16);
        this.choreographer = Choreographer.getInstance();
        this.assetFlushFrameCallback = new BlueprintCanvasView$$ExternalSyntheticLambda2(this);
        this.renderer = new BlueprintRenderer(context, blueprintThemePalette, pinBitmapCache, cardRenderCache, blueprintPerfMonitor.getConfig(), blueprintTileCache, new BlueprintCanvasView$$ExternalSyntheticLambda9(this));
        MinimapOverlayRenderer minimapOverlayRenderer = new MinimapOverlayRenderer(context, blueprintThemePalette);
        minimapOverlayRenderer.setVisible(SettingSaver.BLUEPRINT_SHOW_MINIMAP.get().booleanValue());
        this.minimapRenderer = minimapOverlayRenderer;
        BlueprintCanvasView blueprintCanvasView = this;
        PinActionDispatcher pinActionDispatcher = new PinActionDispatcher(blueprintCanvasView, blueprintScene, camera2D, new BlueprintCanvasView$$ExternalSyntheticLambda10(this));
        this.actionDispatcher = pinActionDispatcher;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.overScroller = new OverScroller(context);
        this.animStartCamera = new Camera2D.CameraState(0.0f, 0.0f, 0.0f, 7, null);
        this.animTargetCamera = new Camera2D.CameraState(0.0f, 0.0f, 0.0f, 7, null);
        this.highlightRectWorld = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.layoutInfoMap = new HashMap<>();
        this.allBoundsTmp = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.viewLocTmp = new int[2];
        this.childLocTmp = new int[2];
        this.editable = true;
        this.cachedEntries = new ArrayList<>();
        this.prewarmViewportBox = new BoxF(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        this.prewarmSpatialTmp = new ArrayList<>(64);
        this.prewarmCandidates = new ArrayList<>(128);
        this.prewarmQueue = new ArrayDeque<>(128);
        this.tilePrewarmQueue = new ArrayDeque<>(64);
        this.tilePrewarmRange = new BlueprintTilePolicy.TileRange(0, 0, 0, 0, 15, null);
        this.prewarmTilesFirst = true;
        this.tilePrewarmSortKeys = new long[64];
        this.tilePrewarmSortDistSq = new float[64];
        this.scaleSettleRunnable = new BlueprintCanvasView$$ExternalSyntheticLambda12(this);
        this.flingFrameCallback = new BlueprintCanvasView$flingFrameCallback$1(this);
        this.prewarmFrameCallback = new BlueprintCanvasView$prewarmFrameCallback$1(this);
        this.prewarmStartRunnable = new BlueprintCanvasView$$ExternalSyntheticLambda13(this);
        this.edgeFrameCallback = new BlueprintCanvasView$edgeFrameCallback$1(this);
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, new BlueprintCanvasView$scaleDetector$1(this));
        scaleGestureDetector.setQuickScaleEnabled(false);
        this.scaleDetector = scaleGestureDetector;
        this.gestureDetector = new GestureDetector(context, new BlueprintCanvasView$gestureDetector$1(this));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        blueprintPerfMonitor.getConfig().disableTileCache = !SettingSaver.BLUEPRINT_TILE_CACHE.get().booleanValue();
        this.inlineEditor = new CanvasInlineEditor(blueprintCanvasView, blueprintScene, camera2D, blueprintThemePalette, new BlueprintCanvasView$$ExternalSyntheticLambda14(this), new BlueprintCanvasView$$ExternalSyntheticLambda15(this), new BlueprintCanvasView$$ExternalSyntheticLambda16(this));
        blueprintScene.setOnSelectionChanged(new BlueprintCanvasView$$ExternalSyntheticLambda17(this));
        blueprintScene.setOnSceneMutated(new BlueprintCanvasView$$ExternalSyntheticLambda18(this));
        blueprintScene.setOnPinLayoutDirty(new BlueprintCanvasView$$ExternalSyntheticLambda3(this));
        blueprintScene.setOnCardRemoved(new BlueprintCanvasView$$ExternalSyntheticLambda4(this));
        blueprintScene.setOnTileDirtyRect(new BlueprintCanvasView$$ExternalSyntheticLambda5(this));
        blueprintScene.getCommandStack().setOnStackChanged(new BlueprintCanvasView$$ExternalSyntheticLambda6(this));
        pinActionDispatcher.setOnStartInlineEdit(new BlueprintCanvasView$$ExternalSyntheticLambda7(this));
        pinActionDispatcher.setOnOpenNetAssign(new BlueprintCanvasView$$ExternalSyntheticLambda8(this));
        blueprintGestureMachine.setCallbacks(new AnonymousClass12());
    }

    /* JADX INFO: compiled from: BlueprintCanvasView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$TaskEditLayoutInfo;", "", "scale", "", "tx", "ty", "<init>", "(FFF)V", "getScale", "()F", "setScale", "(F)V", "getTx", "setTx", "getTy", "setTy", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    static final /* data */ class TaskEditLayoutInfo {
        float scale;
        float tx;
        float ty;

        public TaskEditLayoutInfo() {
            this(0.0f, 0.0f, 0.0f, 7, null);
        }

        public static /* synthetic */ TaskEditLayoutInfo copy$default(TaskEditLayoutInfo taskEditLayoutInfo, float f, float f2, float f3, int i, Object obj) {
            if ((i & 1) != 0) {
                f = taskEditLayoutInfo.scale;
            }
            if ((i & 2) != 0) {
                f2 = taskEditLayoutInfo.tx;
            }
            if ((i & 4) != 0) {
                f3 = taskEditLayoutInfo.ty;
            }
            return taskEditLayoutInfo.copy(f, f2, f3);
        }

        

        

        

        public final TaskEditLayoutInfo copy(float scale, float tx, float ty) {
            return new TaskEditLayoutInfo(scale, tx, ty);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskEditLayoutInfo)) {
                return false;
            }
            TaskEditLayoutInfo taskEditLayoutInfo = (TaskEditLayoutInfo) other;
            return Float.compare(this.scale, taskEditLayoutInfo.scale) == 0 && Float.compare(this.tx, taskEditLayoutInfo.tx) == 0 && Float.compare(this.ty, taskEditLayoutInfo.ty) == 0;
        }

        public int hashCode() {
            return (((Float.hashCode(this.scale) * 31) + Float.hashCode(this.tx)) * 31) + Float.hashCode(this.ty);
        }

        public String toString() {
            return "TaskEditLayoutInfo(scale=" + this.scale + ", tx=" + this.tx + ", ty=" + this.ty + ")";
        }

        public TaskEditLayoutInfo(float f, float f2, float f3) {
            this.scale = f;
            this.tx = f2;
            this.ty = f3;
        }

        public /* synthetic */ TaskEditLayoutInfo(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.75f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3);
        }

        public final float getScale() {
            return this.scale;
        }

        public final void setScale(float f) {
            this.scale = f;
        }

        public final float getTx() {
            return this.tx;
        }

        public final void setTx(float f) {
            this.tx = f;
        }

        public final float getTy() {
            return this.ty;
        }

        public final void setTy(float f) {
            this.ty = f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BlueprintCanvasView.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$CachedPinEntry;", "", "view", "Ltop/bogey/touch_tool/ui/blueprint/pin/PinCachedView;", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "isDragPin", "", "selectedLinks", "", "", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/pin/PinCachedView;Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;ZLjava/util/Map;)V", "getView", "()Ltop/bogey/touch_tool/ui/blueprint/pin/PinCachedView;", "getPinNode", "()Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "()Z", "getSelectedLinks", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    static final /* data */ class CachedPinEntry {
        final boolean isDragPin;
        final PinNode pinNode;
        final Map<String, String> selectedLinks;
        final PinCachedView view;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CachedPinEntry copy$default(CachedPinEntry cachedPinEntry, PinCachedView pinCachedView, PinNode pinNode, boolean z, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                pinCachedView = cachedPinEntry.view;
            }
            if ((i & 2) != 0) {
                pinNode = cachedPinEntry.pinNode;
            }
            if ((i & 4) != 0) {
                z = cachedPinEntry.isDragPin;
            }
            if ((i & 8) != 0) {
                map = cachedPinEntry.selectedLinks;
            }
            return cachedPinEntry.copy(pinCachedView, pinNode, z, map);
        }

        

        

        

        public final Map<String, String> component4() {
            return this.selectedLinks;
        }

        public final CachedPinEntry copy(PinCachedView view, PinNode pinNode, boolean isDragPin, Map<String, String> selectedLinks) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            Intrinsics.checkNotNullParameter(selectedLinks, "selectedLinks");
            return new CachedPinEntry(view, pinNode, isDragPin, selectedLinks);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedPinEntry)) {
                return false;
            }
            CachedPinEntry cachedPinEntry = (CachedPinEntry) other;
            return Intrinsics.areEqual(this.view, cachedPinEntry.view) && Intrinsics.areEqual(this.pinNode, cachedPinEntry.pinNode) && this.isDragPin == cachedPinEntry.isDragPin && Intrinsics.areEqual(this.selectedLinks, cachedPinEntry.selectedLinks);
        }

        public int hashCode() {
            return (((((this.view.hashCode() * 31) + this.pinNode.hashCode()) * 31) + Boolean.hashCode(this.isDragPin)) * 31) + this.selectedLinks.hashCode();
        }

        public String toString() {
            return "CachedPinEntry(view=" + this.view + ", pinNode=" + this.pinNode + ", isDragPin=" + this.isDragPin + ", selectedLinks=" + this.selectedLinks + ")";
        }

        public CachedPinEntry(PinCachedView view, PinNode pinNode, boolean z, Map<String, String> selectedLinks) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            Intrinsics.checkNotNullParameter(selectedLinks, "selectedLinks");
            this.view = view;
            this.pinNode = pinNode;
            this.isDragPin = z;
            this.selectedLinks = selectedLinks;
        }

        public final PinCachedView getView() {
            return this.view;
        }

        public final PinNode getPinNode() {
            return this.pinNode;
        }

        public final boolean isDragPin() {
            return this.isDragPin;
        }

        public final Map<String, String> getSelectedLinks() {
            return this.selectedLinks;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BlueprintCanvasView.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$PrewarmCandidate;", "", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "distSq", "", "<init>", "(Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;F)V", "getCard", "()Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "getDistSq", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    static final /* data */ class PrewarmCandidate {
        final CardNode card;
        final float distSq;

        public static /* synthetic */ PrewarmCandidate copy$default(PrewarmCandidate prewarmCandidate, CardNode cardNode, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                cardNode = prewarmCandidate.card;
            }
            if ((i & 2) != 0) {
                f = prewarmCandidate.distSq;
            }
            return prewarmCandidate.copy(cardNode, f);
        }

        

        

        public final PrewarmCandidate copy(CardNode card, float distSq) {
            Intrinsics.checkNotNullParameter(card, "card");
            return new PrewarmCandidate(card, distSq);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrewarmCandidate)) {
                return false;
            }
            PrewarmCandidate prewarmCandidate = (PrewarmCandidate) other;
            return Intrinsics.areEqual(this.card, prewarmCandidate.card) && Float.compare(this.distSq, prewarmCandidate.distSq) == 0;
        }

        public int hashCode() {
            return (this.card.hashCode() * 31) + Float.hashCode(this.distSq);
        }

        public String toString() {
            return "PrewarmCandidate(card=" + this.card + ", distSq=" + this.distSq + ")";
        }

        public PrewarmCandidate(CardNode card, float f) {
            Intrinsics.checkNotNullParameter(card, "card");
            this.card = card;
            this.distSq = f;
        }

        public final CardNode getCard() {
            return this.card;
        }

        public final float getDistSq() {
            return this.distSq;
        }
    }

    public final BlueprintScene getScene() {
        return this.scene;
    }

    public final Camera2D getCamera() {
        return this.camera;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void assetFlushFrameCallback$lambda$0(BlueprintCanvasView blueprintCanvasView, long j) {
        blueprintCanvasView.assetFlushScheduled = false;
        if (!blueprintCanvasView.isAttachedToWindow() || blueprintCanvasView.isFlinging || blueprintCanvasView.pendingAssetInvalidations.isEmpty()) {
            return;
        }
        Iterator<String> it = blueprintCanvasView.pendingAssetInvalidations.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            blueprintCanvasView.renderCache.invalidateCard(str);
            blueprintCanvasView.tileCache.invalidateCardBounds(blueprintCanvasView.scene, str);
        }
        blueprintCanvasView.pendingAssetInvalidations.clear();
        blueprintCanvasView.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderer$lambda$1(BlueprintCanvasView blueprintCanvasView, String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        if (blueprintCanvasView.isFlinging) {
            if (actionId.length() > 0) {
                blueprintCanvasView.deferredAssetInvalidations.add(actionId);
            }
            return Unit.INSTANCE;
        }
        if (actionId.length() > 0) {
            blueprintCanvasView.pendingAssetInvalidations.add(actionId);
        }
        if (!blueprintCanvasView.assetFlushScheduled && blueprintCanvasView.isAttachedToWindow()) {
            blueprintCanvasView.assetFlushScheduled = true;
            blueprintCanvasView.choreographer.postFrameCallback(blueprintCanvasView.assetFlushFrameCallback);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit actionDispatcher$lambda$3(BlueprintCanvasView blueprintCanvasView, String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        blueprintCanvasView.refreshCardFull(actionId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scaleSettleRunnable$lambda$4(BlueprintCanvasView blueprintCanvasView) {
        if (!blueprintCanvasView.isAttachedToWindow() || blueprintCanvasView.isActivelyScaling()) {
            return;
        }
        blueprintCanvasView.invalidate();
        blueprintCanvasView.scheduleIdlePrewarm(120L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int drainTilePrewarmQueue(long startNs, int initialRecorded) {
        while (!this.tilePrewarmQueue.isEmpty() && initialRecorded < 1 && System.nanoTime() - startNs < 2500000) {
            long jLongValue = this.tilePrewarmQueue.removeFirst().longValue();
            if (this.renderer.prewarmTile(BlueprintTilePolicy.INSTANCE.unpackBucket(jLongValue), BlueprintTilePolicy.INSTANCE.unpackTx(jLongValue), BlueprintTilePolicy.INSTANCE.unpackTy(jLongValue), this.scene, this.gridSize)) {
                initialRecorded++;
            }
        }
        return initialRecorded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int drainCardPrewarmQueue(long startNs, int initialRecorded) {
        while (!this.prewarmQueue.isEmpty() && initialRecorded < 2 && System.nanoTime() - startNs < 2500000) {
            CardNode cardNodeRemoveFirst = this.prewarmQueue.removeFirst();
            if (this.scene.nodeMap.get(cardNodeRemoveFirst.actionId) == cardNodeRemoveFirst && this.renderer.prewarmCard(cardNodeRemoveFirst, this.gridSize)) {
                initialRecorded++;
            }
        }
        return initialRecorded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isActivelyScaling() {
        return this.isScaling || this.gestureMachine.getState() == BlueprintGestureMachine.State.PINCH_SCALE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$7(BlueprintCanvasView blueprintCanvasView, String actionId, String pinId, int i) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(pinId, "pinId");
        String str = blueprintCanvasView.renderer.activeEditActionId;
        blueprintCanvasView.renderer.activeEditActionId = actionId;
        blueprintCanvasView.renderer.activeEditPinId = pinId;
        blueprintCanvasView.renderer.activeEditSubField = i;
        if (str.length() > 0) {
            blueprintCanvasView.renderCache.invalidateCard(str);
        }
        if (actionId.length() > 0) {
            blueprintCanvasView.renderCache.invalidateCard(actionId);
        }
        blueprintCanvasView.invalidate();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$8(BlueprintCanvasView blueprintCanvasView, BoxF worldBox) {
        Intrinsics.checkNotNullParameter(worldBox, "worldBox");
        blueprintCanvasView.ensureWorldRectVisibleForEdit(worldBox);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$9(BlueprintCanvasView blueprintCanvasView, String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        blueprintCanvasView.refreshCardFull(actionId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$10(BlueprintCanvasView blueprintCanvasView, boolean z) {
        BlueprintView.tryShowFloatingToolBar(z);
        blueprintCanvasView.invalidate();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$11(BlueprintCanvasView blueprintCanvasView) {
        Runnable runnable = blueprintCanvasView.dirtyMutationListener;
        if (runnable != null) {
            runnable.run();
        }
        blueprintCanvasView.invalidate();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$12(BlueprintCanvasView blueprintCanvasView, String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        blueprintCanvasView.renderCache.invalidateCard(actionId);
        blueprintCanvasView.postInvalidateOnAnimation();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$13(BlueprintCanvasView blueprintCanvasView, String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        blueprintCanvasView.renderCache.invalidateCard(actionId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$14(BlueprintCanvasView blueprintCanvasView, BoxF boxF) {
        if (blueprintCanvasView.gestureMachine.getState() != BlueprintGestureMachine.State.RESIZE_MEMO || boxF == null) {
            if (boxF == null) {
                blueprintCanvasView.tileCache.invalidateAll(false);
            } else {
                blueprintCanvasView.tileCache.invalidateWorldRect(boxF);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$15(BlueprintCanvasView blueprintCanvasView) {
        Runnable runnable = blueprintCanvasView.historyChangedListener;
        if (runnable != null) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$16(BlueprintCanvasView blueprintCanvasView, CardNode card, PinNode pinNode, int i) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pinNode, "pinNode");
        if (blueprintCanvasView.editable && !card.action.isLocked()) {
            CanvasInlineEditor canvasInlineEditor = blueprintCanvasView.inlineEditor;
            if (canvasInlineEditor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                canvasInlineEditor = null;
            }
            if (!canvasInlineEditor.startEdit(card, pinNode, i)) {
                blueprintCanvasView.actionDispatcher.fallbackOpenInlinePopup(card, pinNode, i);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$18(BlueprintCanvasView blueprintCanvasView, CardNode card, Pin pin, Function0 afterAssign) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(afterAssign, "afterAssign");
        PinNode pinNode = card.pinNodeMap.get(pin.getId());
        if (pinNode != null) {
            NetLabelDialog.INSTANCE.showAssignDialog(blueprintCanvasView, blueprintCanvasView.scene, card, pinNode, new BlueprintCanvasView$$ExternalSyntheticLambda26(blueprintCanvasView, afterAssign));
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda$18$lambda$17(BlueprintCanvasView blueprintCanvasView, Function0 function0) {
        blueprintCanvasView.invalidate();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: top.bogey.touch_tool.ui.blueprint.canvas.BlueprintCanvasView$12, reason: invalid class name */
    /* JADX INFO: compiled from: BlueprintCanvasView.kt */
    @Metadata(d1 = {"\u0000a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"H\u0016J<\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\r2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J<\u0010)\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\r2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u001a\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0018\u0010,\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0018\u0010-\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0018\u0010.\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u00100\u001a\u00020\u0003H\u0016¨\u00061"}, d2 = {"top/bogey/touch_tool/ui/blueprint/canvas/BlueprintCanvasView$12", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$Callbacks;", "onScheduleLongPress", "", "delayMs", "", "runnable", "Ljava/lang/Runnable;", "onCancelLongPress", "onSchedulePinTapTimeout", "onCancelPinTapTimeout", "onPerformHaptic", "isLongPress", "", "onCheckEdgeScroll", "screenX", "", "screenY", "active", "onCardButtonClick", "card", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardNode;", "button", "Ltop/bogey/touch_tool/ui/blueprint/engine/CardButtonHit;", "onPinPickerClick", "pinNode", "Ltop/bogey/touch_tool/ui/blueprint/engine/PinNode;", "onPinWidgetClick", "onPinRemoveClick", "onPinCopyClick", "onPinNetFlagClick", "onPinNetAssignRequest", "onFocusLinkedCard", "pin", "Ltop/bogey/touch_tool/bean/pin/Pin;", "onShowActionSelector", "touchedPin", "isDragLink", "selectedLinks", "", "", "onDropPinToCacheBox", "hitCachePinAt", "Ltop/bogey/touch_tool/ui/blueprint/engine/BlueprintGestureMachine$CachePinPickup;", "isPointInCacheBoxArea", "hitMinimapAt", "dragMinimapTo", "onCardVisualDirty", "onInvalidate", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public final class AnonymousClass12 implements BlueprintGestureMachine.Callbacks {
        AnonymousClass12() {
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onScheduleLongPress(long delayMs, Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            onCancelLongPress();
            BlueprintCanvasView.this.pendingLongPress = runnable;
            BlueprintCanvasView.this.mainHandler.postDelayed(runnable, delayMs);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onCancelLongPress() {
            Runnable runnable = BlueprintCanvasView.this.pendingLongPress;
            if (runnable != null) {
                BlueprintCanvasView.this.mainHandler.removeCallbacks(runnable);
            }
            BlueprintCanvasView.this.pendingLongPress = null;
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onSchedulePinTapTimeout(long delayMs, Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            onCancelPinTapTimeout();
            BlueprintCanvasView.this.pendingPinTapTimeout = runnable;
            BlueprintCanvasView.this.mainHandler.postDelayed(runnable, delayMs);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onCancelPinTapTimeout() {
            Runnable runnable = BlueprintCanvasView.this.pendingPinTapTimeout;
            if (runnable != null) {
                BlueprintCanvasView.this.mainHandler.removeCallbacks(runnable);
            }
            BlueprintCanvasView.this.pendingPinTapTimeout = null;
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onPerformHaptic(boolean isLongPress) {
            BlueprintCanvasView.this.performHapticFeedback(isLongPress ? 0 : 6);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onCheckEdgeScroll(float screenX, float screenY, boolean active) {
            BlueprintCanvasView.this.edgeLastScreenX = screenX;
            BlueprintCanvasView.this.edgeLastScreenY = screenY;
            if (!active || BlueprintCanvasView.this.edgeScrollActive) {
                if (active || !BlueprintCanvasView.this.edgeScrollActive) {
                    return;
                }
                BlueprintCanvasView.this.stopEdgeScroll();
                return;
            }
            BlueprintCanvasView.this.edgeScrollActive = true;
            BlueprintCanvasView.this.choreographer.postFrameCallback(BlueprintCanvasView.this.edgeFrameCallback);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onCardButtonClick(CardNode card, CardButtonHit button) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(button, "button");
            BlueprintCanvasView.this.actionDispatcher.dispatchCardButton(card, button);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onRunBadgeClick(CardNode card) {
            Intrinsics.checkNotNullParameter(card, "card");
            BlueprintCanvasView.this.showRunResultDialog(card);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onPinPickerClick(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            BlueprintCanvasView.this.actionDispatcher.dispatchPinPicker(card, pinNode);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onPinWidgetClick(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            BlueprintCanvasView.this.actionDispatcher.dispatchPinWidget(card, pinNode, BlueprintCanvasView.this.gestureMachine.getCurrentWorldX());
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onPinRemoveClick(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            BlueprintCanvasView.this.actionDispatcher.dispatchPinRemove(card, pinNode);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onPinCopyClick(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            BlueprintCanvasView.this.actionDispatcher.dispatchPinCopy(card, pinNode);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onPinInsertClick(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            BlueprintCanvasView.this.actionDispatcher.dispatchPinInsert(card, pinNode);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onPinNetFlagClick(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            NetLabelDialog netLabelDialog = NetLabelDialog.INSTANCE;
            BlueprintCanvasView blueprintCanvasView = BlueprintCanvasView.this;
            netLabelDialog.showNetInspectorSheet(blueprintCanvasView, blueprintCanvasView.getScene(), card, pinNode, BlueprintCanvasView.this.editable, new BlueprintCanvasView$12$$ExternalSyntheticLambda0(BlueprintCanvasView.this), new BlueprintCanvasView$12$$ExternalSyntheticLambda1(BlueprintCanvasView.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onPinNetFlagClick$lambda$2(BlueprintCanvasView blueprintCanvasView, String targetActionId) {
            Intrinsics.checkNotNullParameter(targetActionId, "targetActionId");
            blueprintCanvasView.focusCard(targetActionId);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onPinNetFlagClick$lambda$3(BlueprintCanvasView blueprintCanvasView) {
            blueprintCanvasView.invalidate();
            return Unit.INSTANCE;
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onPinNetAssignRequest(CardNode card, PinNode pinNode) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(pinNode, "pinNode");
            if (BlueprintCanvasView.this.editable) {
                NetLabelDialog netLabelDialog = NetLabelDialog.INSTANCE;
                BlueprintCanvasView blueprintCanvasView = BlueprintCanvasView.this;
                netLabelDialog.showAssignDialog(blueprintCanvasView, blueprintCanvasView.getScene(), card, pinNode, new BlueprintCanvasView$12$$ExternalSyntheticLambda2(BlueprintCanvasView.this));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onPinNetAssignRequest$lambda$4(BlueprintCanvasView blueprintCanvasView) {
            blueprintCanvasView.invalidate();
            return Unit.INSTANCE;
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onFocusLinkedCard(Pin pin) {
            HashMap<String, PinNode> map;
            Intrinsics.checkNotNullParameter(pin, "pin");
            Task currentTask = BlueprintCanvasView.this.getScene().getCurrentTask();
            if (currentTask == null) {
                return;
            }
            if (!pin.hasDirectLinks() && pin.hasNetName()) {
                BlueprintCanvasView.this.getScene().activeNetName = pin.getNetName();
                BlueprintCanvasView.this.invalidate();
                List<Pin> netPeerPins = currentTask.getNetPeerPins(pin);
                if (netPeerPins.size() == 1) {
                    BlueprintCanvasView blueprintCanvasView = BlueprintCanvasView.this;
                    String ownerId = netPeerPins.get(0).getOwnerId();
                    Intrinsics.checkNotNullExpressionValue(ownerId, "getOwnerId(...)");
                    blueprintCanvasView.focusCard(ownerId);
                    return;
                }
                CardNode cardNode = BlueprintCanvasView.this.getScene().nodeMap.get(pin.getOwnerId());
                PinNode pinNode = (cardNode == null || (map = cardNode.pinNodeMap) == null) ? null : map.get(pin.getId());
                if (cardNode == null || pinNode == null) {
                    return;
                }
                onPinNetFlagClick(cardNode, pinNode);
                return;
            }
            Pin linkedPin = pin.getLinkedPin(currentTask);
            if (linkedPin == null) {
                return;
            }
            BlueprintCanvasView blueprintCanvasView2 = BlueprintCanvasView.this;
            String ownerId2 = linkedPin.getOwnerId();
            Intrinsics.checkNotNullExpressionValue(ownerId2, "getOwnerId(...)");
            blueprintCanvasView2.focusCard(ownerId2);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onShowActionSelector(PinNode touchedPin, boolean isDragLink, Map<String, String> selectedLinks, float screenX, float screenY) {
            Intrinsics.checkNotNullParameter(touchedPin, "touchedPin");
            Intrinsics.checkNotNullParameter(selectedLinks, "selectedLinks");
            BlueprintCanvasView.this.showActionSelectorForDroppedPin(touchedPin, isDragLink, selectedLinks, screenX, screenY);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public boolean onDropPinToCacheBox(PinNode touchedPin, boolean isDragLink, Map<String, String> selectedLinks, float screenX, float screenY) {
            Intrinsics.checkNotNullParameter(touchedPin, "touchedPin");
            Intrinsics.checkNotNullParameter(selectedLinks, "selectedLinks");
            ViewGroup viewGroup = BlueprintCanvasView.this.cacheBoxGroup;
            if (viewGroup == null) {
                return false;
            }
            CachedPinEntry cachedPinEntry = BlueprintCanvasView.this.pendingPickedCacheEntry;
            if (cachedPinEntry == null || cachedPinEntry.getPinNode().pin != touchedPin.pin) {
                BlueprintCanvasView.this.addCachedPinEntry(viewGroup, touchedPin, !isDragLink, selectedLinks);
                return true;
            }
            cachedPinEntry.getView().setAlpha(1.0f);
            return true;
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public BlueprintGestureMachine.CachePinPickup hitCachePinAt(float screenX, float screenY) {
            CachedPinEntry cachedPinEntry = BlueprintCanvasView.this.pendingPickedCacheEntry;
            if (cachedPinEntry == null) {
                return null;
            }
            return new BlueprintGestureMachine.CachePinPickup(cachedPinEntry.getPinNode(), cachedPinEntry.isDragPin(), cachedPinEntry.getSelectedLinks());
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public boolean isPointInCacheBoxArea(float screenX, float screenY) {
            return BlueprintCanvasView.this.isScreenPointInCacheArea(screenX, screenY);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public boolean hitMinimapAt(float screenX, float screenY) {
            return BlueprintCanvasView.this.minimapRenderer.hitTest(screenX, screenY);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void dragMinimapTo(float screenX, float screenY) {
            BlueprintCanvasView.this.minimapRenderer.panCameraToScreenPoint(screenX, screenY, BlueprintCanvasView.this.getWidth(), BlueprintCanvasView.this.getHeight(), BlueprintCanvasView.this.getCamera());
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onCardVisualDirty(CardNode card) {
            Intrinsics.checkNotNullParameter(card, "card");
            if (BlueprintCanvasView.this.tileCache.isExcluded(card.actionId)) {
                return;
            }
            BlueprintCanvasView.this.tileCache.invalidateCardAndEdges(BlueprintCanvasView.this.getScene(), card.actionId);
        }

        @Override // top.bogey.touch_tool.ui.blueprint.engine.BlueprintGestureMachine.Callbacks
        public void onInvalidate() {
            BlueprintCanvasView.this.postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.listenersRegistered) {
            TaskSaver.getInstance().addListener(this);
            VariableSaver.getInstance().addListener(this);
            this.listenersRegistered = true;
        }
        this.perfMonitor.attach(this, new BlueprintCanvasView$$ExternalSyntheticLambda35(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAttachedToWindow$lambda$19(BlueprintCanvasView blueprintCanvasView) {
        blueprintCanvasView.renderCache.clear();
        blueprintCanvasView.tileCache.clear();
        blueprintCanvasView.invalidate();
        return Unit.INSTANCE;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().removeListener(this.runBadgeListener);
        persistCurrentScale();
        this.perfMonitor.detach(this);
        CanvasInlineEditor canvasInlineEditor = this.inlineEditor;
        if (canvasInlineEditor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
            canvasInlineEditor = null;
        }
        canvasInlineEditor.commitAndClose(true);
        stopEdgeScroll();
        cancelIdlePrewarm();
        cancelPendingAssetInvalidations();
        cancelCameraAnimations();
        cancelHighlightAnimation();
        this.mainHandler.removeCallbacksAndMessages(null);
        if (this.listenersRegistered) {
            TaskSaver.getInstance().removeListener(this);
            VariableSaver.getInstance().removeListener(this);
            this.listenersRegistered = false;
        }
        this.minimapRenderer.release();
        this.bitmapCache.cancelPendingTasks();
        this.renderCache.clear();
        this.tileCache.clear();
        this.palette.releaseSpriteAtlas();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        CanvasInlineEditor canvasInlineEditor = this.inlineEditor;
        if (canvasInlineEditor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
            canvasInlineEditor = null;
        }
        canvasInlineEditor.commitAndClose(true);
        BlueprintThemePalette blueprintThemePalette = this.palette;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        blueprintThemePalette.refresh(context);
        this.renderCache.clear();
        this.tileCache.clear();
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.gestureMachine.setViewWidth(w);
        this.gestureMachine.setViewHeight(h);
        if (w <= 0 || h <= 0) {
            return;
        }
        String str = this.pendingFocusActionId;
        if (str != null) {
            this.pendingFocusActionId = null;
            post(new BlueprintCanvasView$$ExternalSyntheticLambda24(this, str));
        }
        if (this.pendingFitToScreen) {
            this.pendingFitToScreen = false;
            post(new BlueprintCanvasView$$ExternalSyntheticLambda25(this));
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        String strName;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        boolean zIsActivelyScaling = isActivelyScaling();
        long jNanoTime = System.nanoTime();
        canvas.drawColor(this.palette.colorSurface);
        this.renderer.draw(canvas, width, height, this.scene, this.camera, this.gestureMachine, false, zIsActivelyScaling, this.isFlinging);
        drawFocusHighlight(canvas);
        long jNanoTime2 = System.nanoTime();
        if (!this.perfMonitor.getConfig().hideMinimap) {
            this.minimapRenderer.draw(canvas, width, height, this.scene, this.camera, this.renderer.frameStats.tileMode);
            this.renderer.frameStats.minimapCacheHit = this.minimapRenderer.lastFrameCacheHit;
        }
        long jNanoTime3 = System.nanoTime();
        this.renderer.frameStats.minimapNs = jNanoTime3 - jNanoTime2;
        this.renderer.frameStats.totalDrawNs = jNanoTime3 - jNanoTime;
        UiFrameStats uiFrameStats = this.renderer.frameStats;
        if (this.isFlinging) {
            strName = "FLING";
        } else if (zIsActivelyScaling) {
            strName = "SCALE";
        } else {
            strName = this.gestureMachine.getState().name();
        }
        uiFrameStats.gestureState = strName;
        this.perfMonitor.recordUiFrame(this.renderer.frameStats);
        if (this.renderer.hasPendingVisibleTiles && !zIsActivelyScaling && isAttachedToWindow()) {
            postInvalidateOnAnimation();
        }
        if (this.renderer.hasUncachedVisibleCards && !this.prewarmActive && !this.isFlinging && !zIsActivelyScaling && this.gestureMachine.getState() == BlueprintGestureMachine.State.NONE) {
            scheduleIdlePrewarm(16L);
        }
        CanvasInlineEditor canvasInlineEditor = this.inlineEditor;
        CanvasInlineEditor canvasInlineEditor2 = null;
        if (canvasInlineEditor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
            canvasInlineEditor = null;
        }
        if (canvasInlineEditor.isEditing()) {
            CanvasInlineEditor canvasInlineEditor3 = this.inlineEditor;
            if (canvasInlineEditor3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
            } else {
                canvasInlineEditor2 = canvasInlineEditor3;
            }
            canvasInlineEditor2.syncOverlayBounds();
        }
    }

    final void drawFocusHighlight(Canvas canvas) {
        CardNode cardNode;
        String str = this.highlightActionId;
        if (str == null || this.highlightAlpha <= 0.01f || (cardNode = this.scene.nodeMap.get(str)) == null) {
            return;
        }
        this.highlightRectWorld.set(cardNode.worldRect);
        BoxF boxF = this.highlightRectWorld;
        float f = this.gridSize;
        boxF.inset((-f) * 0.55f, (-f) * 0.55f);
        canvas.save();
        canvas.translate(this.camera.tx, this.camera.ty);
        canvas.scale(this.camera.scale, this.camera.scale);
        this.palette.strokePaint.setColor(this.palette.colorPrimary);
        this.palette.strokePaint.setAlpha(RangesKt.coerceIn((int) (this.highlightAlpha * 255.0f), 0, 255));
        this.palette.strokePaint.setStrokeWidth(Math.max(this.gridSize * 0.45f, 3.0f / this.camera.scale));
        float f2 = this.gridSize * 1.1f;
        canvas.drawRoundRect(this.highlightRectWorld.left, this.highlightRectWorld.top, this.highlightRectWorld.right, this.highlightRectWorld.bottom, f2, f2, this.palette.strokePaint);
        this.palette.strokePaint.setAlpha(255);
        canvas.restore();
    }

    /** 点击运行结果角标：弹出该动作最近一次运行的详情（状态/耗时/输出值/失败截图）。 */
    public void showRunResultDialog(CardNode card) {
        top.bogey.touch_tool.bean.other.run.ActionRunResult result =
                top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().get(card.actionId);
        android.content.Context ctx = getContext();
        if (result == null) {
            android.widget.Toast.makeText(ctx, R.string.run_result_none, android.widget.Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder message = new StringBuilder();
        long beginTime = top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().getRunBeginTime(result.taskId);
        if (result.timestamp < beginTime) {
            message.append(ctx.getString(R.string.run_result_stale)).append("\n\n");
        }
        int statusRes;
        switch (result.status) {
            case top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_RUNNING -> statusRes = R.string.run_result_running;
            case top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_SUCCESS -> statusRes = R.string.run_result_success;
            case top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_UNACHIEVED -> statusRes = R.string.run_result_unachieved;
            default -> statusRes = R.string.run_result_failed;
        }
        message.append(ctx.getString(statusRes));
        if (result.status != top.bogey.touch_tool.bean.other.run.ActionRunResult.STATUS_RUNNING) {
            message.append(" · ").append(ctx.getString(R.string.run_result_duration)).append(" ")
                    .append(top.bogey.touch_tool.bean.other.run.ActionRunResult.formatDuration(result.duration));
        }
        if (!result.outputs.isEmpty()) {
            message.append("\n\n");
            for (String[] output : result.outputs) {
                message.append(output[0]).append(": ").append(output[1]).append("\n");
            }
        } else {
            message.append("\n\n").append(ctx.getString(R.string.run_result_no_output));
        }

        android.widget.LinearLayout layout = new android.widget.LinearLayout(ctx);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        int pad = (int) android.util.TypedValue.applyDimension(
                android.util.TypedValue.COMPLEX_UNIT_DIP, 20, ctx.getResources().getDisplayMetrics());
        layout.setPadding(pad, pad, pad, 0);

        android.widget.TextView messageView = new android.widget.TextView(ctx);
        messageView.setText(message.toString());
        messageView.setTextSize(13);
        layout.addView(messageView, new android.widget.LinearLayout.LayoutParams(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT, android.view.ViewGroup.LayoutParams.WRAP_CONTENT));

        // 失败截图缩略图
        if (result.screenshotPath != null && new java.io.File(result.screenshotPath).exists()) {
            android.widget.TextView shotHint = new android.widget.TextView(ctx);
            shotHint.setText(R.string.run_result_screenshot);
            shotHint.setTextSize(12);
            shotHint.setPadding(0, pad / 2, 0, 8);
            layout.addView(shotHint, new android.widget.LinearLayout.LayoutParams(
                    android.view.ViewGroup.LayoutParams.MATCH_PARENT, android.view.ViewGroup.LayoutParams.WRAP_CONTENT));

            android.widget.ImageView shotView = new android.widget.ImageView(ctx);
            shotView.setScaleType(android.widget.ImageView.ScaleType.FIT_CENTER);
            android.graphics.BitmapFactory.Options options = new android.graphics.BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            android.graphics.BitmapFactory.decodeFile(result.screenshotPath, options);
            options.inSampleSize = 1;
            while (options.outWidth / options.inSampleSize > 1024) options.inSampleSize *= 2;
            options.inJustDecodeBounds = false;
            android.graphics.Bitmap bitmap = android.graphics.BitmapFactory.decodeFile(result.screenshotPath, options);
            if (bitmap != null) shotView.setImageBitmap(bitmap);
            int imageHeight = (int) android.util.TypedValue.applyDimension(
                    android.util.TypedValue.COMPLEX_UNIT_DIP, 240, ctx.getResources().getDisplayMetrics());
            android.widget.LinearLayout.LayoutParams imageParams = new android.widget.LinearLayout.LayoutParams(
                    android.view.ViewGroup.LayoutParams.MATCH_PARENT, imageHeight);
            imageParams.topMargin = 8;
            layout.addView(shotView, imageParams);
        }

        new com.google.android.material.dialog.MaterialAlertDialogBuilder(ctx)
                .setTitle(card.action.getTitle())
                .setView(layout)
                .setPositiveButton(R.string.cancel, null)
                .show();
    }

    /* JADX WARN: Code duplicated, block: B:74:0x011f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0123  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        CanvasInlineEditor canvasInlineEditor;
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        CanvasInlineEditor canvasInlineEditor2 = null;
        if (actionMasked == 0) {
            CanvasInlineEditor canvasInlineEditor3 = this.inlineEditor;
            if (canvasInlineEditor3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                canvasInlineEditor3 = null;
            }
            boolean zIsEditing = canvasInlineEditor3.isEditing();
            this.hadInlineEditOnDown = zIsEditing;
            if (zIsEditing) {
                CanvasInlineEditor canvasInlineEditor4 = this.inlineEditor;
                if (canvasInlineEditor4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                    canvasInlineEditor4 = null;
                }
                canvasInlineEditor4.commitAndClose(false);
            }
            this.mainHandler.removeCallbacks(this.scaleSettleRunnable);
            cancelIdlePrewarm();
            cancelCameraAnimations();
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked == 5) {
            this.mainHandler.removeCallbacks(this.scaleSettleRunnable);
            cancelIdlePrewarm();
        }
        boolean zIsActivelyScaling = isActivelyScaling();
        this.scaleDetector.onTouchEvent(event);
        if (this.isScaling || zIsActivelyScaling) {
            if (this.hadInlineEditOnDown) {
                canvasInlineEditor = this.inlineEditor;
                if (canvasInlineEditor == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                } else {
                    canvasInlineEditor2 = canvasInlineEditor;
                }
                canvasInlineEditor2.commitAndClose(true);
                this.hadInlineEditOnDown = false;
            } else {
                CanvasInlineEditor canvasInlineEditor5 = this.inlineEditor;
                if (canvasInlineEditor5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                    canvasInlineEditor5 = null;
                }
                if (canvasInlineEditor5.isEditing()) {
                    canvasInlineEditor = this.inlineEditor;
                    if (canvasInlineEditor == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                    } else {
                        canvasInlineEditor2 = canvasInlineEditor;
                    }
                    canvasInlineEditor2.commitAndClose(true);
                    this.hadInlineEditOnDown = false;
                }
            }
            if (actionMasked == 6 && event.getPointerCount() <= 2) {
                int i = event.getActionIndex() == 0 ? 1 : 0;
                if (i < event.getPointerCount()) {
                    this.gestureMachine.onScaleEnd(event.getX(i), event.getY(i), true);
                } else {
                    this.gestureMachine.onScaleEnd(0.0f, 0.0f, false);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.isScaling = false;
                this.gestureMachine.onScaleEnd(event.getX(), event.getY(), false);
                this.mainHandler.removeCallbacks(this.scaleSettleRunnable);
                this.mainHandler.postDelayed(this.scaleSettleRunnable, 80L);
                scheduleIdlePrewarm(150L);
            }
            return true;
        }
        if (actionMasked == 1) {
            this.allowFlingThisGesture = this.gestureMachine.getState() == BlueprintGestureMachine.State.PAN;
            this.gestureDetector.onTouchEvent(event);
            this.gestureMachine.onUp(event.getX(), event.getY(), event.getEventTime());
            this.allowFlingThisGesture = false;
            if (this.hadInlineEditOnDown) {
                CanvasInlineEditor canvasInlineEditor6 = this.inlineEditor;
                if (canvasInlineEditor6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                    canvasInlineEditor6 = null;
                }
                if (!canvasInlineEditor6.isEditing()) {
                    CanvasInlineEditor canvasInlineEditor7 = this.inlineEditor;
                    if (canvasInlineEditor7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                    } else {
                        canvasInlineEditor2 = canvasInlineEditor7;
                    }
                    canvasInlineEditor2.hideSoftKeyboard();
                }
            }
            this.hadInlineEditOnDown = false;
            if (!this.isFlinging) {
                scheduleIdlePrewarm(150L);
            }
            return true;
        }
        if (actionMasked == 3) {
            this.gestureDetector.onTouchEvent(event);
            this.gestureMachine.onCancel();
            if (this.hadInlineEditOnDown) {
                CanvasInlineEditor canvasInlineEditor8 = this.inlineEditor;
                if (canvasInlineEditor8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                    canvasInlineEditor8 = null;
                }
                if (!canvasInlineEditor8.isEditing()) {
                    CanvasInlineEditor canvasInlineEditor9 = this.inlineEditor;
                    if (canvasInlineEditor9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                    } else {
                        canvasInlineEditor2 = canvasInlineEditor9;
                    }
                    canvasInlineEditor2.hideSoftKeyboard();
                }
            }
            this.hadInlineEditOnDown = false;
            return true;
        }
        this.gestureDetector.onTouchEvent(event);
        if (actionMasked == 0) {
            this.gestureMachine.onDown(event.getX(), event.getY(), event.getEventTime());
        } else if (actionMasked == 2) {
            this.gestureMachine.onMove(event.getX(), event.getY());
        }
        return true;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public View asView() {
        return this;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void setTask(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        top.bogey.touch_tool.utils.DevDiag.mark("canvas.setTask " + task.getTitle());
        CanvasInlineEditor canvasInlineEditor = this.inlineEditor;
        if (canvasInlineEditor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
            canvasInlineEditor = null;
        }
        canvasInlineEditor.commitAndClose(true);
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask != null && this.loaded) {
            HashMap<Task, TaskEditLayoutInfo> map = this.layoutInfoMap;
            TaskEditLayoutInfo taskEditLayoutInfo = map.get(currentTask);
            if (taskEditLayoutInfo == null) {
                taskEditLayoutInfo = new TaskEditLayoutInfo(0.0f, 0.0f, 0.0f, 7, null);
                map.put(currentTask, taskEditLayoutInfo);
            }
            TaskEditLayoutInfo taskEditLayoutInfo2 = taskEditLayoutInfo;
            taskEditLayoutInfo2.setScale(this.camera.scale);
            taskEditLayoutInfo2.setTx(this.camera.tx);
            taskEditLayoutInfo2.setTy(this.camera.ty);
            persistCurrentScale();
        }
        cancelIdlePrewarm();
        cancelPendingAssetInvalidations();
        cancelCameraAnimations();
        cancelHighlightAnimation();
        this.mainHandler.removeCallbacks(this.scaleSettleRunnable);
        stopEdgeScroll();
        this.gestureMachine.onCancel();
        clearCachedPins();
        this.bitmapCache.cancelPendingTasks();
        long jNanoTime = System.nanoTime();
        top.bogey.touch_tool.utils.DevDiag.mark("scene.loadTask " + task.getTitle());
        this.scene.loadTask(task, true);
        double dNanoTime = (System.nanoTime() - jNanoTime) / 1000000.0d;
        int matched = 0;
        for (String sceneActionId : this.scene.nodeMap.keySet()) {
            if (top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().get(sceneActionId) != null) matched++;
        }
        top.bogey.touch_tool.utils.DevDiag.log("run", "results=" + top.bogey.touch_tool.bean.other.run.RunResultSaver.getInstance().size()
                + " sceneCards=" + this.scene.nodeMap.size() + " matched=" + matched);
        top.bogey.touch_tool.utils.DevDiag.log("canvas", "loaded cards=" + (this.scene.regularNodes.size() + this.scene.memoNodes.size()) + " ms=" + String.format(java.util.Locale.US, "%.1f", dNanoTime));
        BlueprintPerfMonitor blueprintPerfMonitor = this.perfMonitor;
        String title = task.getTitle();
        if (title == null) {
            title = "";
        }
        blueprintPerfMonitor.logTaskLoad(title, this.scene.regularNodes.size() + this.scene.memoNodes.size(), this.scene.getEdgeCache().edges.size(), dNanoTime);
        this.renderCache.clear();
        this.tileCache.clear();
        this.deferredAssetInvalidations.clear();
        TaskEditLayoutInfo taskEditLayoutInfo3 = this.layoutInfoMap.get(task);
        if (taskEditLayoutInfo3 != null) {
            this.camera.set(taskEditLayoutInfo3.getTx(), taskEditLayoutInfo3.getTy(), taskEditLayoutInfo3.getScale());
        } else {
            Camera2D.Companion companion = Camera2D.INSTANCE;
            Float f = SettingSaver.BLUEPRINT_LAST_SCALE.get();
            Intrinsics.checkNotNullExpressionValue(f, "get(...)");
            float fSanitizeSavedScale = companion.sanitizeSavedScale(f.floatValue());
            Camera2D camera2D = this.camera;
            float f2 = this.gridSize;
            camera2D.set(f2 * 5.0f, f2 * 5.0f, fSanitizeSavedScale);
        }
        this.loaded = true;
        Runnable runnable = this.historyChangedListener;
        if (runnable != null) {
            runnable.run();
        }
        invalidate();
        scheduleIdlePrewarm(200L);
        top.bogey.touch_tool.utils.DevDiag.capture(this, "task-" + task.getTitle());
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public Task getTask() {
        return this.scene.getCurrentTask();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public float getScale() {
        return this.camera.scale;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void setEditable(boolean editable) {
        if (!editable) {
            CanvasInlineEditor canvasInlineEditor = this.inlineEditor;
            if (canvasInlineEditor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
                canvasInlineEditor = null;
            }
            canvasInlineEditor.commitAndClose(true);
        }
        this.editable = editable;
        this.gestureMachine.setEditable(editable);
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    /* JADX INFO: renamed from: isLoaded, reason: from getter */
    public boolean getLoaded() {
        return this.loaded;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public boolean addNewAction(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        CardNode cardNodeAddAction = this.scene.addAction(action, true);
        if (cardNodeAddAction == null) {
            return false;
        }
        this.scene.bringToFront(cardNodeAddAction);
        invalidate();
        return true;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void initActionPos(Action action) {
        BoxF boxF;
        BoxF boxF2;
        Intrinsics.checkNotNullParameter(action, "action");
        CardNode cardNode = this.scene.nodeMap.get(action.getId());
        action.setPos(MathKt.roundToInt((this.camera.screenToWorldX((getWidth() > 0 ? getWidth() : 1080.0f) * 0.5f) - (((cardNode == null || (boxF2 = cardNode.worldRect) == null) ? this.gridSize * 10.0f : boxF2.getWidth()) * 0.5f)) / this.gridSize), MathKt.roundToInt((this.camera.screenToWorldY((getHeight() > 0 ? getHeight() : 1920.0f) * 0.5f) - (((cardNode == null || (boxF = cardNode.worldRect) == null) ? this.gridSize * 6.0f : boxF.getHeight()) * 0.5f)) / this.gridSize));
        BlueprintScene blueprintScene = this.scene;
        String id = action.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        blueprintScene.syncCardPositionFromAction(id);
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void removeSelectedCards() {
        List<Action> selectedActions = this.scene.getSelectedActions();
        if (selectedActions.isEmpty()) {
            return;
        }
        List<Action> list = selectedActions;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<Action> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Action) it.next()).getId());
        }
        ArrayList<String> arrayList2 = arrayList;
        if (this.scene.removeActions(arrayList2, true)) {
            for (String str : arrayList2) {
                CardRenderCache cardRenderCache = this.renderCache;
                Intrinsics.checkNotNull(str);
                cardRenderCache.invalidateCard(str);
            }
            invalidate();
        }
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void focusCard(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        CardNode cardNode = this.scene.nodeMap.get(actionId);
        if (cardNode == null) {
            return;
        }
        if (getWidth() <= 0 || getHeight() <= 0) {
            this.pendingFocusActionId = actionId;
        } else {
            animateCameraToTarget(260L, new BlueprintCanvasView$$ExternalSyntheticLambda36(this, cardNode, RangesKt.coerceAtMost(Math.max(this.camera.scale, 1.0f), 1.35f)));
            startFocusHighlight(actionId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit focusCard$lambda$25(BlueprintCanvasView blueprintCanvasView, CardNode cardNode, float f) {
        blueprintCanvasView.camera.computeFocusTarget(cardNode.worldRect, blueprintCanvasView.getWidth(), blueprintCanvasView.getHeight(), f, blueprintCanvasView.animTargetCamera);
        return Unit.INSTANCE;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void addSelectedCard(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BlueprintScene blueprintScene = this.scene;
        String id = action.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        blueprintScene.addSelected(id);
        CardNode cardNode = this.scene.nodeMap.get(action.getId());
        if (cardNode != null) {
            this.scene.bringToFront(cardNode);
        }
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void cleanSelectedCards() {
        this.scene.clearSelection();
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public List<Action> getSelectedActions() {
        return this.scene.getSelectedActions();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public List<Action> getSelectedActionsCopy() {
        return this.scene.getSelectedActionsCopy();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void refreshPinView() {
        for (CardNode cardNode : this.scene.nodeMap.values()) {
            Intrinsics.checkNotNullExpressionValue(cardNode, "next(...)");
            cardNode.renderVersion++;
        }
        this.renderCache.clear();
        this.tileCache.clear();
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void refreshCardLockState(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        CardNode cardNode = this.scene.nodeMap.get(action.getId());
        if (cardNode == null) {
            return;
        }
        boolean zIsLocked = action.isLocked();
        cardNode.locked = zIsLocked;
        int size = cardNode.buttons.size();
        for (int i = 0; i < size; i++) {
            CardButtonHit cardButtonHit = cardNode.buttons.get(i);
            Intrinsics.checkNotNullExpressionValue(cardButtonHit, "get(...)");
            CardButtonHit cardButtonHit2 = cardButtonHit;
            if (cardButtonHit2.kind == CardButtonKind.LOCK) {
                cardButtonHit2.active = zIsLocked;
            }
        }
        cardNode.renderVersion++;
        this.renderCache.invalidateCard(cardNode.actionId);
        this.tileCache.invalidateCardBounds(this.scene, cardNode.actionId);
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void setSelectedCardsLocked(boolean locked) {
        List<Action> selectedActions = this.scene.getSelectedActions();
        if (selectedActions.isEmpty()) {
            return;
        }
        this.scene.toggleCardsLock(selectedActions, locked);
        for (Action action : selectedActions) {
            CardRenderCache cardRenderCache = this.renderCache;
            String id = action.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            cardRenderCache.invalidateCard(id);
        }
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void syncCards() {
        this.scene.syncSyncActions();
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void checkCards() {
        this.scene.checkAllCards();
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void initCacheBoxArea(View areaView, ViewGroup cacheBox) {
        Intrinsics.checkNotNullParameter(areaView, "areaView");
        Intrinsics.checkNotNullParameter(cacheBox, "cacheBox");
        this.cacheAreaView = areaView;
        this.cacheBoxGroup = cacheBox;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public Bitmap takeTaskCapture() {
        if (!this.scene.computeAllCardsBounds(this.allBoundsTmp)) {
            return null;
        }
        float f = this.gridSize * 4.0f;
        float f2 = this.allBoundsTmp.left - f;
        float f3 = this.allBoundsTmp.top - f;
        float f4 = f * 2.0f;
        float fMax = Math.max(this.gridSize * 8.0f, this.allBoundsTmp.getWidth() + f4);
        float fMax2 = Math.max(this.gridSize * 8.0f, this.allBoundsTmp.getHeight() + f4);
        float fMin = Math.min(1.0f, Math.min(4096.0f / fMax, 4096.0f / fMax2));
        int iMax = Math.max(1, MathKt.roundToInt(fMax * fMin));
        int iMax2 = Math.max(1, MathKt.roundToInt(fMax2 * fMin));
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(this.palette.colorSurface);
            this.renderer.draw(canvas, iMax, iMax2, this.scene, new Camera2D((-f2) * fMin, (-f3) * fMin, fMin), null, (384 & 64) != 0 ? false : true, (384 & 128) != 0 ? false : false, (384 & 256) != 0 ? false : false);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            AppLog.e(th);
            return null;
        }
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void takeTaskCaptureAsync(ResultCallback<Bitmap> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        post(new BlueprintCanvasView$$ExternalSyntheticLambda27(callback, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void takeTaskCaptureAsync$lambda$27(ResultCallback resultCallback, BlueprintCanvasView blueprintCanvasView) {
        resultCallback.onResult(blueprintCanvasView.takeTaskCapture());
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public CardLayoutHelper.CardSizeProvider createCardSizeProvider() {
        return this.scene;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public Map<String, Long> captureActionPositions() {
        return this.scene.captureCardPositions();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void onActionsArranged() {
        this.scene.syncPositionsFromActions();
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void onActionsArranged(Map<String, Long> beforePositions) {
        this.scene.commitArrangedPositions(beforePositions);
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void fitToScreen() {
        if (this.scene.computeAllCardsBounds(this.allBoundsTmp)) {
            if (getWidth() <= 0 || getHeight() <= 0) {
                this.pendingFitToScreen = true;
            } else {
                animateCameraToTarget(260L, new BlueprintCanvasView$$ExternalSyntheticLambda20(this, DisplayUtil.dp2px(getContext(), 48.0f)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fitToScreen$lambda$28(BlueprintCanvasView blueprintCanvasView, float f) {
        blueprintCanvasView.camera.computeFitTarget(blueprintCanvasView.allBoundsTmp, blueprintCanvasView.getWidth(), blueprintCanvasView.getHeight(), f, blueprintCanvasView.animTargetCamera);
        return Unit.INSTANCE;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public boolean undo() {
        boolean zUndo = this.scene.getCommandStack().undo(this.scene);
        if (zUndo) {
            invalidate();
        }
        return zUndo;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public boolean redo() {
        boolean zRedo = this.scene.getCommandStack().redo(this.scene);
        if (zRedo) {
            invalidate();
        }
        return zRedo;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public boolean canUndo() {
        return this.scene.getCommandStack().canUndo();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public boolean canRedo() {
        return this.scene.getCommandStack().canRedo();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void setHistoryChangedListener(Runnable listener) {
        this.historyChangedListener = listener;
        if (listener != null) {
            listener.run();
        }
    }

    public final void markSelfSaveTriggered() {
        this.lastSelfSaveMs = SystemClock.uptimeMillis();
    }

    public final void setDirtyMutationListener(Runnable listener) {
        this.dirtyMutationListener = listener;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void setMinimapVisible(boolean visible) {
        this.minimapRenderer.setVisible(visible);
        invalidate();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public boolean isMinimapVisible() {
        return this.minimapRenderer.getVisible();
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void setTileCacheEnabled(boolean enabled) {
        boolean z = !enabled;
        if (this.perfMonitor.getConfig().disableTileCache != z) {
            this.perfMonitor.getConfig().disableTileCache = z;
            this.tileCache.clear();
            invalidate();
        }
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public boolean isTileCacheEnabled() {
        return !this.perfMonitor.getConfig().disableTileCache;
    }

    @Override // top.bogey.touch_tool.ui.blueprint.IBlueprintCanvas
    public void destroyCanvas() {
        persistCurrentScale();
        this.perfMonitor.detach(this);
        CanvasInlineEditor canvasInlineEditor = this.inlineEditor;
        if (canvasInlineEditor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inlineEditor");
            canvasInlineEditor = null;
        }
        canvasInlineEditor.commitAndClose(true);
        stopEdgeScroll();
        cancelIdlePrewarm();
        cancelPendingAssetInvalidations();
        cancelCameraAnimations();
        cancelHighlightAnimation();
        this.mainHandler.removeCallbacksAndMessages(null);
        if (this.listenersRegistered) {
            TaskSaver.getInstance().removeListener(this);
            VariableSaver.getInstance().removeListener(this);
            this.listenersRegistered = false;
        }
        this.deferredAssetInvalidations.clear();
        clearCachedPins();
        this.minimapRenderer.release();
        this.renderCache.clear();
        this.tileCache.clear();
        this.bitmapCache.dispose();
        this.scene.dispose();
        this.loaded = false;
    }

    @Override // top.bogey.touch_tool.bean.save.task.TaskSaveListener
    public void onCreate(Task task) {
        if (this.loaded) {
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                this.mainHandler.post(new BlueprintCanvasView$$ExternalSyntheticLambda19(this, task));
            } else {
                this.scene.syncSyncActions();
                postInvalidateOnAnimation();
            }
        }
    }

    @Override // top.bogey.touch_tool.bean.save.task.TaskSaveListener
    public void onUpdate(Task task) {
        if (!this.loaded || task == null) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.mainHandler.post(new BlueprintCanvasView$$ExternalSyntheticLambda21(this, task));
            return;
        }
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null) {
            return;
        }
        if (Intrinsics.areEqual(task, currentTask)) {
            if (hasExternalActionMembershipChange(task)) {
                this.scene.loadTask(task, false);
                this.renderCache.clear();
                this.tileCache.clear();
                postInvalidateOnAnimation();
                return;
            }
            if (SystemClock.uptimeMillis() - this.lastSelfSaveMs >= BlueprintGestureMachine.DELETE_CONFIRM_MS) {
                this.scene.syncSyncActions();
                postInvalidateOnAnimation();
                return;
            }
            return;
        }
        this.scene.syncSyncActions();
        postInvalidateOnAnimation();
    }

    @Override // top.bogey.touch_tool.bean.save.task.TaskSaveListener
    public void onRemove(Task task) {
        if (task == null) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.mainHandler.post(new BlueprintCanvasView$$ExternalSyntheticLambda0(this, task));
            return;
        }
        this.layoutInfoMap.remove(task);
        if (this.loaded) {
            this.scene.syncSyncActions();
            postInvalidateOnAnimation();
        }
    }

    @Override // top.bogey.touch_tool.bean.save.variable.VariableSaveListener
    public void onCreate(Variable var) {
        onVariableChanged();
    }

    @Override // top.bogey.touch_tool.bean.save.variable.VariableSaveListener
    public void onUpdate(Variable var) {
        onVariableChanged();
    }

    @Override // top.bogey.touch_tool.bean.save.variable.VariableSaveListener
    public void onRemove(Variable var) {
        onVariableChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onVariableChanged() {
        if (this.loaded) {
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                this.mainHandler.post(new BlueprintCanvasView$$ExternalSyntheticLambda28(this));
            } else {
                this.scene.syncSyncActions();
                postInvalidateOnAnimation();
            }
        }
    }

    final boolean hasExternalActionMembershipChange(Task task) {
        List<Action> actions = task.getActions();
        if (actions.size() != this.scene.nodeMap.size()) {
            return true;
        }
        int size = actions.size();
        for (int i = 0; i < size; i++) {
            Action action = actions.get(i);
            if (action != null && !this.scene.nodeMap.containsKey(action.getId())) {
                return true;
            }
        }
        return false;
    }

    final void refreshCardFull(String actionId) {
        if (actionId.length() == 0) {
            return;
        }
        CardNode cardNode = this.scene.nodeMap.get(actionId);
        if ((cardNode != null ? cardNode.action : null) instanceof InputConfigAction) {
            this.scene.syncSyncActions();
        }
        this.scene.refreshCard(actionId, true);
        this.scene.getEdgeCache().syncCardTopology(this.scene, actionId);
        this.renderCache.invalidateCard(actionId);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showActionSelectorForDroppedPin(PinNode touchedPin, boolean isDragLink, Map<String, String> selectedLinks, float screenX, float screenY) {
        Pin pin;
        Task currentTask = this.scene.getCurrentTask();
        if (currentTask == null) {
            return;
        }
        Pin pin2 = touchedPin.pin;
        PinBase value = pin2.getValue();
        if (isDragLink) {
            pin = new Pin(value, 0, !pin2.isOut());
        } else {
            pin = new Pin(value, 0, pin2.isOut());
        }
        Pin pin3 = pin;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        SelectActionByPinDialog selectActionByPinDialog = new SelectActionByPinDialog(getContext(), currentTask, pin3, new BlueprintCanvasView$$ExternalSyntheticLambda31(booleanRef, this, screenX, screenY, currentTask, pin3, isDragLink, pin2, selectedLinks));
        selectActionByPinDialog.setOnDismissListener(new BlueprintCanvasView$$ExternalSyntheticLambda32(booleanRef, isDragLink, selectedLinks, this, pin2));
        selectActionByPinDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActionSelectorForDroppedPin$lambda$34(Ref.BooleanRef booleanRef, boolean z, Map map, BlueprintCanvasView blueprintCanvasView, Pin pin, PinNode pinNode) {
        HashMap<String, PinNode> map2;
        PinNode pinNode2;
        booleanRef.element = true;
        if (z && !map.isEmpty()) {
            blueprintCanvasView.scene.restoreDetachedLinksSilent(pin, map);
        }
        CardNode cardNode = blueprintCanvasView.scene.nodeMap.get(pin.getOwnerId());
        PinNode pinNode3 = (cardNode == null || (map2 = cardNode.pinNodeMap) == null || (pinNode2 = map2.get(pin.getId())) == null) ? pinNode : pinNode2;
        if (cardNode != null) {
            NetLabelDialog.INSTANCE.showAssignDialog(blueprintCanvasView, blueprintCanvasView.scene, cardNode, pinNode3, new BlueprintCanvasView$$ExternalSyntheticLambda1(blueprintCanvasView));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showActionSelectorForDroppedPin$lambda$34$lambda$33(BlueprintCanvasView blueprintCanvasView) {
        blueprintCanvasView.invalidate();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showActionSelectorForDroppedPin$lambda$35(Ref.BooleanRef booleanRef, BlueprintCanvasView blueprintCanvasView, float f, float f2, Task task, Pin pin, boolean z, Pin pin2, Map map, Action action) {
        if (action == null) {
            return;
        }
        booleanRef.element = true;
        action.setPos(MathKt.roundToInt(blueprintCanvasView.camera.screenToWorldX(f) / blueprintCanvasView.gridSize), MathKt.roundToInt(blueprintCanvasView.camera.screenToWorldY(f2) / blueprintCanvasView.gridSize));
        if (action instanceof SyncAction) {
            ((SyncAction) action).sync(task);
        }
        CardNode cardNodeAddAction = blueprintCanvasView.scene.addAction(action, true);
        Pin pinFindConnectToAblePin = action.findConnectToAblePin(pin);
        if (pinFindConnectToAblePin != null) {
            if (!z) {
                blueprintCanvasView.scene.connectPinsWithUndo(pin2, pinFindConnectToAblePin);
            } else if (!map.isEmpty()) {
                blueprintCanvasView.scene.connectLinksMapWithUndo(pinFindConnectToAblePin, map);
            }
        } else if (z && !map.isEmpty()) {
            blueprintCanvasView.scene.restoreDetachedLinksSilent(pin2, map);
        }
        if (cardNodeAddAction != null) {
            blueprintCanvasView.scene.refreshCard(cardNodeAddAction.actionId, true);
            blueprintCanvasView.scene.bringToFront(cardNodeAddAction);
        }
        blueprintCanvasView.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActionSelectorForDroppedPin$lambda$36(Ref.BooleanRef booleanRef, boolean z, Map map, BlueprintCanvasView blueprintCanvasView, Pin pin, DialogInterface dialogInterface) {
        if (booleanRef.element || !z || map.isEmpty()) {
            return;
        }
        blueprintCanvasView.scene.restoreDetachedLinksSilent(pin, map);
        blueprintCanvasView.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addCachedPinEntry(ViewGroup cacheBox, PinNode pinNode, boolean isDragPin, Map<String, String> selectedLinks) {
        if (this.cachedEntries.size() >= 4) {
            return;
        }
        PinCachedView pinCachedView = new PinCachedView(getContext(), pinNode.pin);
        PinCachedView pinCachedView2 = pinCachedView;
        DisplayUtil.setViewHeight(pinCachedView2, (int) DisplayUtil.dp2px(getContext(), 102.0f));
        CachedPinEntry cachedPinEntry = new CachedPinEntry(pinCachedView, pinNode, isDragPin, new HashMap(selectedLinks));
        this.cachedEntries.add(cachedPinEntry);
        cacheBox.addView(pinCachedView2);
        pinCachedView.setOnTouchListener(new BlueprintCanvasView$$ExternalSyntheticLambda11(this, new Ref.FloatRef(), new Ref.FloatRef(), new Ref.BooleanRef(), cachedPinEntry));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addCachedPinEntry$lambda$37(BlueprintCanvasView blueprintCanvasView, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.BooleanRef booleanRef, CachedPinEntry cachedPinEntry, View view, MotionEvent motionEvent) {
        if (!blueprintCanvasView.editable) {
            return false;
        }
        blueprintCanvasView.getLocationOnScreen(blueprintCanvasView.viewLocTmp);
        float rawX = motionEvent.getRawX() - blueprintCanvasView.viewLocTmp[0];
        float rawY = motionEvent.getRawY() - blueprintCanvasView.viewLocTmp[1];
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            floatRef.element = motionEvent.getRawX();
            floatRef2.element = motionEvent.getRawY();
            booleanRef.element = false;
            blueprintCanvasView.pendingPickedCacheEntry = cachedPinEntry;
        } else if (actionMasked == 1) {
            if (booleanRef.element) {
                boolean zIsScreenPointInCacheArea = blueprintCanvasView.isScreenPointInCacheArea(rawX, rawY);
                blueprintCanvasView.gestureMachine.onUp(rawX, rawY, motionEvent.getEventTime());
                if (zIsScreenPointInCacheArea) {
                    view.setAlpha(1.0f);
                } else {
                    blueprintCanvasView.removeCachedPinEntry(cachedPinEntry);
                }
            } else if (blueprintCanvasView.scene.nodeMap.containsKey(cachedPinEntry.getPinNode().pin.getOwnerId())) {
                String ownerId = cachedPinEntry.getPinNode().pin.getOwnerId();
                Intrinsics.checkNotNullExpressionValue(ownerId, "getOwnerId(...)");
                blueprintCanvasView.focusCard(ownerId);
            } else {
                blueprintCanvasView.removeCachedPinEntry(cachedPinEntry);
            }
            blueprintCanvasView.pendingPickedCacheEntry = null;
            blueprintCanvasView.draggingFromCache = false;
        } else if (actionMasked == 2) {
            if (!booleanRef.element && (Math.abs(motionEvent.getRawX() - floatRef.element) > blueprintCanvasView.touchSlopPx || Math.abs(motionEvent.getRawY() - floatRef2.element) > blueprintCanvasView.touchSlopPx)) {
                booleanRef.element = true;
                blueprintCanvasView.draggingFromCache = true;
                view.setAlpha(0.35f);
                blueprintCanvasView.gestureMachine.onDown(rawX, rawY, motionEvent.getEventTime());
            }
            if (booleanRef.element) {
                blueprintCanvasView.gestureMachine.onMove(rawX, rawY);
            }
        } else {
            if (actionMasked != 3) {
                return false;
            }
            if (booleanRef.element) {
                blueprintCanvasView.gestureMachine.onCancel();
            }
            view.setAlpha(1.0f);
            blueprintCanvasView.pendingPickedCacheEntry = null;
            blueprintCanvasView.draggingFromCache = false;
        }
        return true;
    }

    final void removeCachedPinEntry(CachedPinEntry entry) {
        this.cachedEntries.remove(entry);
        ViewGroup viewGroup = this.cacheBoxGroup;
        if (viewGroup != null) {
            viewGroup.removeView(entry.getView());
        }
    }

    final void clearCachedPins() {
        this.cachedEntries.clear();
        ViewGroup viewGroup = this.cacheBoxGroup;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.pendingPickedCacheEntry = null;
        this.draggingFromCache = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isScreenPointInCacheArea(float canvasLocalX, float canvasLocalY) {
        View view = this.cacheAreaView;
        if (view != null && view.getVisibility() == 0 && view.getWidth() > 0 && view.getHeight() > 0) {
            getLocationOnScreen(this.viewLocTmp);
            view.getLocationOnScreen(this.childLocTmp);
            int[] iArr = this.childLocTmp;
            int i = iArr[0];
            int[] iArr2 = this.viewLocTmp;
            float f = i - iArr2[0];
            float f2 = iArr[1] - iArr2[1];
            float width = view.getWidth() + f;
            float height = view.getHeight() + f2;
            if (f <= canvasLocalX && canvasLocalX <= width && f2 <= canvasLocalY && canvasLocalY <= height) {
                return true;
            }
        }
        ViewGroup viewGroup = this.cacheBoxGroup;
        if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0) {
            getLocationOnScreen(this.viewLocTmp);
            viewGroup.getLocationOnScreen(this.childLocTmp);
            int[] iArr3 = this.childLocTmp;
            int i2 = iArr3[0];
            int[] iArr4 = this.viewLocTmp;
            float f3 = i2 - iArr4[0];
            float f4 = iArr3[1] - iArr4[1];
            float width2 = viewGroup.getWidth() + f3;
            float height2 = viewGroup.getHeight() + f4;
            if (f3 <= canvasLocalX && canvasLocalX <= width2 && f4 <= canvasLocalY && canvasLocalY <= height2) {
                return true;
            }
        }
        return false;
    }

    final void ensureWorldRectVisibleForEdit(BoxF worldBox) {
        float fCoerceIn;
        if (getWidth() <= 0 || getHeight() <= 0 || worldBox.isEmpty()) {
            return;
        }
        if (this.camera.scale < 0.85f) {
            fCoerceIn = RangesKt.coerceIn(1.0f, 0.15f, 2.5f);
        } else {
            fCoerceIn = this.camera.scale;
        }
        float f = fCoerceIn;
        float fWorldToScreenX = this.camera.worldToScreenX(worldBox.left);
        float fWorldToScreenY = this.camera.worldToScreenY(worldBox.top);
        float fWorldToScreenX2 = this.camera.worldToScreenX(worldBox.right);
        float fWorldToScreenY2 = this.camera.worldToScreenY(worldBox.bottom);
        float fDp2px = DisplayUtil.dp2px(getContext(), 16.0f);
        float statusBarHeight = DisplayUtil.getStatusBarHeight(getContext()) + DisplayUtil.dp2px(getContext(), 56.0f);
        float height = getHeight() * 0.46f;
        if (f != this.camera.scale || fWorldToScreenX < fDp2px || fWorldToScreenX2 > getWidth() - fDp2px || fWorldToScreenY < statusBarHeight || fWorldToScreenY2 > height) {
            animateCameraToTarget(180L, new BlueprintCanvasView$$ExternalSyntheticLambda23(this, f, worldBox, fDp2px, statusBarHeight, height));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0061  */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    public static final Unit ensureWorldRectVisibleForEdit$lambda$38(BlueprintCanvasView blueprintCanvasView, float f, BoxF boxF, float f2, float f3, float f4) {
        float centerX;
        float f5 = 0.0f;
        float f6;
        float f7;
        float fCoerceIn;
        float centerY;
        blueprintCanvasView.animTargetCamera.scale = f;
        if (boxF.getWidth() * f > blueprintCanvasView.getWidth() - (2.0f * f2)) {
            centerX = boxF.left;
        } else {
            if (f != blueprintCanvasView.camera.scale || (boxF.left * f) + blueprintCanvasView.camera.tx < f2 || (boxF.right * f) + blueprintCanvasView.camera.tx > blueprintCanvasView.getWidth() - f2) {
                f2 = blueprintCanvasView.getWidth() * 0.5f;
                centerX = boxF.getCenterX();
            } else {
                f5 = blueprintCanvasView.camera.tx;
            }
            float height = boxF.getHeight() * f * 0.5f;
            f6 = f3 + height;
            f7 = f4 - height;
            if (f6 <= f7) {
                fCoerceIn = RangesKt.coerceIn(blueprintCanvasView.getHeight() * 0.34f, f6, f7);
            } else {
                fCoerceIn = (f3 + f4) * 0.5f;
            }
            float f8 = (boxF.top * f) + blueprintCanvasView.camera.ty;
            float f9 = (boxF.bottom * f) + blueprintCanvasView.camera.ty;
            if (f == blueprintCanvasView.camera.scale || f8 < f3 || f9 > f4) {
                centerY = fCoerceIn - (boxF.getCenterY() * f);
            } else {
                centerY = blueprintCanvasView.camera.ty;
            }
            blueprintCanvasView.animTargetCamera.tx = f5;
            blueprintCanvasView.animTargetCamera.ty = centerY;
            return Unit.INSTANCE;
        }
        f5 = f2 - (centerX * f);
        float height2 = boxF.getHeight() * f * 0.5f;
        f6 = f3 + height2;
        f7 = f4 - height2;
        if (f6 <= f7) {
            fCoerceIn = RangesKt.coerceIn(blueprintCanvasView.getHeight() * 0.34f, f6, f7);
        } else {
            fCoerceIn = (f3 + f4) * 0.5f;
        }
        float f10 = (boxF.top * f) + blueprintCanvasView.camera.ty;
        float f11 = (boxF.bottom * f) + blueprintCanvasView.camera.ty;
        if (f == blueprintCanvasView.camera.scale) {
            centerY = fCoerceIn - (boxF.getCenterY() * f);
        } else {
            centerY = fCoerceIn - (boxF.getCenterY() * f);
        }
        blueprintCanvasView.animTargetCamera.tx = f5;
        blueprintCanvasView.animTargetCamera.ty = centerY;
        return Unit.INSTANCE;
    }

    final void animateCameraToTarget(long durationMs, Function0<Unit> computeTarget) {
        cancelIdlePrewarm();
        cancelCameraAnimations();
        this.animStartCamera.set(this.camera);
        computeTarget.invoke();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(durationMs);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new BlueprintCanvasView$$ExternalSyntheticLambda29(this));
        valueAnimatorOfFloat.addListener(new BlueprintCanvasView$animateCameraToTarget$1$2(this));
        valueAnimatorOfFloat.start();
        this.focusAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateCameraToTarget$lambda$40$lambda$39(BlueprintCanvasView blueprintCanvasView, ValueAnimator va) {
        Intrinsics.checkNotNullParameter(va, "va");
        blueprintCanvasView.camera.interpolate(blueprintCanvasView.animStartCamera, blueprintCanvasView.animTargetCamera, va.getAnimatedFraction());
        blueprintCanvasView.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persistCurrentScale() {
        if (this.loaded) {
            float fSanitizeSavedScale = Camera2D.INSTANCE.sanitizeSavedScale(this.camera.scale);
            if (Math.abs(SettingSaver.BLUEPRINT_LAST_SCALE.get().floatValue() - fSanitizeSavedScale) >= 0.005f) {
                SettingSaver.BLUEPRINT_LAST_SCALE.set(Float.valueOf(fSanitizeSavedScale));
            }
        }
    }

    final void startFocusHighlight(String actionId) {
        cancelHighlightAnimation();
        this.highlightActionId = actionId;
        this.highlightAlpha = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(650L);
        valueAnimatorOfFloat.addUpdateListener(new BlueprintCanvasView$$ExternalSyntheticLambda22(this));
        valueAnimatorOfFloat.start();
        this.highlightAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startFocusHighlight$lambda$42$lambda$41(BlueprintCanvasView blueprintCanvasView, ValueAnimator va) {
        Intrinsics.checkNotNullParameter(va, "va");
        Object animatedValue = va.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        blueprintCanvasView.highlightAlpha = fFloatValue;
        if (fFloatValue <= 0.01f) {
            blueprintCanvasView.highlightActionId = null;
        }
        blueprintCanvasView.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelCameraAnimations() {
        stopFling();
        ValueAnimator valueAnimator = this.focusAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.focusAnimator = null;
    }

    /** 惯性滑动灵敏度：0=极轻(0.3x) 1=轻柔(0.5x) 2=标准(0.7x) 3=原生(1.0x)，把档位系数乘到 fling 初速度上 */
    public final int applyFlingGain(float velocity) {
        int gain = SettingSaver.BLUEPRINT_FLING_GAIN.get();
        float factor;
        if (gain <= 0) {
            factor = 0.3f;
        } else if (gain == 1) {
            factor = 0.5f;
        } else if (gain == 2) {
            factor = 0.7f;
        } else {
            factor = 1.0f;
        }
        return MathKt.roundToInt(velocity * factor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopFling() {
        if (this.isFlinging) {
            this.isFlinging = false;
            this.choreographer.removeFrameCallback(this.flingFrameCallback);
        }
        this.overScroller.forceFinished(true);        boolean zIsEmpty = this.deferredAssetInvalidations.isEmpty();
        flushDeferredAssetInvalidations();
        if (zIsEmpty || !isAttachedToWindow()) {
            return;
        }
        postInvalidateOnAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishFlingCleanup() {
        this.isFlinging = false;
        this.choreographer.removeFrameCallback(this.flingFrameCallback);
        boolean zIsEmpty = this.deferredAssetInvalidations.isEmpty();
        flushDeferredAssetInvalidations();
        if (!zIsEmpty) {
            invalidate();
        }
        scheduleIdlePrewarm(150L);
    }

    final void cancelPendingAssetInvalidations() {
        if (this.assetFlushScheduled) {
            this.assetFlushScheduled = false;
            this.choreographer.removeFrameCallback(this.assetFlushFrameCallback);
        }
        this.pendingAssetInvalidations.clear();
    }

    final void flushDeferredAssetInvalidations() {
        if (this.deferredAssetInvalidations.isEmpty()) {
            return;
        }
        Iterator<String> it = this.deferredAssetInvalidations.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            this.renderCache.invalidateCard(str);
            this.tileCache.invalidateCardBounds(this.scene, str);
        }
        this.deferredAssetInvalidations.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleIdlePrewarm(long delayMs) {
        if (this.loaded) {
            this.mainHandler.removeCallbacks(this.prewarmStartRunnable);
            this.mainHandler.postDelayed(this.prewarmStartRunnable, delayMs);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelIdlePrewarm() {
        this.mainHandler.removeCallbacks(this.prewarmStartRunnable);
        if (this.prewarmActive) {
            this.prewarmActive = false;
            this.choreographer.removeFrameCallback(this.prewarmFrameCallback);
        }
        this.prewarmQueue.clear();
        this.tilePrewarmQueue.clear();
        this.prewarmCandidates.clear();
        this.prewarmSpatialTmp.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
    public final void startIdlePrewarm() {
        int i;
        int remainingCapacity;
        int iMin;
        int remainingBitmapCapacity;
        float f;
        float f2;
        int i2;
        if (!this.loaded || !isAttachedToWindow() || this.isFlinging || isActivelyScaling() || this.gestureMachine.getState() != BlueprintGestureMachine.State.NONE || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        int i3 = 0;
        boolean zShouldUseTileMode = BlueprintTilePolicy.INSTANCE.shouldUseTileMode(this.camera.scale, Camera2D.INSTANCE.resolveLod(this.camera.scale, false), false, this.perfMonitor.getConfig().disableTileCache);
        this.tilePrewarmQueue.clear();
        this.prewarmQueue.clear();
        this.prewarmTilesFirst = zShouldUseTileMode;
        if (this.perfMonitor.getConfig().disableTileCache || (remainingBitmapCapacity = this.tileCache.getRemainingBitmapCapacity()) <= 0 || this.scene.regularNodes.isEmpty() || !this.scene.computeAllCardsBounds(this.allBoundsTmp)) {
            i = 0;
        } else {
            if (this.scene.netFlagPins.isEmpty()) {
                f = this.gridSize;
                f2 = 2.0f;
            } else {
                f = this.gridSize;
                f2 = 14.0f;
            }
            float f3 = -(f * f2);
            this.allBoundsTmp.inset(f3, f3);
            this.camera.fillViewportWorldRect(getWidth(), getHeight(), this.prewarmViewportBox);
            if (this.prewarmViewportBox.isEmpty()) {
                i = 0;
            } else {
                float centerX = this.prewarmViewportBox.getCenterX();
                float centerY = this.prewarmViewportBox.getCenterY();
                float fTileWorldSize = BlueprintTilePolicy.INSTANCE.tileWorldSize(0);
                this.prewarmViewportBox.inset(-(zShouldUseTileMode ? fTileWorldSize : Math.max(fTileWorldSize * 1.5f, this.prewarmViewportBox.getWidth())), -(zShouldUseTileMode ? fTileWorldSize : Math.max(fTileWorldSize * 1.5f, this.prewarmViewportBox.getHeight())));
                BlueprintTilePolicy.INSTANCE.computeClippedTileRange(this.prewarmViewportBox, this.allBoundsTmp, 0, this.tilePrewarmRange);
                if (this.tilePrewarmRange.isEmpty()) {
                    i = 0;
                } else {
                    int i4 = this.tilePrewarmRange.minTy;
                    int i5 = this.tilePrewarmRange.maxTy;
                    if (i4 <= i5) {
                        i2 = 0;
                        while (true) {
                            float f4 = 0.5f;
                            float f5 = ((i4 + 0.5f) * fTileWorldSize) - centerY;
                            int i6 = this.tilePrewarmRange.minTx;
                            int i7 = this.tilePrewarmRange.maxTx;
                            if (i6 <= i7) {
                                while (true) {
                                    if (this.tileCache.getFreshTile(i3, i6, i4) != null || this.tileCache.isKnownEmpty(i3, i6, i4)) {
                                        i = i3;
                                    } else {
                                        long[] jArr = this.tilePrewarmSortKeys;
                                        if (i2 >= jArr.length) {
                                            int length = jArr.length * 2;
                                            long[] jArrCopyOf = Arrays.copyOf(jArr, length);
                                            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
                                            this.tilePrewarmSortKeys = jArrCopyOf;
                                            float[] fArrCopyOf = Arrays.copyOf(this.tilePrewarmSortDistSq, length);
                                            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
                                            this.tilePrewarmSortDistSq = fArrCopyOf;
                                        }
                                        float f6 = ((i6 + f4) * fTileWorldSize) - centerX;
                                        i = 0;
                                        this.tilePrewarmSortKeys[i2] = BlueprintTilePolicy.INSTANCE.packTileKey(0, i6, i4);
                                        this.tilePrewarmSortDistSq[i2] = (f6 * f6) + (f5 * f5);
                                        i2++;
                                    }
                                    if (i6 == i7) {
                                        break;
                                    }
                                    i6++;
                                    i3 = i;
                                    f4 = 0.5f;
                                }
                            } else {
                                i = i3;
                            }
                            if (i4 == i5) {
                                break;
                            }
                            i4++;
                            i3 = i;
                        }
                    } else {
                        i = 0;
                        i2 = 0;
                    }
                    if (i2 > 1) {
                        for (int i8 = 1; i8 < i2; i8++) {
                            long j = this.tilePrewarmSortKeys[i8];
                            float f7 = this.tilePrewarmSortDistSq[i8];
                            int i9 = i8 - 1;
                            while (i9 >= 0) {
                                float[] fArr = this.tilePrewarmSortDistSq;
                                float f8 = fArr[i9];
                                if (f8 <= f7) {
                                    break;
                                }
                                long[] jArr2 = this.tilePrewarmSortKeys;
                                int i10 = i9 + 1;
                                jArr2[i10] = jArr2[i9];
                                fArr[i10] = f8;
                                i9--;
                            }
                            int i11 = i9 + 1;
                            this.tilePrewarmSortKeys[i11] = j;
                            this.tilePrewarmSortDistSq[i11] = f7;
                        }
                    }
                    int iMin2 = Math.min(remainingBitmapCapacity, Math.min(i2, 16));
                    for (int i12 = i; i12 < iMin2; i12++) {
                        this.tilePrewarmQueue.addLast(Long.valueOf(this.tilePrewarmSortKeys[i12]));
                    }
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 29 && isHardwareAccelerated() && ((zShouldUseTileMode || this.camera.scale >= 0.16f) && (remainingCapacity = this.renderCache.getRemainingCapacity()) > 0)) {
            this.camera.fillViewportWorldRect(getWidth(), getHeight(), this.prewarmViewportBox);
            if (!this.prewarmViewportBox.isEmpty()) {
                float centerX2 = this.prewarmViewportBox.getCenterX();
                float centerY2 = this.prewarmViewportBox.getCenterY();
                this.prewarmCandidates.clear();
                int i13 = this.scene.regularNodes.size() > this.renderCache.getCurrentMaxEntries() ? 1 : i;
                if (i13 == 0) {
                    int size = this.scene.regularNodes.size();
                    for (int i14 = i; i14 < size; i14++) {
                        CardNode cardNode = this.scene.regularNodes.get(i14);
                        Intrinsics.checkNotNullExpressionValue(cardNode, "get(...)");
                        CardNode cardNode2 = cardNode;
                        if (!this.renderCache.hasValidCache(cardNode2, this.palette.themeVersion)) {
                            float centerX3 = cardNode2.worldRect.getCenterX() - centerX2;
                            float centerY3 = cardNode2.worldRect.getCenterY() - centerY2;
                            this.prewarmCandidates.add(new PrewarmCandidate(cardNode2, (centerX3 * centerX3) + (centerY3 * centerY3)));
                        }
                    }
                } else {
                    this.prewarmViewportBox.inset(-(this.prewarmViewportBox.getWidth() * 1.5f), -(this.prewarmViewportBox.getHeight() * 1.5f));
                    this.scene.getSpatialGrid().queryRect(this.prewarmViewportBox, this.prewarmSpatialTmp);
                    int size2 = this.prewarmSpatialTmp.size();
                    for (int i15 = i; i15 < size2; i15++) {
                        CardNode cardNode3 = this.prewarmSpatialTmp.get(i15);
                        Intrinsics.checkNotNullExpressionValue(cardNode3, "get(...)");
                        CardNode cardNode4 = cardNode3;
                        if (!cardNode4.isMemo && !this.renderCache.hasValidCache(cardNode4, this.palette.themeVersion)) {
                            float centerX4 = cardNode4.worldRect.getCenterX() - centerX2;
                            float centerY4 = cardNode4.worldRect.getCenterY() - centerY2;
                            this.prewarmCandidates.add(new PrewarmCandidate(cardNode4, (centerX4 * centerX4) + (centerY4 * centerY4)));
                        }
                    }
                    this.prewarmSpatialTmp.clear();
                }
                if (!this.prewarmCandidates.isEmpty()) {
                    CollectionsKt.sortWith(this.prewarmCandidates, new BlueprintCanvasView$$ExternalSyntheticLambda34(new BlueprintCanvasView$$ExternalSyntheticLambda33()));
                    if (i13 == 0) {
                        iMin = Math.min(this.prewarmCandidates.size(), remainingCapacity);
                    } else {
                        iMin = Math.min(this.prewarmCandidates.size(), Math.min(remainingCapacity, 48));
                    }
                    for (int i16 = i; i16 < iMin; i16++) {
                        this.prewarmQueue.addLast(this.prewarmCandidates.get(i16).getCard());
                    }
                    this.prewarmCandidates.clear();
                }
            }
        }
        if (this.tilePrewarmQueue.isEmpty() && this.prewarmQueue.isEmpty()) {
            return;
        }
        this.prewarmActive = true;
        this.choreographer.postFrameCallback(this.prewarmFrameCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int startIdlePrewarm$lambda$43(PrewarmCandidate prewarmCandidate, PrewarmCandidate prewarmCandidate2) {
        return Float.compare(prewarmCandidate.getDistSq(), prewarmCandidate2.getDistSq());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int startIdlePrewarm$lambda$44(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    final void cancelHighlightAnimation() {
        ValueAnimator valueAnimator = this.highlightAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.highlightAnimator = null;
        this.highlightActionId = null;
        this.highlightAlpha = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopEdgeScroll() {
        if (this.edgeScrollActive) {
            this.edgeScrollActive = false;
            this.choreographer.removeFrameCallback(this.edgeFrameCallback);
        }
    }
}
