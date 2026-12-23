package com.clearview.mod.gui;

import com.clearview.mod.config.ClearViewConfig;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.options.AoOption;
import net.minecraft.client.options.CloudRenderMode;
import net.minecraft.client.options.ParticlesOption;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.LiteralText;

public class ConfigScreen extends Screen {
    private static final int[] PRESETS = {4, 6, 8, 12, 16, 24, 32};

    public ConfigScreen() {
        super(new LiteralText("ClearView"));
    }

    @Override
    protected void init() {
        ClearViewConfig c = ClearViewConfig.INSTANCE;
        int x = width / 2 - 100;
        int y = height / 8;
        addButton(new ButtonWidget(x, y, 200, 20, "Render distance: " + c.renderDistance, b -> {
            int next = PRESETS[0];
            for (int p : PRESETS) {
                if (p > c.renderDistance) { next = p; break; }
            }
            c.renderDistance = next;
            minecraft.options.viewDistance = next;
            b.setMessage("Render distance: " + next);
        }));
        addButton(new ButtonWidget(x, y + 24, 200, 20, "Mob AI throttle: " + c.mobAiThrottle, b -> {
            c.mobAiThrottle = !c.mobAiThrottle;
            b.setMessage("Mob AI throttle: " + c.mobAiThrottle);
        }));
        addButton(new ButtonWidget(x, y + 48, 200, 20, "Hide far mobs/items: " + c.cullFar, b -> {
            c.cullFar = !c.cullFar;
            b.setMessage("Hide far mobs/items: " + c.cullFar);
        }));
        addButton(new ButtonWidget(x, y + 72, 200, 20, "Hide mobs behind walls: " + c.cullHidden, b -> {
            c.cullHidden = !c.cullHidden;
            b.setMessage("Hide mobs behind walls: " + c.cullHidden);
        }));
        addButton(new ButtonWidget(x, y + 96, 200, 20, "30 FPS in menus: " + c.menuFpsLimit, b -> {
            c.menuFpsLimit = !c.menuFpsLimit;
            b.setMessage("30 FPS in menus: " + c.menuFpsLimit);
        }));
        addButton(new ButtonWidget(x, y + 120, 200, 20, "Phone mode", b -> phoneMode()));
        addButton(new ButtonWidget(x, y + 144, 200, 20, "Done", b -> onClose()));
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
