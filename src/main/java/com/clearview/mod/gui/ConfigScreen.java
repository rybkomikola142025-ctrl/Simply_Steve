package com.clearview.mod.gui;

import com.clearview.mod.config.ClearViewConfig;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.options.AoOption;
import net.minecraft.client.options.CloudRenderMode;
import net.minecraft.client.options.ParticlesOption;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.LiteralText;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class ConfigScreen extends Screen {
    private static final int[] PRESETS = {4, 6, 8, 12, 16, 24, 32};

    public ConfigScreen() {
        super(new LiteralText("ClearView"));
    }

    @Override
    protected void init() {
        ClearViewConfig c = ClearViewConfig.INSTANCE;
        int left = width / 2 - 154;
        int right = width / 2 + 4;
        int y = height / 8;
        addButton(new ButtonWidget(left, y, 150, 20, "Distance: " + c.renderDistance, b -> {
            int next = PRESETS[0];
            for (int p : PRESETS) {
                if (p > c.renderDistance) { next = p; break; }
            }
            c.renderDistance = next;
            minecraft.options.viewDistance = next;
            b.setMessage("Distance: " + next);
        }));
        toggle(right, y, "Mob AI saver", () -> c.mobAiThrottle, v -> c.mobAiThrottle = v);
        toggle(left, y + 24, "Hide far mobs", () -> c.cullFar, v -> c.cullFar = v);
        toggle(right, y + 24, "Hide behind walls", () -> c.cullHidden, v -> c.cullHidden = v);
        toggle(left, y + 48, "30 FPS in menus", () -> c.menuFpsLimit, v -> c.menuFpsLimit = v);
        toggle(right, y + 48, "No animations", () -> c.noAnimations, v -> c.noAnimations = v);
        toggle(left, y + 72, "No rain/snow", () -> c.noWeather, v -> c.noWeather = v);
        toggle(right, y + 72, "Auto FPS", () -> c.autoFps, v -> c.autoFps = v);
        addButton(new ButtonWidget(left, y + 96, 150, 20, "Phone mode", b -> phoneMode()));
        addButton(new ButtonWidget(right, y + 96, 150, 20, "Done", b -> onClose()));
    }

    private void toggle(int x, int y, String name, BooleanSupplier get, Consumer<Boolean> set) {
        addButton(new ButtonWidget(x, y, 150, 20, label(name, get.getAsBoolean()), b -> {
            set.accept(!get.getAsBoolean());
            b.setMessage(label(name, get.getAsBoolean()));
        }));
    }

    private static String label(String name, boolean on) {
        return name + ": " + (on ? "ON" : "OFF");
    }

    private void phoneMode() {
        ClearViewConfig c = ClearViewConfig.INSTANCE;
        c.renderDistance = 6;
        c.mobAiThrottle = true;
        c.cullFar = true;
        c.menuFpsLimit = true;
        minecraft.options.viewDistance = 6;
        minecraft.options.fancyGraphics = false;
        minecraft.options.entityShadows = false;
        minecraft.options.cloudRenderMode = CloudRenderMode.OFF;
        minecraft.options.particles = ParticlesOption.MINIMAL;
        minecraft.options.ao = AoOption.OFF;
        minecraft.worldRenderer.reload();
        onClose();
    }

    @Override
    public void onClose() {
        ClearViewConfig.INSTANCE.save();
        minecraft.options.write();
        minecraft.openScreen(null);
    }
}
