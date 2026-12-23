package com.clearview.mod.gui;

import com.clearview.mod.config.ClearViewConfig;
import net.minecraft.client.gui.screen.Screen;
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
        int y = height / 4;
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
        addButton(new ButtonWidget(x, y + 48, 200, 20, "Done", b -> onClose()));
    }

    @Override
    public void onClose() {
        ClearViewConfig.INSTANCE.save();
        minecraft.options.write();
        minecraft.openScreen(null);
    }
}
