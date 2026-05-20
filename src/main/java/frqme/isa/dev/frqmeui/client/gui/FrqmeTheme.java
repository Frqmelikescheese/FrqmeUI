package frqme.isa.dev.frqmeui.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class FrqmeTheme {
    public float panelOpacity = 0.85f;
    public boolean enableBlur = true;
    public float blurRadius = 12.0f;
    public boolean enableDimming = true;
    public int accentColor = 0xFF3570C2; 
    
    // Core Palette
    public final int PANEL_BG = 0xFA151515; 
    public final int PANEL_BORDER = 0x22FFFFFF;
    public final int PANEL_HEADER_BG = 0xFF1C1C1C;
    public final int ROW_HOVER_BG = 0x20FFFFFF;
    
    public final int CONTROL_BG = 0x40252525;
    public final int CONTROL_BG_HOVER = 0x60353535;
    public final int CONTROL_BG_DISABLED = 0x20101010;
    public final int CONTROL_BORDER = 0x20FFFFFF;
    public final int CONTROL_BORDER_HOVER = 0x40FFFFFF;
    
    public final int TEXT = 0xFFE0E0E0;
    public final int TEXT_MUTED = 0xFF909090;
    public final int TEXT_SUBTLE = 0xFF808080;
    
    public final int ACCENT = 0xFF4C8CFF;
    public final int ACCENT_DIM = 0x804C8CFF;
    
    public int getPanelBackground() {
        int a = (int)(panelOpacity * 255);
        return (a << 24) | 0x151515;
    }

    public static FrqmeTheme current = new FrqmeTheme();
}
