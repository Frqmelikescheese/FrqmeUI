package frqme.isa.dev.frqmeui.client.gui.components;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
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

@Environment(EnvType.CLIENT)
public class GlassyButton extends AbstractWidget {
    private final Runnable onPress;
    private final Style style;
    private boolean pressedVisual;

    public enum Style {
        DEFAULT,
        PRIMARY,
        DANGER,
        GHOST
    }

    public GlassyButton(int x, int y, int width, int height, Component message, Runnable onPress) {
        this(x, y, width, height, message, onPress, Style.DEFAULT);
    }

    public GlassyButton(int x, int y, int width, int height, Component message, Runnable onPress, Style style) {
        super(x, y, width, height, message);
        this.onPress = onPress;
        this.style = style;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (this.active && this.visible && event.button() == 0 && this.isMouseOver(event.x(), event.y())) {
            this.pressedVisual = true;
            if (this.onPress != null) {
                this.onPress.run();
                return true;
            }
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (event.button() == 0) {
            this.pressedVisual = false;
        }
        return super.mouseReleased(event);
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        int x = this.getX();
        int y = this.getY();
        int w = this.getWidth();
        int h = this.getHeight();

        int bg;
        int border;

        if (!this.active) {
            bg = FrqmeTheme.current.CONTROL_BG_DISABLED;
            border = FrqmeTheme.current.CONTROL_BORDER;
        } else if (this.pressedVisual && this.isHovered()) {
            bg = getBgPressed();
            border = FrqmeTheme.current.CONTROL_BORDER_HOVER;
        } else if (this.isHovered()) {
            bg = getBgHover();
            border = FrqmeTheme.current.CONTROL_BORDER_HOVER;
        } else {
            bg = getBg();
            border = FrqmeTheme.current.CONTROL_BORDER;
        }

        if (this.style != Style.GHOST) {
            RenderUtils.fillRoundedRect(guiGraphics, x, y, w, h, 2, bg);
            guiGraphics.renderOutline(x, y, w, h, border);
            // Highlight
            guiGraphics.hLine(x + 1, x + w - 2, y + 1, 0x10FFFFFF);
        } else if (this.isHovered()) {
            guiGraphics.fill(x, y, x + w, y + h, 0x15FFFFFF);
        }

        Component msg = this.getMessage();
        if (msg != null) {
            Font font = Minecraft.getInstance().font;
            int textColor = this.active ? FrqmeTheme.current.TEXT : FrqmeTheme.current.TEXT_SUBTLE;
            if (this.style == Style.PRIMARY && this.active) textColor = 0xFFFFFFFF;
            guiGraphics.drawCenteredString(font, msg, x + (w / 2), y + (h - 8) / 2, textColor);
        }
    }

    private int getBg() {
        return switch (this.style) {
            case PRIMARY -> FrqmeTheme.current.accentColor & 0xAAFFFFFF;
            case DANGER -> 0x60FF4444;
            default -> FrqmeTheme.current.CONTROL_BG;
        };
    }

    private int getBgHover() {
        return switch (this.style) {
            case PRIMARY -> FrqmeTheme.current.accentColor;
            case DANGER -> 0x90FF4444;
            default -> FrqmeTheme.current.CONTROL_BG_HOVER;
        };
    }

    private int getBgPressed() {
        return switch (this.style) {
            case PRIMARY -> FrqmeTheme.current.accentColor | 0xFF000000;
            case DANGER -> 0xB0FF4444;
            default -> 0x8A303030;
        };
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }
}
