package frqme.isa.dev.frqmeui.client.gui.screens;

import frqme.isa.dev.frqmeui.client.gui.GlassyTheme;
import frqme.isa.dev.frqmeui.client.gui.util.GlassyOverlayManager;
import frqme.isa.dev.frqmeui.client.gui.util.RenderUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

@Environment(EnvType.CLIENT)
public abstract class GlassyScreen extends Screen {
    protected GlassyScreen(Component title) {
        super(title);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        GlassyOverlayManager.renderAll(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        // Simple background dimming
        guiGraphics.fill(0, 0, this.width, this.height, 0x40000000);
    }

    protected void drawGlassyPanel(GuiGraphics graphics, int x, int y, int w, int h, String title) {
        RenderUtils.drawShadow(graphics, x, y, w, h, 6);
        RenderUtils.fillRoundedRect(graphics, x, y, w, h, GlassyTheme.get().cornerRadius, GlassyTheme.get().panelBackgroundColor);
        graphics.renderOutline(x, y, w, h, GlassyTheme.get().borderColor);

        if (title != null) {
            graphics.fill(x, y, x + w, y + 24, 0x20FFFFFF);
            graphics.hLine(x, x + w, y + 24, GlassyTheme.get().borderColor);
            graphics.drawString(this.font, title, x + 12, y + (24 - 8) / 2, GlassyTheme.get().textColor, false);
        }
    }
}
