package top.bogey.touch_tool.service.display;

import java.util.ArrayDeque;
import java.util.function.Supplier;

/**
 * 轻量显示上下文作用域。原 APK 中与虚拟副屏绑定，这里只保留线程内的上下文栈。
 */
public final class DisplayContextScope {

    public static volatile Object activeEditingTaskTarget;

    private static final ThreadLocal<ArrayDeque<DisplayContext>> STACK =
            ThreadLocal.withInitial(ArrayDeque::new);

    private DisplayContextScope() {
    }

    public static void push(DisplayContext context) {
        STACK.get().push(context == null ? DisplayContext.MAIN : context);
    }

    public static void pop() {
        ArrayDeque<DisplayContext> stack = STACK.get();
        if (!stack.isEmpty()) {
            stack.pop();
        }
        if (stack.isEmpty()) {
            STACK.remove();
        }
    }

    public static DisplayContext current() {
        ArrayDeque<DisplayContext> stack = STACK.get();
        return stack.isEmpty() ? null : stack.peek();
    }

    public static DisplayContext currentEditingContext() {
        return current();
    }

    public static int currentDisplayId() {
        DisplayContext context = current();
        return context == null ? 0 : context.getDisplayId();
    }

    public static <T> T withContext(DisplayContext context, Supplier<T> action) {
        push(context);
        try {
            return action.get();
        } finally {
            pop();
        }
    }

    public static void withContextRunnable(DisplayContext context, Runnable runnable) {
        push(context);
        try {
            runnable.run();
        } finally {
            pop();
        }
    }
}
