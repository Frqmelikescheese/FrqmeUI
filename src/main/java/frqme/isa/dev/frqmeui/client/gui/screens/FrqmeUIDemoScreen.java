package frqme.isa.dev.frqmeui.client.gui.screens;

import frqme.isa.dev.frqmeui.client.gui.FrqmeTheme;
import frqme.isa.dev.frqmeui.client.gui.components.*;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import java.util.List;

public class FrqmeUIDemoScreen extends GlassyScreen {
    private GlassySettingsList settingsList;

    public FrqmeUIDemoScreen() {
        super(Component.literal("FrqmeUI Pro Demo"));
    }

    @Override
    protected void init() {
        int panelW = 340;
        int panelH = 280;
        int panelX = (this.width - panelW) / 2;
        int panelY = (this.height - panelH) / 2;

        settingsList = new GlassySettingsList(panelX + 10, panelY + 34, panelW - 20, panelH - 84);

        // --- SECTION: Visuals ---
        GlassyTreeButton visualTree = new GlassyTreeButton(0, 0, 0, 20, Component.literal("Visual Framework"), null);
        visualTree.addChild(new GlassySlider(0, 0, 0, 18, Component.literal("Glass Opacity"), FrqmeTheme.current.panelOpacity, 0.1, 1.0, (val) -> FrqmeTheme.current.panelOpacity = val.floatValue()));
        visualTree.addChild(new GlassyToggle(0, 0, 0, 18, Component.literal("Background Blur"), FrqmeTheme.current.enableBlur, (val) -> FrqmeTheme.current.enableBlur = val));
        visualTree.addChild(new GlassySlider(0, 0, 0, 18, Component.literal("Blur Radius"), FrqmeTheme.current.blurRadius, 1.0, 30.0, (val) -> FrqmeTheme.current.blurRadius = val.floatValue()));
        settingsList.addRow(visualTree);

        // --- Color & Branding ---
        GlassyTreeButton colorTree = new GlassyTreeButton(0, 0, 0, 20, Component.literal("Color & Branding"), null);
        colorTree.addChild(new GlassyColorPicker(0, 0, 0, 20, Component.literal("HSV Accent"), FrqmeTheme.current.accentColor, (col) -> FrqmeTheme.current.accentColor = col));
        colorTree.addChild(new GlassyDropdown<>(0, 0, 0, 20, Component.literal("UI Preset"), 
            List.of("Modern Dark", "Deep Ocean", "Crimson"), "Modern Dark", 
            Component::literal, (val) -> {
                if (val.equals("Deep Ocean")) FrqmeTheme.current.accentColor = 0xFF3570C2;
                if (val.equals("Crimson")) FrqmeTheme.current.accentColor = 0xFFC23535;
                if (val.equals("Modern Dark")) FrqmeTheme.current.accentColor = 0xFF4C8CFF;
            }));
        settingsList.addRow(colorTree);

        settingsList.addRow(new GlassyCategory(0, 0, 0, 20, Component.literal("Direct Inputs")));
        settingsList.addRow(new GlassyTextField(0, 0, 0, 20, Component.literal("Type something...")));

        this.addRenderableWidget(settingsList);

        // Footer Actions
        this.addRenderableWidget(new GlassyButton(panelX + 10, panelY + panelH - 40, 155, 20, Component.literal("Reset Defaults"), () -> {
            FrqmeTheme.current = new FrqmeTheme();
            this.rebuildWidgets();
        }));

        this.addRenderableWidget(new GlassyButton(panelX + 175, panelY + panelH - 40, 155, 20, Component.literal("Apply & Close"), this::onClose, GlassyButton.Style.PRIMARY));
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        
        int panelW = 340;
        int panelH = 280;
        int panelX = (this.width - panelW) / 2;
        int panelY = (this.height - panelH) / 2;
        
        this.drawGlassyPanel(guiGraphics, panelX, panelY, panelW, panelH, "Advanced Mod Settings");
    }
}
