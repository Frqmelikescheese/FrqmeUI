package frqme.isa.dev.frqmeui.client.gui;

public class GlassyTheme {
    // Colors in ARGB format
    public int panelBackgroundColor = 0x80000000; // 50% opacity black
    public int borderColor = 0xFFFFFFFF;
    public int textColor = 0xFFFFFFFF;
    public int buttonColor = 0x60000000;
    
    // Layout settings
    public int cornerRadius = 5;
    
    // Singleton access for mods
    private static final GlassyTheme INSTANCE = new GlassyTheme();
    public static GlassyTheme get() {
        return INSTANCE;
    }
}
