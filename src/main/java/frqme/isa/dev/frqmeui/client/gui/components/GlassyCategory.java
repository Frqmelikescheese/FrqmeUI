package frqme.isa.dev.frqmeui.client.gui.components;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;

@Environment(EnvType.CLIENT)
public class GlassyCategory extends AbstractWidget {
    public GlassyCategory(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
        this.active = false;
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(getX(), getY() + getHeight() - 1, getX() + getWidth(), getY() + getHeight(), FrqmeTheme.current.PANEL_BORDER);
        graphics.drawString(Minecraft.getInstance().font, getMessage(), getX() + 2, getY() + (getHeight() - 8) / 2, FrqmeTheme.current.TEXT_MUTED, false);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {}
}
