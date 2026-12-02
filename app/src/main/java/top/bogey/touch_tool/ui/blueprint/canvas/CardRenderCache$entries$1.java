package top.bogey.touch_tool.ui.blueprint.canvas;

import java.util.LinkedHashMap;
import java.util.Map;

public final class CardRenderCache$entries$1 extends LinkedHashMap<String, CardRenderCache.CacheEntry> {
    final CardRenderCache this$0;

    CardRenderCache$entries$1(CardRenderCache owner) {
        super(64, 0.75f, true);
        this.this$0 = owner;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<String, CardRenderCache.CacheEntry> eldest) {
        if (size() <= this.this$0.getCurrentMaxEntries() || eldest == null) {
            return false;
        }
        this.this$0.discardEntry(eldest.getValue());
        return true;
    }
}
