package frqme.isa.dev.frqmeui.client.gui.util;

import net.minecraft.client.gui.GuiGraphics;

public class RenderUtils {
    /**
     * Draws a rounded rectangle by filling multiple segments.
     */
    public static void fillRoundedRect(GuiGraphics graphics, int x, int y, int w, int h, int radius, int color) {
        // Main body
        graphics.fill(x + radius, y, x + w - radius, y + h, color);
        // Left and Right bars
        graphics.fill(x, y + radius, x + radius, y + h - radius, color);
        graphics.fill(x + w - radius, y + radius, x + w, y + h - radius, color);
        
        // Corners (simplified for now with 1px approximation)
        // In a real prod lib, we would use a more precise method or a texture
        drawCorner(graphics, x, y, radius, radius, color, true, true);
        drawCorner(graphics, x + w - radius, y, radius, radius, color, false, true);
        drawCorner(graphics, x, y + h - radius, radius, radius, color, true, false);
        drawCorner(graphics, x + w - radius, y + h - radius, radius, radius, color, false, false);
    }

    private static void drawCorner(GuiGraphics graphics, int x, int y, int w, int h, int color, boolean left, boolean top) {
        // Very simple 2px radius approximation
        if (left && top) {
            graphics.fill(x + 1, y, x + 2, y + 1, color);
            graphics.fill(x, y + 1, x + 1, y + 2, color);
        } else if (!left && top) {
            graphics.fill(x, y, x + 1, y + 1, color);
            graphics.fill(x + 1, y + 1, x + 2, y + 2, color);
        } else if (left && !top) {
            graphics.fill(x, y, x + 1, y + 1, color);
            graphics.fill(x + 1, y + 1, x + 2, y + 2, color);
        } else {
            graphics.fill(x + 1, y + 1, x + 2, y + 2, color);
            graphics.fill(x, y, x + 1, y + 1, color);
        }
    }
    
    public static void drawShadow(GuiGraphics graphics, int x, int y, int w, int h, int strength) {
        for (int i = 1; i <= strength; i++) {
            int alpha = (strength - i + 1) * 5;
            int color = (alpha << 24);
            graphics.renderOutline(x - i, y - i, w + (i * 2), h + (i * 2), color);
        }
    }
}
