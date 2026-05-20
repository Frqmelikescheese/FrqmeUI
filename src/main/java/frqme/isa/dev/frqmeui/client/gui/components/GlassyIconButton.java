package frqme.isa.dev.frqmeui.client.gui.components;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

@Environment(EnvType.CLIENT)
public class GlassyIconButton extends GlassyButton {
    private final Identifier icon;
    private final int iconWidth;
    private final int iconHeight;

    public GlassyIconButton(int x, int y, int width, int height, Identifier icon, int iconWidth, int iconHeight, Runnable onPress) {
        super(x, y, width, height, Component.empty(), onPress);
        this.icon = icon;
        this.iconWidth = iconWidth;
        this.iconHeight = iconHeight;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
        
        int x = getX() + (getWidth() - iconWidth) / 2;
        int y = getY() + (getHeight() - iconHeight) / 2;
        
        // setColor is not available in GuiGraphics Mojang mappings, it's handled via RenderSystem if absolutely needed.
        guiGraphics.blit(icon, x, y, 0, 0, iconWidth, iconHeight, iconWidth, iconHeight);
    }
}
