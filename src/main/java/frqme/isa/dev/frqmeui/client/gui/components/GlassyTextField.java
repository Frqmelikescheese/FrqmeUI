package frqme.isa.dev.frqmeui.client.gui.components;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

@Environment(EnvType.CLIENT)
public class GlassyTextField extends EditBox {
    public GlassyTextField(int x, int y, int width, int height, Component message) {
        super(Minecraft.getInstance().font, x, y, width, height, message);
        this.setBordered(false);
    }

    @Override
    public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int bg = isFocused() ? FrqmeTheme.current.CONTROL_BG_HOVER : FrqmeTheme.current.CONTROL_BG;
        int border = isFocused() ? FrqmeTheme.current.accentColor : FrqmeTheme.current.CONTROL_BORDER;
        
        graphics.fill(getX(), getY(), getX() + getWidth(), getY() + getHeight(), bg);
        graphics.renderOutline(getX(), getY(), getWidth(), getHeight(), border);
        
        super.renderWidget(graphics, mouseX, mouseY, partialTick);
    }
}
