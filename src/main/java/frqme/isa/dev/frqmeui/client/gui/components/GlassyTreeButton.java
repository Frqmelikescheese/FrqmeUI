package frqme.isa.dev.frqmeui.client.gui.components;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
import frqme.isa.dev.frqmeui.client.gui.util.RenderUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

@Environment(EnvType.CLIENT)
public class GlassyTreeButton extends AbstractWidget {
    private final List<AbstractWidget> children = new ArrayList<>();
    private boolean expanded;
    private final Runnable onPress;

    public GlassyTreeButton(int x, int y, int width, int height, Component message, Runnable onPress) {
        super(x, y, width, height, message);
        this.onPress = onPress;
    }

    public void addChild(AbstractWidget widget) {
        this.children.add(widget);
        widget.visible = expanded;
    }

    public boolean isExpanded() {
        return expanded;
    }

    public List<AbstractWidget> getChildren() {
        return children;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (this.active && this.visible && event.button() == 0 && isMouseOver(event.x(), event.y())) {
            // Check if clicked the arrow area (left side)
            if (event.x() < getX() + 14) {
                this.expanded = !this.expanded;
                for (AbstractWidget child : children) child.visible = expanded;
                this.playDownSound(Minecraft.getInstance().getSoundManager());
                return true;
            }
            if (onPress != null) onPress.run();
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int x = getX();
        int y = getY();
        int w = getWidth();
        int h = getHeight();

        if (isHovered()) {
            graphics.fill(x, y, x + w, y + h, 0x15FFFFFF);
        }

        // Arrow
        drawArrow(graphics, x + 4, y + (h - 6) / 2, 0xCCFFFFFF, expanded);
        
        graphics.drawString(Minecraft.getInstance().font, getMessage(), x + 16, y + (h - 8) / 2, FrqmeTheme.current.TEXT, false);
    }

    private void drawArrow(GuiGraphics g, int x, int y, int color, boolean down) {
        if (down) {
            g.fill(x, y + 1, x + 5, y + 2, color);
            g.fill(x + 1, y + 2, x + 4, y + 3, color);
            g.fill(x + 2, y + 3, x + 3, y + 4, color);
        } else {
            g.fill(x + 1, y, x + 2, y + 5, color);
            g.fill(x + 2, y + 1, x + 3, y + 4, color);
            g.fill(x + 3, y + 2, x + 4, y + 3, color);
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }

    public int getTotalHeight() {
        int h = getHeight();
        if (expanded) {
            for (AbstractWidget child : children) {
                if (child instanceof GlassyTreeButton tree) h += tree.getTotalHeight();
                else h += child.getHeight();
            }
        }
        return h;
    }
}
