package dev.lumenmc.autorun;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ConfigMigrationTest {

	@Test
	void copiesLegacyOnceAndKeepsOld(@TempDir Path dir) throws Exception {
		Files.writeString(dir.resolve("autorun.properties"), "doubleTapMs=450\n");
		assertTrue(ConfigMigration.migrateLegacyConfig(dir.toFile()));
		assertEquals("doubleTapMs=450\n", Files.readString(dir.resolve("lumenautorun.properties")));
		assertTrue(new File(dir.toFile(), "autorun.properties").exists());
	}

	@Test
	void doesNotOverwriteExistingNewConfig(@TempDir Path dir) throws Exception {
		Files.writeString(dir.resolve("autorun.properties"), "old\n");
		Files.writeString(dir.resolve("lumenautorun.properties"), "new\n");
		assertFalse(ConfigMigration.migrateLegacyConfig(dir.toFile()));
		assertEquals("new\n", Files.readString(dir.resolve("lumenautorun.properties")));
	}

	@Test
	void noLegacyNoop(@TempDir Path dir) {
		assertFalse(ConfigMigration.migrateLegacyConfig(dir.toFile()));
	}
}
