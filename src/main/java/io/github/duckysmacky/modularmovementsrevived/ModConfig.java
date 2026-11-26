package io.github.duckysmacky.modularmovementsrevived;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class ModConfig {

    public Lean lean = new Lean();
    public Slide slide = new Slide();

    public Sit sit = new Sit();
    public Crawl crawl = new Crawl();

    public Cooldown cooldown = new Cooldown();

    public static class Lean {
        public boolean autoHold = false;
        public boolean mouseCorrection = true;
        public boolean withGunsOnly = false;
    }

    public static class Slide {
        public boolean enable = true;
        public float maxForce = 1.0f;
    }

    public static class Sit {
        public boolean autoHold = true;
    }

    public static class Crawl {
        public boolean blockView = true;
        public float blockAngle = 190;
    }

    public static class Cooldown {
        public float sitCooldown = 0.75f;
        public float crawlCooldown = 0.75f;
        public float leanCooldown = 0f;
    }

    public String version = ModularMovementsRevived.MOD_VERSION;

    // Gson uses this constructor to keep defaults for fields missing from older configs.
    private ModConfig() {}

    public ModConfig(File configFile) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        ModularMovementsRevived.CONFIG = this;
        try {
            if (configFile.exists()) {
                try (Reader reader = new InputStreamReader(new FileInputStream(configFile), StandardCharsets.UTF_8)) {
                    ModConfig config = gson.fromJson(reader, ModConfig.class);
                    if (config != null) {
                        config.version = version;
                        ModularMovementsRevived.CONFIG = config;
                    }
                }
            } else {
                try (Writer writer = new OutputStreamWriter(new FileOutputStream(configFile), StandardCharsets.UTF_8)) {
                    gson.toJson(this, writer);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
