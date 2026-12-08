package dev.lumenmc.autorun;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

/** Kept free of Fabric classes so it can be unit tested. */
final class ConfigFile {

	private ConfigFile() {
	}

	/** @return the properties, or null if the file is unreadable (it is copied to {@code <name>.broken}) */
	static Properties read(File file) {
		try (InputStream in = new FileInputStream(file)) {
			Properties properties = new Properties();
			properties.load(in);
			return properties;
		} catch (IOException | IllegalArgumentException e) {
			System.err.println("[LumenAutorun] Could not read " + file.getName() + ": " + e);
			try {
				Files.copy(file.toPath(), new File(file.getPath() + ".broken").toPath(), StandardCopyOption.REPLACE_EXISTING);
			} catch (IOException copyFailed) {
				System.err.println("[LumenAutorun] Could not keep a copy: " + copyFailed);
			}
			return null;
		}
	}
}
