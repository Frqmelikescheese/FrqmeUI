package frqme.isa.dev.frqmeui.client.gui.util;

import net.minecraft.client.gui.GuiGraphics;
import java.util.ArrayList;
import java.util.List;

public class GlassyOverlayManager {
    public interface Overlay {
        void renderOverlay(GuiGraphics graphics, int mouseX, int mouseY, float partialTick);
        boolean mouseClicked(double mouseX, double mouseY, int button);
        default boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) { return false; }
    }

    private static final List<Overlay> overlays = new ArrayList<>();

    public static void addOverlay(Overlay overlay) {
        overlays.add(overlay);
    }

    public static void removeOverlay(Overlay overlay) {
        overlays.remove(overlay);
    }

    public static void clear() {
        overlays.clear();
    }

    public static void renderAll(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        for (Overlay overlay : overlays) {
            overlay.renderOverlay(graphics, mouseX, mouseY, partialTick);
        }
    }

    public static boolean handleMouseClick(double mouseX, double mouseY, int button) {
        // Reverse order for clicks (top-most first)
        for (int i = overlays.size() - 1; i >= 0; i--) {
            if (overlays.get(i).mouseClicked(mouseX, mouseY, button)) return true;
        }
        return false;
    }

    public static boolean handleMouseDrag(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        for (int i = overlays.size() - 1; i >= 0; i--) {
            if (overlays.get(i).mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) return true;
        }
        return false;
    }
}
