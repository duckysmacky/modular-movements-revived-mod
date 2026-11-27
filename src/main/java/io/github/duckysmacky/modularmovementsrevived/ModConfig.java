package io.github.duckysmacky.modularmovementsrevived;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.toml.TomlFormat;

import java.io.File;
import java.lang.reflect.Field;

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

    /**
     * Loads the config from a TOML file, writing defaults for any missing keys.
     * Throws if the file cannot be parsed or a value has the wrong type; the file is left untouched then.
     */
    public static ModConfig load(File file) throws Exception {
        ModConfig config = new ModConfig();

        try (CommentedFileConfig toml = CommentedFileConfig.builder(file, TomlFormat.instance()).preserveInsertionOrder().build()) {
            toml.load();

            for (Field section : ModConfig.class.getFields()) {
                Object sectionValue = section.get(config);

                for (Field option : section.getType().getFields()) {
                    String path = section.getName() + "." + option.getName();
                    Object value = toml.get(path);

                    if (value == null) {
                        toml.set(path, option.get(sectionValue));
                    } else if (option.getType() == float.class) {
                        option.setFloat(sectionValue, ((Number) value).floatValue());
                    } else {
                        option.set(sectionValue, value);
                    }
                }
            }

            toml.save();
        }

        return config;
    }
}
