package dev.lumenmc.autorun;

import java.io.File;
import java.io.IOException;

/** Kept free of Fabric classes so it can be unit tested. */
public final class ConfigMigration {

	private ConfigMigration() {
	}

	/**
	 * One-time migration from the pre-rename config (autorun.properties). Copies, never
	 * deletes, and only when the new file does not exist yet.
	 *
	 * @return true if the legacy file was copied
	 */
	public static boolean migrateLegacyConfig(File configDir) {
		File legacy = new File(configDir, "autorun.properties");
		File current = new File(configDir, "lumenautorun.properties");
		if (current.exists() || !legacy.isFile()) {
			return false;
		}
		try {
			java.nio.file.Files.copy(legacy.toPath(), current.toPath());
			return true;
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		}
	}
}
