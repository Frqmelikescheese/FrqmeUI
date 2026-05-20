package frqme.isa.dev.frqmeui.client;

import frqme.isa.dev.frqmeui.client.gui.screens.FrqmeUIDemoScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class FrqmeuiClient implements ClientModInitializer {
    private static KeyMapping demoKey;

    @Override
    public void onInitializeClient() {
    }
}
