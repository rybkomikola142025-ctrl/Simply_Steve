package com.clearview.mod.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ClearViewConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public int renderDistance = 12;
    public boolean mobAiThrottle = true;
    public double throttleDistance = 48.0D;
    public int skipTicks = 3;
    public boolean cullFar = true;
    public double cullDistance = 32.0D;
    public boolean cullHidden = true;
    public boolean menuFpsLimit = true;
    public boolean noAnimations = true;
    public boolean noWeather = true;
    public boolean autoFps = false;

    public static final ClearViewConfig INSTANCE = load();

    private static Path path() {
        return FabricLoader.getInstance().getConfigDirectory().toPath().resolve("clearview.json");
    }

    private static ClearViewConfig load() {
        try (Reader r = Files.newBufferedReader(path(), StandardCharsets.UTF_8)) {
            ClearViewConfig c = GSON.fromJson(r, ClearViewConfig.class);
            if (c != null) return c;
        } catch (Exception ignored) {
        }
        return new ClearViewConfig();
    }

    public void save() {
        try (Writer w = Files.newBufferedWriter(path(), StandardCharsets.UTF_8)) {
            GSON.toJson(this, w);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
