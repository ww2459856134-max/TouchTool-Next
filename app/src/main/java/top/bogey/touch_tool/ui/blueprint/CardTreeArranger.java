package top.bogey.touch_tool.ui.blueprint;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import top.bogey.touch_tool.bean.action.Action;
import top.bogey.touch_tool.bean.pin.Pin;
import top.bogey.touch_tool.bean.save.setting.SettingSaver;
import top.bogey.touch_tool.bean.task.Task;

/**
 * 新画布版「整理布局」，逻辑照搬旧版 {@link CardLayoutHelper.ActionArea}：
 * <ul>
 *   <li>只处理从开始动作顺着连线能走到的卡片，未连线的卡片不动；</li>
 *   <li>执行针脚连出去的卡片作为子节点竖着往下排，同一级的分支横向铺开；</li>
 *   <li>参数针脚连进来的卡片挂到卡片的左侧，竖着堆叠；</li>
 *   <li>最后 compact() 把相邻分支横向错开，避免互相压住。</li>
 * </ul>
 * 与原版的唯一区别是卡片尺寸来自 {@link CardLayoutHelper.CardSizeProvider}（自绘画布没有 View）。
 */
public final class CardTreeArranger {

    private final Node root;

    public CardTreeArranger(Task task, CardLayoutHelper.CardSizeProvider provider) {
        float gridSize = provider.getGridSize();
        List<Action> starts = new ArrayList<>();
        for (Action action : task.getActions()) {
            if (action instanceof top.bogey.touch_tool.bean.action.start.StartAction
                    || action instanceof top.bogey.touch_tool.bean.action.task.CustomStartAction) {
                starts.add(action);
            }
        }
        this.root = new Node(task, provider, gridSize, starts);
    }

    public void arrange() {
        this.root.arrange(new PointF(), 0.0f);
        this.root.compact();
    }

    private static final class Node {
        final Task task;
        final CardLayoutHelper.CardSizeProvider provider;
        final float gridSize;
        final int offsetGrid = SettingSaver.BLUEPRINT_CARD_ARRANGE_PADDING.get();

        final Action action;
        final boolean execute;
        final Point pos;

        final RectF actionArea;
        final RectF allArea = new RectF();
        final RectF paramsArea = new RectF();
        final RectF commonParamsArea;
        final RectF occupiedArea = new RectF();

        final List<Node> executes = new ArrayList<>();
        final List<Node> params = new ArrayList<>();

        /** 容器节点（没有 action），只用来挂开始动作 */
        Node(Task task, CardLayoutHelper.CardSizeProvider provider, float gridSize, List<Action> startActions) {
            this.task = task;
            this.provider = provider;
            this.gridSize = gridSize;
            this.action = null;
            this.execute = true;
            this.pos = new Point();
            this.actionArea = new RectF();
            this.commonParamsArea = new RectF();

            Set<String> handled = new HashSet<>();
            for (Action startAction : startActions) {
                if (!handled.add(startAction.getId())) continue;
                this.executes.add(new Node(task, provider, gridSize, startAction, handled, new RectF(), true));
            }
        }

        Node(Task task, CardLayoutHelper.CardSizeProvider provider, float gridSize,
             Action action, Set<String> handled, RectF commonParamsArea, boolean execute) {
            this.task = task;
            this.provider = provider;
            this.gridSize = gridSize;
            this.action = action;
            this.execute = execute;
            this.commonParamsArea = commonParamsArea;
            this.pos = new Point(action.getPos());

            float gridOffset = gridSize * offsetGrid * 2.0f;
            float width = Math.max(provider.getCardWidth(action), 10.0f * gridSize);
            float height = Math.max(provider.getCardHeight(action), 4.0f * gridSize);
            this.actionArea = new RectF(0.0f, 0.0f, formatToGridPx(width), formatToGridPx(height));

            List<Action> executeActions = new ArrayList<>();
            List<Action> paramActions = new ArrayList<>();
            for (Pin pin : action.getPins()) {
                if (!pin.isLinked()) continue;
                Pin linked = pin.getLinkedPin(task);
                if (linked == null) continue;
                Action linkedAction = task.getAction(linked.getOwnerId());
                if (linkedAction == null) continue;
                if (!handled.add(linkedAction.getId())) continue;
                if (pin.isVertical()) {
                    executeActions.add(linkedAction);
                } else {
                    paramActions.add(linkedAction);
                }
            }

            for (int i = 0; i < paramActions.size(); i++) {
                Node area = new Node(task, provider, gridSize, paramActions.get(i), handled, new RectF(), false);
                this.params.add(area);
                this.paramsArea.right = Math.max(this.paramsArea.width(), area.allArea.width());
                this.paramsArea.bottom += area.allArea.height() + (i == paramActions.size() - 1 ? 0.0f : gridSize);
            }

            this.commonParamsArea.right = Math.max(this.commonParamsArea.width(), this.paramsArea.width());
            this.commonParamsArea.bottom += Math.max(this.actionArea.height(), this.paramsArea.height());

            this.allArea.right = this.paramsArea.width() + gridOffset + this.actionArea.width();
            this.allArea.bottom = Math.max(this.actionArea.height(), this.paramsArea.height());

            for (int i = 0; i < executeActions.size(); i++) {
                Node area = new Node(task, provider, gridSize, executeActions.get(i), handled,
                        i == 0 ? commonParamsArea : new RectF(), true);
                this.executes.add(area);
            }
        }

        RectF arrange(PointF start, float offset) {
            float gridOffset = gridSize * offsetGrid * 2.0f;

            if (action != null) {
                int x = formatToGrid(start.x + offset);
                int y = formatToGrid(start.y);
                pos.x = x;
                pos.y = y;
                if (!action.isLocked()) action.setPos(x, y);
            }

            float areaTotalWidth = 0.0f;
            float areaTotalHeight = 0.0f;

            float executeStartX = start.x;
            float executeStartY = start.y + allArea.height() + (action == null ? 0.0f : gridOffset);
            for (int i = 0; i < executes.size(); i++) {
                Node area = executes.get(i);
                RectF areaOccupied = area.arrange(new PointF(executeStartX, executeStartY), area.commonParamsArea.width());
                float realExecuteWidth = area.commonParamsArea.width() + areaOccupied.width() + gridOffset;
                executeStartX += realExecuteWidth;
                if (i == 0) {
                    areaTotalWidth += areaOccupied.width();
                } else {
                    areaTotalWidth += realExecuteWidth;
                }
                areaTotalHeight = Math.max(areaTotalHeight, areaOccupied.height());
            }

            float paramStartX = start.x;
            float paramStartY = start.y;
            for (Node area : params) {
                float paramOffset = commonParamsArea.width() - area.actionArea.width() - gridOffset;
                if (!execute) paramOffset = offset - area.actionArea.width() - gridOffset;
                area.arrange(new PointF(paramStartX, paramStartY), paramOffset);
                paramStartY += area.allArea.height() + gridSize;
            }

            areaTotalHeight += allArea.height() + gridOffset;

            occupiedArea.right = Math.max(actionArea.width(), areaTotalWidth);
            occupiedArea.bottom = Math.max(allArea.height(), areaTotalHeight);
            return occupiedArea;
        }

        void compact() {
            float gridOffset = gridSize * offsetGrid * 2.0f;
            List<RectF> rectList = new ArrayList<>();
            for (int i = 0; i < executes.size(); i++) {
                Node area = executes.get(i);
                area.compact();
                if (i == 0) continue;
                Node prevArea = executes.get(i - 1);
                getAllActionArea(rectList, prevArea);
                RectF rectF = calculateRealActionArea(area);
                float left = rectF.left - area.commonParamsArea.width();
                float top = rectF.top;
                float right = rectF.left + area.occupiedArea.width();
                float bottom = Math.max(rectF.bottom, rectF.top + area.occupiedArea.height());
                RectF blockArea = new RectF(left, top, right, bottom);
                float minLeft = findMinLeft(rectList, blockArea);
                float targetLeft = minLeft + gridOffset + area.commonParamsArea.width();
                offsetActionArea(area, formatToGrid(targetLeft - rectF.left));
            }
        }

        void offsetActionArea(Node area, int grid) {
            if (grid == 0) return;
            area.pos.offset(grid, 0);
            if (area.action != null && !area.action.isLocked()) area.action.getPos().offset(grid, 0);
            for (Node execute : area.executes) offsetActionArea(execute, grid);
            for (Node param : area.params) offsetActionArea(param, grid);
        }

        float findMinLeft(List<RectF> rectList, RectF blockArea) {
            float minLeft = 0.0f;
            for (RectF rectF : rectList) {
                if (rectF.bottom < blockArea.top || rectF.top > blockArea.bottom) continue;
                minLeft = Math.max(rectF.right, minLeft);
            }
            return minLeft;
        }

        void getAllActionArea(List<RectF> rectList, Node area) {
            rectList.add(calculateRealActionArea(area));
            for (Node execute : area.executes) getAllActionArea(rectList, execute);
            for (Node param : area.params) getAllActionArea(rectList, param);
        }

        RectF calculateRealActionArea(Node area) {
            RectF rectF = new RectF(area.actionArea);
            rectF.offset(area.pos.x * gridSize, area.pos.y * gridSize);
            return rectF;
        }

        int formatToGridPx(float size) {
            return (int) (Math.round(size / gridSize) * gridSize);
        }

        int formatToGrid(float size) {
            return Math.round(size / gridSize);
        }
    }
}
