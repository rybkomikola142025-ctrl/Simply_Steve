package com.clearview.mod;

import com.clearview.mod.config.ClearViewConfig;
import com.clearview.mod.gui.ConfigScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.FabricKeyBinding;
import net.fabricmc.fabric.api.client.keybinding.KeyBindingRegistry;
import net.fabricmc.fabric.api.event.client.ClientTickCallback;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class ClearViewClient implements ClientModInitializer {
    private boolean applied = false;

    @Override
    public void onInitializeClient() {
        FabricKeyBinding key = FabricKeyBinding.Builder.create(
                new Identifier("clearview", "config"), InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_O, "ClearView").build();
        KeyBindingRegistry.INSTANCE.addCategory("ClearView");
        KeyBindingRegistry.INSTANCE.register(key);

        ClientTickCallback.EVENT.register(client -> {
            if (!applied && client.options != null) {
                client.options.viewDistance = ClearViewConfig.INSTANCE.renderDistance;
                applied = true;
            }
            AutoFps.tick(client);
            if (key.isPressed() && client.currentScreen == null) {
                client.openScreen(new ConfigScreen());
            }
        });
    }
}
