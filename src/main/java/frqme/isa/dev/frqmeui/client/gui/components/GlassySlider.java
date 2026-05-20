package frqme.isa.dev.frqmeui.client.gui.components;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class GlassySlider extends AbstractWidget {
    private final double min;
    private final double max;
    private double value;
    private final Consumer<Double> onChanged;

    public GlassySlider(int x, int y, int width, int height, Component message, double initialValue, double min, double max, Consumer<Double> onChanged) {
        super(x, y, width, height, message);
        this.min = min;
        this.max = max;
        this.value = (Mth.clamp(initialValue, min, max) - min) / (max - min);
        this.onChanged = onChanged;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (this.active && this.visible && event.button() == 0 && this.isMouseOver(event.x(), event.y())) {
            this.setFocused(true);
            this.setValueFromMouse(event.x());
            this.playDownSound(Minecraft.getInstance().getSoundManager());
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double deltaX, double deltaY) {
        if (this.active && this.visible && event.button() == 0) {
            this.setValueFromMouse(event.x());
            return true;
        }
        return false;
    }

    @Override
    protected void onDrag(MouseButtonEvent event, double deltaX, double deltaY) {
        this.setValueFromMouse(event.x());
    }

    private void setValueFromMouse(double mouseX) {
        this.value = Mth.clamp((mouseX - (getX() + 2)) / (getWidth() - 4), 0, 1);
        if (onChanged != null) {
            onChanged.accept(min + value * (max - min));
        }
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        int x = getX();
        int y = getY();
        int w = getWidth();
        int h = getHeight();

        // Track
        guiGraphics.fill(x, y + h / 2 - 1, x + w, y + h / 2 + 1, FrqmeTheme.current.CONTROL_BG);
        guiGraphics.renderOutline(x, y + h / 2 - 1, w, 2, FrqmeTheme.current.CONTROL_BORDER);

        // Knob
        int knobW = 4;
        int knobX = x + (int) (value * (w - knobW));
        int knobY = y + 2;
        int knobH = h - 4;

        int knobColor = this.isHovered() ? FrqmeTheme.current.ACCENT : FrqmeTheme.current.ACCENT_DIM;
        guiGraphics.fill(knobX, knobY, knobX + knobW, knobY + knobH, knobColor);
        guiGraphics.renderOutline(knobX, knobY, knobW, knobH, 0xCCFFFFFF);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }
}
