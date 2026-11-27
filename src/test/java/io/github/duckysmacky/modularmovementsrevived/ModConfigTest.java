package io.github.duckysmacky.modularmovementsrevived;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import static org.junit.Assert.*;

public class ModConfigTest {

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    private static String read(File file) throws Exception {
        return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
    }

    private static void write(File file, String content) throws Exception {
        Files.write(file.toPath(), content.getBytes(StandardCharsets.UTF_8));
    }

    @Test
    public void missingFileIsCreatedWithDefaults() throws Exception {
        File file = new File(folder.getRoot(), "modular_movement_config.toml");

        ModConfig config = ModConfig.load(file);
        String content = read(file);

        assertTrue(content.contains("[lean]"));
        assertTrue(content.contains("[cooldown]"));
        assertFalse(content.contains("version"));

        assertFalse(config.lean.autoHold);
        assertEquals(1.0f, config.slide.maxForce, 0f);
        assertEquals(0.75f, config.cooldown.sitCooldown, 0f);

        ModConfig reloaded = ModConfig.load(file);
        assertEquals(190f, reloaded.crawl.blockAngle, 0f);
        assertTrue(reloaded.sit.autoHold);
    }

    @Test
    public void customValuesAreLoadedAndMissingKeysAdded() throws Exception {
        File file = folder.newFile("modular_movement_config.toml");
        write(file, "# user comment\n[lean]\nautoHold = true\n\n[slide]\nmaxForce = 2\n\n[crawl]\nblockAngle = 90.5\n");

        ModConfig config = ModConfig.load(file);
        String content = read(file);

        assertTrue(config.lean.autoHold);
        assertEquals(2f, config.slide.maxForce, 0f);
        assertEquals(90.5f, config.crawl.blockAngle, 0f);
        assertTrue(config.slide.enable);

        assertTrue(content.contains("[cooldown]"));
        assertTrue(content.contains("mouseCorrection"));
        assertTrue(content.contains("# user comment"));
    }

    @Test
    public void malformedFileThrowsAndStaysUntouched() throws Exception {
        File file = folder.newFile("modular_movement_config.toml");
        String broken = "[lean\nautoHold = yes\n";
        write(file, broken);

        try {
            ModConfig.load(file);
            fail("Expected parse error");
        } catch (Exception expected) {
        }

        assertEquals(broken, read(file));
    }

    @Test
    public void wrongValueTypeThrows() throws Exception {
        File file = folder.newFile("modular_movement_config.toml");
        write(file, "[lean]\nautoHold = \"yes\"\n");

        try {
            ModConfig.load(file);
            fail("Expected type error");
        } catch (Exception expected) {
        }
    }
}
