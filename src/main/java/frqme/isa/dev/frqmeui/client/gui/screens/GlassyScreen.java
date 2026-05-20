package frqme.isa.dev.frqmeui.client.gui.screens;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
import frqme.isa.dev.frqmeui.client.gui.components.GlassyDropdown;
import frqme.isa.dev.frqmeui.client.gui.util.GlassyOverlayManager;
import frqme.isa.dev.frqmeui.client.gui.util.RenderUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.input.MouseButtonEvent;

@Environment(EnvType.CLIENT)
public abstract class GlassyScreen extends Screen {
    protected GlassyScreen(Component title) {
        super(title);
    }

    public int getScaledWidth() { return this.width; }
    public int getScaledHeight() { return this.height; }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (GlassyOverlayManager.handleMouseClick(event.x(), event.y(), event.button())) {
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double deltaX, double deltaY) {
        if (GlassyOverlayManager.handleMouseDrag(event.x(), event.y(), event.button(), deltaX, deltaY)) {
            return true;
        }
        return super.mouseDragged(event, deltaX, deltaY);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        GlassyOverlayManager.renderAll(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        if (FrqmeTheme.current.enableBlur) {
            this.renderBlurredBackground(guiGraphics);
        }
        if (FrqmeTheme.current.enableDimming) {
            guiGraphics.fill(0, 0, this.width, this.height, 0x8B000000);
        }
    }

    @Override
    public void removed() {
        GlassyOverlayManager.clear();
        super.removed();
    }

    protected void drawGlassyPanel(GuiGraphics graphics, int x, int y, int w, int h, String title) {
        RenderUtils.drawShadow(graphics, x, y, w, h, 6);
        RenderUtils.fillRoundedRect(graphics, x, y, w, h, 2, FrqmeTheme.current.getPanelBackground());
        graphics.renderOutline(x, y, w, h, FrqmeTheme.current.PANEL_BORDER);
        graphics.fillGradient(x, y, x + 2, y + h, FrqmeTheme.current.accentColor, 0x00000000);

        if (title != null) {
            graphics.fill(x, y, x + w, y + 24, FrqmeTheme.current.PANEL_HEADER_BG);
            graphics.hLine(x, x + w, y + 24, FrqmeTheme.current.PANEL_BORDER);
            graphics.drawString(this.font, title, x + 12, y + (24 - 8) / 2, FrqmeTheme.current.TEXT, false);
        }
    }
}
