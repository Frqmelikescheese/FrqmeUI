package frqme.isa.dev.frqmeui.client.gui.components;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.util.Mth;

import java.util.ArrayList;
import java.util.List;

@Environment(EnvType.CLIENT)
public class GlassySettingsList extends AbstractWidget {
    private final List<AbstractWidget> rows = new ArrayList<>();
    private double scrollAmount;

    public GlassySettingsList(int x, int y, int width, int height) {
        super(x, y, width, height, net.minecraft.network.chat.Component.empty());
    }

    public void addRow(AbstractWidget widget) {
        this.rows.add(widget);
    }

    private void updatePositions() {
        int curY = getY() + 4 - (int)scrollAmount;
        for (AbstractWidget row : rows) {
            curY = layoutRecursive(row, getX() + 4, curY, getWidth() - 16);
        }
    }

    private int layoutRecursive(AbstractWidget widget, int x, int y, int width) {
        widget.setX(x);
        widget.setY(y);
        widget.setWidth(width);
        int nextY = y + widget.getHeight() + 2;
        
        if (widget instanceof GlassyTreeButton tree && tree.isExpanded()) {
            for (AbstractWidget child : tree.getChildren()) {
                nextY = layoutRecursive(child, x + 8, nextY, width - 8);
            }
        }
        return nextY;
    }

    private int getMaxHeight() {
        int h = 8;
        for (AbstractWidget row : rows) {
            if (row instanceof GlassyTreeButton tree) h += tree.getTotalHeight() + 2;
            else h += row.getHeight() + 2;
        }
        return h;
    }

    private int getMaxScroll() {
        return Math.max(0, getMaxHeight() - getHeight());
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (!isMouseOver(mouseX, mouseY)) return false;
        this.scrollAmount = Mth.clamp(this.scrollAmount - (verticalAmount * 16), 0, getMaxScroll());
        return true;
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        updatePositions(); // Always update in case of expansion
        
        graphics.fill(getX(), getY(), getX() + getWidth(), getY() + getHeight(), 0x10000000);
        
        graphics.enableScissor(getX(), getY(), getX() + getWidth(), getY() + getHeight());
        renderRecursive(graphics, rows, mouseX, mouseY, partialTick);
        graphics.disableScissor();

        if (getMaxScroll() > 0) {
            int sbX = getX() + getWidth() - 6;
            int sbY = getY() + 4;
            int sbH = getHeight() - 8;
            graphics.fill(sbX, sbY, sbX + 2, sbY + sbH, 0x20FFFFFF);
            float progress = (float) (scrollAmount / getMaxScroll());
            int knobH = Math.max(10, (int) (sbH * (getHeight() / (float)getMaxHeight())));
            int knobY = sbY + (int) (progress * (sbH - knobH));
            graphics.fill(sbX, knobY, sbX + 2, knobY + knobH, FrqmeTheme.current.accentColor);
        }
    }

    private void renderRecursive(GuiGraphics g, List<AbstractWidget> list, int mx, int my, float pt) {
        for (AbstractWidget row : list) {
            if (row.getY() + row.getHeight() > getY() && row.getY() < getY() + getHeight()) {
                row.render(g, mx, my, pt);
            }
            if (row instanceof GlassyTreeButton tree && tree.isExpanded()) {
                renderRecursive(g, tree.getChildren(), mx, my, pt);
            }
        }
    }

    @Override
    public boolean keyPressed(net.minecraft.client.input.KeyEvent event) {
        return keyRecursive(rows, event);
    }

    private boolean keyRecursive(List<AbstractWidget> list, net.minecraft.client.input.KeyEvent event) {
        for (AbstractWidget row : list) {
            if (row instanceof GlassyTreeButton tree && tree.isExpanded()) {
                if (keyRecursive(tree.getChildren(), event)) return true;
            }
            if (row.isFocused() && row.keyPressed(event)) return true;
        }
        return false;
    }

    @Override
    public boolean charTyped(net.minecraft.client.input.CharacterEvent event) {
        return charRecursive(rows, event);
    }

    private boolean charRecursive(List<AbstractWidget> list, net.minecraft.client.input.CharacterEvent event) {
        for (AbstractWidget row : list) {
            if (row instanceof GlassyTreeButton tree && tree.isExpanded()) {
                if (charRecursive(tree.getChildren(), event)) return true;
            }
            if (row.isFocused() && row.charTyped(event)) return true;
        }
        return false;
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.input.MouseButtonEvent event, boolean doubleClick) {
        if (!isMouseOver(event.x(), event.y())) return false;
        if (clickRecursive(rows, event, doubleClick)) {
            this.setFocused(true);
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(net.minecraft.client.input.MouseButtonEvent event, double deltaX, double deltaY) {
        if (dragRecursive(rows, event, deltaX, deltaY)) return true;
        return super.mouseDragged(event, deltaX, deltaY);
    }

    private boolean dragRecursive(List<AbstractWidget> list, net.minecraft.client.input.MouseButtonEvent event, double dx, double dy) {
        for (AbstractWidget row : list) {
            if (row instanceof GlassyTreeButton tree && tree.isExpanded()) {
                if (dragRecursive(tree.getChildren(), event, dx, dy)) return true;
            }
            if (row.mouseDragged(event, dx, dy)) return true;
        }
        return false;
    }

    private boolean clickRecursive(List<AbstractWidget> list, net.minecraft.client.input.MouseButtonEvent event, boolean dc) {
        for (AbstractWidget row : list) {
            if (row instanceof GlassyTreeButton tree && tree.isExpanded()) {
                if (clickRecursive(tree.getChildren(), event, dc)) return true;
            }
            if (row.mouseClicked(event, dc)) {
                this.rows.forEach(r -> r.setFocused(false));
                row.setFocused(true);
                return true;
            }
        }
        return false;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {}
}
