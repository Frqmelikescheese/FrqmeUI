package frqme.isa.dev.frqmeui.client.gui.components;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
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

import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class GlassyToggle extends AbstractWidget {
    private final Consumer<Boolean> onChanged;
    private boolean value;
    private float visualProgress;
    private long lastUpdate;
    private static final float ANIM_SPEED = 0.008f; // Progress per ms

    public GlassyToggle(int x, int y, int width, int height, Component message, boolean initialValue, Consumer<Boolean> onChanged) {
        super(x, y, width, height, message);
        this.value = initialValue;
        this.visualProgress = initialValue ? 1.0f : 0.0f;
        this.onChanged = onChanged;
        this.lastUpdate = System.currentTimeMillis();
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (this.active && this.visible && event.button() == 0 && this.isMouseOver(event.x(), event.y())) {
            this.value = !this.value;
            if (this.onChanged != null) {
                this.onChanged.accept(this.value);
            }
            this.playDownSound(Minecraft.getInstance().getSoundManager());
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        tickAnimation();

        int x = this.getX();
        int y = this.getY();
        int w = this.getWidth();
        int h = this.getHeight();

        // Background
        int offBg = this.isHovered() ? 0x50FF5555 : 0x40FF5555;
        int onBg = this.isHovered() ? 0x5055FF55 : 0x4055FF55;
        
        if (!this.active) {
            offBg = 0x20808080;
            onBg = 0x20808080;
        }

        int bg = lerpColor(offBg, onBg, visualProgress);
        int border = this.isHovered() ? FrqmeTheme.current.CONTROL_BORDER_HOVER : FrqmeTheme.current.CONTROL_BORDER;

        guiGraphics.fill(x, y, x + w, y + h, bg);
        guiGraphics.renderOutline(x, y, w, h, border);

        // Knob/Slide indicator
        int knobSize = h - 4;
        int knobX = x + 2 + (int) (visualProgress * (w - knobSize - 4));
        int knobY = y + 2;
        
        int knobColor = this.active ? 0xCCFFFFFF : 0x80FFFFFF;
        guiGraphics.fill(knobX, knobY, knobX + knobSize, knobY + knobSize, knobColor);

        // Text
        Font font = Minecraft.getInstance().font;
        String label = this.value ? "ON" : "OFF";
        int textColor = this.active ? FrqmeTheme.current.TEXT : FrqmeTheme.current.TEXT_SUBTLE;
        
        // Render text on the side opposite to the knob
        int textX = x + (this.value ? 6 : w - font.width(label) - 6);
        guiGraphics.drawString(font, label, textX, y + (h - 8) / 2, textColor, false);
    }

    private void tickAnimation() {
        long now = System.currentTimeMillis();
        long delta = now - lastUpdate;
        lastUpdate = now;

        float target = value ? 1.0f : 0.0f;
        if (visualProgress < target) {
            visualProgress = Math.min(target, visualProgress + delta * ANIM_SPEED);
        } else if (visualProgress > target) {
            visualProgress = Math.max(target, visualProgress - delta * ANIM_SPEED);
        }
    }

    private int lerpColor(int from, int to, float delta) {
        int a1 = (from >> 24) & 0xFF;
        int r1 = (from >> 16) & 0xFF;
        int g1 = (from >> 8) & 0xFF;
        int b1 = from & 0xFF;

        int a2 = (to >> 24) & 0xFF;
        int r2 = (to >> 16) & 0xFF;
        int g2 = (to >> 8) & 0xFF;
        int b2 = to & 0xFF;

        int a = (int) Mth.lerp(delta, a1, a2);
        int r = (int) Mth.lerp(delta, r1, r2);
        int g = (int) Mth.lerp(delta, g1, g2);
        int b = (int) Mth.lerp(delta, b1, b2);

        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }
}
