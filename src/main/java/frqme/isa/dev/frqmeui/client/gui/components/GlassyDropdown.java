package frqme.isa.dev.frqmeui.client.gui.components;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
import frqme.isa.dev.frqmeui.client.gui.util.GlassyOverlayManager;
import frqme.isa.dev.frqmeui.client.gui.util.RenderUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

@Environment(EnvType.CLIENT)
public class GlassyDropdown<T> extends AbstractWidget implements GlassyOverlayManager.Overlay {
    private final List<T> values;
    private final Function<T, Component> labeler;
    private final Consumer<T> onChanged;
    private T selectedValue;
    
    private boolean expanded;
    private float visualProgress;
    private long lastUpdate;
    private static final float ANIM_SPEED = 0.012f;

    public GlassyDropdown(int x, int y, int width, int height, Component message, List<T> values, T initialValue, Function<T, Component> labeler, Consumer<T> onChanged) {
        super(x, y, width, height, message);
        this.values = values;
        this.selectedValue = initialValue;
        this.labeler = labeler;
        this.onChanged = onChanged;
        this.lastUpdate = System.currentTimeMillis();
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (this.active && this.visible && event.button() == 0 && this.isMouseOver(event.x(), event.y())) {
            if (expanded) {
                close();
            } else {
                open();
            }
            this.playDownSound(Minecraft.getInstance().getSoundManager());
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    private void open() {
        GlassyOverlayManager.clear(); // Close others
        this.expanded = true;
        GlassyOverlayManager.addOverlay(this);
    }

    private void close() {
        this.expanded = false;
        GlassyOverlayManager.removeOverlay(this);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!expanded) return false;
        
        int listY = getY() + getHeight() + 2;
        int entryH = 16;
        int visibleCount = Math.min(values.size(), 8);
        int listH = visibleCount * entryH + 4;

        if (mouseX >= getX() && mouseX <= getX() + getWidth() && mouseY >= listY && mouseY <= listY + listH) {
            int index = (int) ((mouseY - listY - 2) / entryH);
            if (index >= 0 && index < values.size()) {
                selectedValue = values.get(index);
                if (onChanged != null) onChanged.accept(selectedValue);
            }
            close();
            return true;
        }
        
        close();
        return true; // Consume click to close
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        tickAnimation();
        int bg = this.isHovered() ? FrqmeTheme.current.CONTROL_BG_HOVER : FrqmeTheme.current.CONTROL_BG;
        int border = this.isHovered() ? FrqmeTheme.current.CONTROL_BORDER_HOVER : FrqmeTheme.current.CONTROL_BORDER;
        RenderUtils.fillRoundedRect(graphics, getX(), getY(), getWidth(), getHeight(), 2, bg);
        graphics.renderOutline(getX(), getY(), getWidth(), getHeight(), border);
        drawCaret(graphics, getX() + getWidth() - 12, getY() + (getHeight() - 4) / 2, 0xCCFFFFFF, expanded);
        graphics.drawString(Minecraft.getInstance().font, labeler.apply(selectedValue), getX() + 6, getY() + (getHeight() - 8) / 2, FrqmeTheme.current.TEXT, false);
    }

    @Override
    public void renderOverlay(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (visualProgress <= 0.01f) return;
        int x = getX();
        int y = getY() + getHeight() + 2;
        int w = getWidth();
        int entryH = 16;
        int visibleCount = Math.min(values.size(), 8);
        int totalH = (int) (visualProgress * (visibleCount * entryH + 4));

        RenderUtils.drawShadow(graphics, x, y, w, totalH, 4);
        graphics.fill(x, y, x + w, y + totalH, FrqmeTheme.current.PANEL_BG);
        graphics.renderOutline(x, y, w, totalH, FrqmeTheme.current.PANEL_BORDER);

        if (visualProgress > 0.9f) {
            graphics.enableScissor(x, y, x + w, y + totalH);
            for (int i = 0; i < values.size(); i++) {
                int entryY = y + 2 + i * entryH;
                if (entryY + entryH > y + totalH) break;
                if (mouseX >= x && mouseX <= x + w && mouseY >= entryY && mouseY <= entryY + entryH) {
                    graphics.fill(x + 1, entryY, x + w - 1, entryY + entryH, FrqmeTheme.current.ROW_HOVER_BG);
                }
                if (values.get(i).equals(selectedValue)) {
                    graphics.fill(x + 1, entryY, x + 3, entryY + entryH, FrqmeTheme.current.accentColor);
                }
                graphics.drawString(Minecraft.getInstance().font, labeler.apply(values.get(i)), x + 6, entryY + (entryH - 8) / 2, FrqmeTheme.current.TEXT, false);
            }
            graphics.disableScissor();
        }
    }

    private void drawCaret(GuiGraphics g, int x, int y, int color, boolean up) {
        if (up) {
            g.fill(x + 2, y, x + 3, y + 1, color);
            g.fill(x + 1, y + 1, x + 4, y + 2, color);
            g.fill(x, y + 2, x + 5, y + 3, color);
        } else {
            g.fill(x, y, x + 5, y + 1, color);
            g.fill(x + 1, y + 1, x + 4, y + 2, color);
            g.fill(x + 2, y + 2, x + 3, y + 3, color);
        }
    }

    private void tickAnimation() {
        long now = System.currentTimeMillis();
        long delta = now - lastUpdate;
        lastUpdate = now;
        float target = expanded ? 1.0f : 0.0f;
        visualProgress = Mth.clamp(visualProgress + (target - visualProgress) * delta * ANIM_SPEED * 10, 0, 1);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }
}
