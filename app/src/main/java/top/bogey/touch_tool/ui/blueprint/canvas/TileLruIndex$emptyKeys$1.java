package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TileLruIndex$emptyKeys$1 extends LinkedHashMap<Long, Boolean> {
    final TileLruIndex this$0;

    TileLruIndex$emptyKeys$1(TileLruIndex owner) {
        super(128, 0.75f, true);
        this.this$0 = owner;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<Long, Boolean> eldest) {
        return size() > this.this$0.maxEmptySentinels;
    }
}
