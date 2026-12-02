package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: IconSpriteAtlas.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u0011R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlasLayout;", "", "<init>", "()V", "allocated", "Ljava/util/HashMap;", "", "Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlasLayout$SlotAllocation;", "Lkotlin/collections/HashMap;", "nextGlobalIndex", "get", "key", "nextPageIndex", "allocate", "pageCount", "size", "clear", "", "Companion", "SlotAllocation", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
public final class IconSpriteAtlasLayout {
    public static final int CELL_PADDING = 16;
    public static final int CELL_SIZE = 128;
    public static final int COLS = 8;
    public static final int CONTENT_SIZE = 96;
    public static final int MAX_PAGES = 4;
    public static final int MAX_SLOTS = 256;
    public static final int PAGE_SIZE = 1024;
    public static final int SLOTS_PER_PAGE = 64;
    final HashMap<Integer, SlotAllocation> allocated = new HashMap<>(64);
    int nextGlobalIndex;

    /* JADX INFO: compiled from: IconSpriteAtlas.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Ltop/bogey/touch_tool/ui/blueprint/canvas/IconSpriteAtlasLayout$SlotAllocation;", "", "pageIndex", "", "slotIndex", "left", "top", "right", "bottom", "<init>", "(IIIIII)V", "getPageIndex", "()I", "getSlotIndex", "getLeft", "getTop", "getRight", "getBottom", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "touchtool_release"}, k = 1, mv = {2, 0, 0}, xi = 0)
    public static final /* data */ class SlotAllocation {
        final int bottom;
        final int left;
        final int pageIndex;
        final int right;
        final int slotIndex;
        final int top;

        public static /* synthetic */ SlotAllocation copy$default(SlotAllocation slotAllocation, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                i = slotAllocation.pageIndex;
            }
            if ((i7 & 2) != 0) {
                i2 = slotAllocation.slotIndex;
            }
            int i8 = i2;
            if ((i7 & 4) != 0) {
                i3 = slotAllocation.left;
            }
            int i9 = i3;
            if ((i7 & 8) != 0) {
                i4 = slotAllocation.top;
            }
            int i10 = i4;
            if ((i7 & 16) != 0) {
                i5 = slotAllocation.right;
            }
            int i11 = i5;
            if ((i7 & 32) != 0) {
                i6 = slotAllocation.bottom;
            }
            return slotAllocation.copy(i, i8, i9, i10, i11, i6);
        }

        

        

        

        

        

        

        public final SlotAllocation copy(int pageIndex, int slotIndex, int left, int top2, int right, int bottom) {
            return new SlotAllocation(pageIndex, slotIndex, left, top2, right, bottom);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SlotAllocation)) {
                return false;
            }
            SlotAllocation slotAllocation = (SlotAllocation) other;
            return this.pageIndex == slotAllocation.pageIndex && this.slotIndex == slotAllocation.slotIndex && this.left == slotAllocation.left && this.top == slotAllocation.top && this.right == slotAllocation.right && this.bottom == slotAllocation.bottom;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.pageIndex) * 31) + Integer.hashCode(this.slotIndex)) * 31) + Integer.hashCode(this.left)) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.right)) * 31) + Integer.hashCode(this.bottom);
        }

        public String toString() {
            return "SlotAllocation(pageIndex=" + this.pageIndex + ", slotIndex=" + this.slotIndex + ", left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ")";
        }

        public SlotAllocation(int i, int i2, int i3, int i4, int i5, int i6) {
            this.pageIndex = i;
            this.slotIndex = i2;
            this.left = i3;
            this.top = i4;
            this.right = i5;
            this.bottom = i6;
        }

        public final int getPageIndex() {
            return this.pageIndex;
        }

        public final int getSlotIndex() {
            return this.slotIndex;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getTop() {
            return this.top;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getBottom() {
            return this.bottom;
        }
    }

    public final SlotAllocation get(int key) {
        return this.allocated.get(Integer.valueOf(key));
    }

    public final int nextPageIndex() {
        int i = this.nextGlobalIndex;
        if (i >= 256) {
            return -1;
        }
        return i / 64;
    }

    public final SlotAllocation allocate(int key) {
        SlotAllocation slotAllocation = this.allocated.get(Integer.valueOf(key));
        if (slotAllocation != null) {
            return slotAllocation;
        }
        int i = this.nextGlobalIndex;
        if (i >= 256) {
            return null;
        }
        int i2 = i / 64;
        int i3 = i % 64;
        int i4 = (i3 % 8) * 128;
        int i5 = (i3 / 8) * 128;
        SlotAllocation slotAllocation2 = new SlotAllocation(i2, i3, i4 + 16, i5 + 16, i4 + 112, i5 + 112);
        this.allocated.put(Integer.valueOf(key), slotAllocation2);
        this.nextGlobalIndex++;
        return slotAllocation2;
    }

    public final int pageCount() {
        int i = this.nextGlobalIndex;
        if (i == 0) {
            return 0;
        }
        return ((i - 1) / 64) + 1;
    }

    public final int size() {
        return this.allocated.size();
    }

    public final void clear() {
        this.allocated.clear();
        this.nextGlobalIndex = 0;
    }
}
