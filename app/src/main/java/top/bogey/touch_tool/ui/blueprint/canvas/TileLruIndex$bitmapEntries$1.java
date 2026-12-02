package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TileLruIndex$bitmapEntries$1<T> extends LinkedHashMap<Long, TileLruIndex.Entry<T>> {
    final TileLruIndex<T> this$0;

    TileLruIndex$bitmapEntries$1(TileLruIndex<T> owner) {
        super(64, 0.75f, true);
        this.this$0 = owner;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<Long, TileLruIndex.Entry<T>> eldest) {
        if (size() <= this.this$0.getCurrentMaxBitmapTiles() || eldest == null) {
            return false;
        }
        this.this$0.notifyEvict(eldest.getValue());
        return true;
    }
}
