package frqme.isa.dev.frqmeui.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class FrqmeConfig {
    // Configurable visual properties
    public static float panelOpacity = 0.7f;
    public static boolean enableBlur = true;
    public static boolean enableDimming = true;
    public static int primaryColor = 0xFF4C8CFF;
    
    // Style settings (could be extended further)
    public static int borderRadius = 2;
    
    public static int getPrimaryColor(int alpha) {
        return (alpha << 24) | (primaryColor & 0xFFFFFF);
    }

    public static int getPanelBackground() {
        int a = (int)(panelOpacity * 255);
        return (a << 24) | 0x202020;
    }
}
