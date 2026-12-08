package dev.lumenmc.autorun;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class SafetyTest {

	private static final Path MAIN = Path.of("src/main/java/dev/lumenmc/autorun");

	@Test
	void keyMappingNameIsTranslated() throws Exception {
		Matcher m = Pattern.compile("\"(key\\.[a-z.]*toggle)\"").matcher(Files.readString(MAIN.resolve("LumenAutorunMod.java")));
		assertTrue(m.find());
		for (String lang : new String[] {"en_us", "es_ar"}) {
			String json = Files.readString(Path.of("src/main/resources/assets/lumenautorun/lang/" + lang + ".json"));
			assertTrue(json.contains("\"" + m.group(1) + "\""), lang + " lacks " + m.group(1));
		}
	}

	@Test
	void autoRunStopsWhenAScreenOpensOrOnDisconnect() throws Exception {
		String source = Files.readString(MAIN.resolve("LumenAutorunMod.java"));
		assertTrue(source.contains("isAutoRunActive() && client.gui.screen() != null"));
		assertTrue(source.contains("ClientPlayConnectionEvents.DISCONNECT"));
	}

	@Test
	void autoJumpIsOnlyRestoredWhenWeChangedIt() {
		AutoJumpMemory memory = new AutoJumpMemory();
		assertNull(memory.release());
		memory.engage(false);
		assertEquals(Boolean.FALSE, memory.release());
		assertNull(memory.release());
	}

	@Test
	void releasingOneOfTwoHeldKeysDoesNotEndTheGuard() {
		assertTrue(ActivationGuard.stillHeld(true, false, false, false));
		assertFalse(ActivationGuard.stillHeld(false, false, false, false));
	}

	@Test
	void brokenConfigIsKeptNotCrashed(@TempDir Path dir) throws Exception {
		File file = dir.resolve("lumenautorun.properties").toFile();
		Files.writeString(file.toPath(), "alwaysSprint=\\uZZZZ\n");
		assertNull(ConfigFile.read(file));
		assertTrue(new File(file.getPath() + ".broken").isFile());
		Files.writeString(file.toPath(), "alwaysSprint=true\n");
		assertNotNull(ConfigFile.read(file));
	}
}
