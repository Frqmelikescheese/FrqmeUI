package frqme.isa.dev.frqmeui.client.gui.components;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
import frqme.isa.dev.frqmeui.client.gui.util.GlassyOverlayManager;
import frqme.isa.dev.frqmeui.client.gui.util.RenderUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import java.awt.Color;
import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class GlassyColorPicker extends AbstractWidget implements GlassyOverlayManager.Overlay {
    private int color;
    private final Consumer<Integer> onChanged;
    private boolean expanded;
    private float h, s, v;

    public GlassyColorPicker(int x, int y, int width, int height, Component message, int initialColor, Consumer<Integer> onChanged) {
        super(x, y, width, height, message);
        this.color = initialColor;
        this.onChanged = onChanged;
        updateHSV();
    }

    private void updateHSV() {
        float[] hsv = new float[3];
        Color.RGBtoHSB((color >> 16) & 0xFF, (color >> 8) & 0xFF, color & 0xFF, hsv);
        this.h = hsv[0];
        this.s = hsv[1];
        this.v = hsv[2];
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (this.active && this.visible && event.button() == 0 && this.isMouseOver(event.x(), event.y())) {
            this.setFocused(true);
            if (expanded) close(); else open();
            this.playDownSound(Minecraft.getInstance().getSoundManager());
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    private void open() {
        GlassyOverlayManager.clear();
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
        if (handlePicking(mouseX, mouseY)) return true;
        close();
        return true;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (!expanded || button != 0) return false;
        return handlePicking(mouseX, mouseY);
    }

    private boolean handlePicking(double mouseX, double mouseY) {
        int px = getX();
        int py = getY() + getHeight() + 2;

        // Saturation/Value area
        if (mouseX >= px + 4 && mouseX <= px + 4 + 80 && mouseY >= py + 4 && mouseY <= py + 4 + 80) {
            this.s = Mth.clamp((float) (mouseX - (px + 4)) / 80f, 0, 1);
            this.v = Mth.clamp(1.0f - (float) (mouseY - (py + 4)) / 80f, 0, 1);
            updateColor();
            return true;
        }
        
        // Hue bar
        if (mouseX >= px + 88 && mouseX <= px + 88 + 8 && mouseY >= py + 4 && mouseY <= py + 4 + 80) {
            this.h = Mth.clamp((float) (mouseY - (py + 4)) / 80f, 0, 1);
            updateColor();
            return true;
        }

        return mouseX >= px && mouseX <= px + 100 && mouseY >= py && mouseY <= py + 90;
    }

    private void updateColor() {
        this.color = Color.HSBtoRGB(h, s, v) | 0xFF000000;
        if (onChanged != null) onChanged.accept(this.color);
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int x = getX();
        int y = getY();
        int w = getWidth();
        int h = getHeight();
        int border = isHovered() ? FrqmeTheme.current.CONTROL_BORDER_HOVER : FrqmeTheme.current.CONTROL_BORDER;
        graphics.fill(x, y, x + w, y + h, FrqmeTheme.current.CONTROL_BG);
        graphics.renderOutline(x, y, w, h, border);
        graphics.fill(x + 4, y + 4, x + h - 4, y + h - 4, color | 0xFF000000);
        graphics.renderOutline(x + 4, y + 4, h - 8, h - 8, 0xFFFFFFFF);
        graphics.drawString(Minecraft.getInstance().font, getMessage(), x + h + 2, y + (h - 8) / 2, FrqmeTheme.current.TEXT, false);
    }

    @Override
    public void renderOverlay(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (!expanded) return;
        int px = getX();
        int py = getY() + getHeight() + 2;
        int pw = 100;
        int ph = 90;

        RenderUtils.drawShadow(graphics, px, py, pw, ph, 4);
        graphics.fill(px, py, px + pw, py + ph, FrqmeTheme.current.PANEL_BG);
        graphics.renderOutline(px, py, pw, ph, FrqmeTheme.current.PANEL_BORDER);

        // Render S/V square (simplified with small fills for performance/logic)
        for (int j = 0; j < 80; j += 2) {
            for (int i = 0; i < 80; i += 2) {
                float fs = i / 80f;
                float fv = 1.0f - (j / 80f);
                graphics.fill(px + 4 + i, py + 4 + j, px + 4 + i + 2, py + 4 + j + 2, Color.HSBtoRGB(h, fs, fv) | 0xFF000000);
            }
        }
        
        // Hue bar
        for (int j = 0; j < 80; j++) {
            graphics.fill(px + 88, py + 4 + j, px + 96, py + 5 + j, Color.HSBtoRGB(j / 80f, 1, 1) | 0xFF000000);
        }

        // Indicators
        int ix = px + 4 + (int)(s * 80);
        int iy = py + 4 + (int)((1.0f - v) * 80);
        graphics.renderOutline(ix - 2, iy - 2, 4, 4, 0xFFFFFFFF);

        int hiy = py + 4 + (int)(h * 80);
        graphics.fill(px + 87, hiy - 1, px + 97, hiy + 1, 0xFFFFFFFF);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }
}
