package com.clearview.mod;

import com.clearview.mod.config.ClearViewConfig;
import net.minecraft.client.MinecraftClient;

/** Lowers render distance to 8 when FPS stays low, restores it when there is headroom. */
public final class AutoFps {
    private static int ticks;
    private static int low;
    private static int high;

    public static void tick(MinecraftClient client) {
        ClearViewConfig c = ClearViewConfig.INSTANCE;
        if (!c.autoFps || client.world == null || client.currentScreen != null
                || !client.isWindowFocused() || ++ticks < 20) return;
        ticks = 0;
        int fps = MinecraftClient.getCurrentFps();
        boolean reduced = client.options.viewDistance < c.renderDistance;
        low = fps < 30 && client.options.viewDistance > 8 ? low + 1 : 0;
        high = fps > 50 && reduced ? high + 1 : 0;
        if (low >= 5) {
            client.options.viewDistance = 8;
            low = 0;
        } else if (high >= 30) {
            client.options.viewDistance = c.renderDistance;
            high = 0;
        }
    }
}
