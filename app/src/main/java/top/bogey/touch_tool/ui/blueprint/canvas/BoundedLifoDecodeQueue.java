package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import top.bogey.touch_tool.utils.AppUtil;

/* JADX INFO: compiled from: PinBitmapCache.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u001eB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nJ\u0014\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\nJ\u0006\u0010\u001a\u001a\u00020\u0004J\u0013\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BoundedLifoDecodeQueue;", "K", "", "maxPending", "", "<init>", "(I)V", "lock", "pending", "Lkotlin/collections/ArrayDeque;", "Ltop/bogey/touch_tool/ui/blueprint/canvas/BoundedLifoDecodeQueue$QueueItem;", "inFlight", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "nextToken", "enqueue", "", "key", AppUtil.TASK_DIR_NAME, "Ljava/lang/Runnable;", "(Ljava/lang/Object;Ljava/lang/Runnable;)Z", "poll", "markDone", "", "item", "pendingCount", "isInFlight", "(Ljava/lang/Object;)Z", "clear", "QueueItem", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class BoundedLifoDecodeQueue<K> {
    final HashMap<K, Long> inFlight;
    final Object lock;
    final int maxPending;
    long nextToken;
    final ArrayDeque<QueueItem<K>> pending;

    public BoundedLifoDecodeQueue() {
        this(0, 1, null);
    }

    /* JADX INFO: compiled from: PinBitmapCache.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/BoundedLifoDecodeQueue$QueueItem;", "K", "", "key", "token", "", AppUtil.TASK_DIR_NAME, "Ljava/lang/Runnable;", "<init>", "(Ljava/lang/Object;JLjava/lang/Runnable;)V", "getKey", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getToken", "()J", "getTask", "()Ljava/lang/Runnable;", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final class QueueItem<K> {
        final K key;
        final Runnable task;
        final long token;

        public QueueItem(K k, long j, Runnable task) {
            Intrinsics.checkNotNullParameter(task, "task");
            this.key = k;
            this.token = j;
            this.task = task;
        }

        public final K getKey() {
            return this.key;
        }

        public final long getToken() {
            return this.token;
        }

        public final Runnable getTask() {
            return this.task;
        }
    }

    public BoundedLifoDecodeQueue(int i) {
        this.maxPending = i;
        this.lock = new Object();
        this.pending = new ArrayDeque<>(RangesKt.coerceAtLeast(i, 8));
        this.inFlight = new HashMap<>(RangesKt.coerceAtLeast(i, 16));
    }

    public /* synthetic */ BoundedLifoDecodeQueue(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 48 : i);
    }

    public final boolean enqueue(K key, Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (this.lock) {
            if (this.inFlight.containsKey(key)) {
                return false;
            }
            long j = this.nextToken + 1;
            this.nextToken = j;
            this.inFlight.put(key, Long.valueOf(j));
            this.pending.addFirst(new QueueItem<>(key, j, task));
            while (this.pending.size() > this.maxPending) {
                QueueItem<K> queueItemRemoveLast = this.pending.removeLast();
                Long l = this.inFlight.get(queueItemRemoveLast.getKey());
                long token = queueItemRemoveLast.getToken();
                if (l != null && l.longValue() == token) {
                    this.inFlight.remove(queueItemRemoveLast.getKey());
                }
            }
            return true;
        }
    }

    public final QueueItem<K> poll() {
        QueueItem<K> queueItemRemoveFirst;
        synchronized (this.lock) {
            queueItemRemoveFirst = this.pending.isEmpty() ? null : this.pending.removeFirst();
        }
        return queueItemRemoveFirst;
    }

    public final void markDone(QueueItem<K> item) {
        Intrinsics.checkNotNullParameter(item, "item");
        synchronized (this.lock) {
            Long l = this.inFlight.get(item.getKey());
            long token = item.getToken();
            if (l != null && l.longValue() == token) {
                this.inFlight.remove(item.getKey());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final int pendingCount() {
        int size;
        synchronized (this.lock) {
            size = this.pending.size();
        }
        return size;
    }

    public final boolean isInFlight(K key) {
        boolean zContainsKey;
        synchronized (this.lock) {
            zContainsKey = this.inFlight.containsKey(key);
        }
        return zContainsKey;
    }

    public final void clear() {
        synchronized (this.lock) {
            this.pending.clear();
            this.inFlight.clear();
            Unit unit = Unit.INSTANCE;
        }
    }
}
