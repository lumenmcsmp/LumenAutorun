package dev.lumenmc.autorun;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Input;

public class LumenAutorunMod implements ClientModInitializer {

	public static final String MODID = "lumenautorun";
	public static final File CFG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(),
			"lumenautorun.properties");

	public static boolean configAutoJump = true;
	public static boolean configPersistAutoRun = false;
	public static boolean configShowMessage = true;
	public static boolean configSprint = false;
	public static boolean configDoubleTap = true;
	public static int configDoubleTapMs = 300;

	public static boolean overrideForward = false;
	public static boolean overrideBackward = false;
	public static boolean overrideLeft = false;
	public static boolean overrideRight = false;
	public static boolean overrideSprint = false;

	private static final AutoJumpMemory autoJumpMemory = new AutoJumpMemory();

	/**
	 * To avoid immediate deactivation after activation, discard the initial
	 * direction inputs until they are released.
	 * 
	 * When true, ignore directional deactivation inputs
	 */
	private static boolean activating = false;

	private static final DoubleTap doubleTap = new DoubleTap();

	public static KeyMapping toggleAutoRunKey;

	@Override
	public void onInitializeClient() {
		ConfigMigration.migrateLegacyConfig(CFG_FILE.getParentFile());
		// Re-save so that new properties will appear in old config files, but never over a file we could not read
		if (loadConfig(CFG_FILE)) {
			saveConfig(CFG_FILE);
		}

		toggleAutoRunKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.autorun.toggle", // kept from upstream so existing bindings in options.txt survive
				InputConstants.Type.KEYBOARD,
				InputConstants.UNKNOWN.getValue(), // unbound by default; assigned in Controls
				KeyMapping.Category.MOVEMENT));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (toggleAutoRunKey.consumeClick()) {
				if (client.level == null || client.player == null) {
					continue;
				}
				if (isAutoRunActive()) {
					// One tap is enough to stop, even in double-tap mode
					doubleTap.reset();
					deactivateAutoRun(client);
				} else if (!configDoubleTap || doubleTap.press(System.currentTimeMillis(), configDoubleTapMs)) {
					activateAutoRun(client);
					activating = true;
				}
			}
		});

		// Deactivate when pressing the same or opposite auto-running direction
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			// Chat and the own inventory keep it going: vanilla releases the keys there, but the overrides are applied on
			// top of the (empty) key state, so the player keeps moving. Anything else, or death, stops it.
			Screen screen = client.gui.screen();
			if (isAutoRunActive() && !ScreenPolicy.keepsRunning(screen == null ? null : screen.getClass(),
					client.player != null && client.player.isDeadOrDying())) {
				deactivateAutoRun(client);
				return;
			}

			if (activating) {
				activating = ActivationGuard.stillHeld(
						overrideForward && client.options.keyUp.isDown(),
						overrideBackward && client.options.keyDown.isDown(),
						overrideLeft && client.options.keyLeft.isDown(),
						overrideRight && client.options.keyRight.isDown());
				return;
			}

			if ((overrideForward || overrideBackward)
					&& (client.options.keyUp.isDown() || client.options.keyDown.isDown())) {
				deactivateAutoRun(client);
			}
			if ((overrideLeft || overrideRight)
					&& (client.options.keyLeft.isDown() || client.options.keyRight.isDown())) {
				deactivateAutoRun(client);
			}
		});

		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> client.execute(() -> {
			if (!configPersistAutoRun && isAutoRunActive()) {
				deactivateAutoRun(client);
			}
		}));

		ClientEntityEvents.ENTITY_UNLOAD.register((entity, clientWorld) -> {
			if (!configPersistAutoRun && isAutoRunActive() && entity instanceof LocalPlayer) {
				deactivateAutoRun(Minecraft.getInstance());
			}
		});
	}

	private static boolean isAutoRunActive() {
		return overrideForward || overrideBackward || overrideLeft || overrideRight;
	}

	private static void activateAutoRun(Minecraft client) {
		if (configShowMessage) {
			client.player.sendOverlayMessage(
					Component.translatable("commands." + LumenAutorunMod.MODID + ".enable"));
		}

		if (configAutoJump) {
			autoJumpMemory.engage(client.options.autoJump().get());
			client.options.autoJump().set(true);
			client.options.broadcastOptions();
		}

		if (client.player.isSprinting() || configSprint) {
			overrideSprint = true;
		}
		Input input = client.player.input.keyPresses;
		if (!input.forward() && !input.backward() && !input.left() && !input.right()) {
			// Auto-Run forward if no movement key is pressed
			overrideForward = true;
			return;
		}
		// At least 1 movement key is pressed
		if (input.forward()) {
			overrideForward = true;
		}
		if (input.backward()) {
			overrideBackward = true;
		}
		if (input.left()) {
			overrideLeft = true;
		}
		if (input.right()) {
			overrideRight = true;
		}
	}

	private static void deactivateAutoRun(Minecraft client) {
		if (configShowMessage && client.player != null) {
			client.player.sendOverlayMessage(Component.translatable("commands." + LumenAutorunMod.MODID + ".disable"));
		}

		overrideForward = false;
		overrideBackward = false;
		overrideLeft = false;
		overrideRight = false;
		overrideSprint = false;

		// Restore Auto-Jump
		// Decided by what we changed, not by the option, which may have been edited while running
		Boolean previousAutoJump = autoJumpMemory.release();
		if (previousAutoJump != null) {
			client.options.autoJump().set(previousAutoJump);
			client.options.broadcastOptions();
		}
	}

	private static int parseWindow(String raw) {
		try {
			return Math.max(100, Math.min(600, Integer.parseInt(raw.trim())));
		} catch (RuntimeException e) {
			return 300;
		}
	}

	/** @return false when the file could not be read; it is then left alone (a .broken copy is kept) */
	public static boolean loadConfig(File file) {
		if (!file.exists()) {
			saveConfig(file);
		}
		Properties cfg = ConfigFile.read(file);
		if (cfg == null) {
			return false;
		}
		configSprint = Boolean.parseBoolean(cfg.getProperty("alwaysSprint", "false"));
		configPersistAutoRun = Boolean.parseBoolean(cfg.getProperty("persistAutoRun", "false"));
		configShowMessage = Boolean.parseBoolean(cfg.getProperty("showMessage", "true"));
		configAutoJump = Boolean.parseBoolean(cfg.getProperty("autoJump", "true"));
		configDoubleTap = Boolean.parseBoolean(cfg.getProperty("doubleTap", "true"));
		configDoubleTapMs = parseWindow(cfg.getProperty("doubleTapMs"));
		return true;
	}

	public static void saveConfig(File file) {
		try {
			FileOutputStream fos = new FileOutputStream(file, false);
			fos.write(("alwaysSprint=" + configSprint + "\n").getBytes());
			fos.write(("persistAutoRun=" + configPersistAutoRun + "\n").getBytes());
			fos.write(("showMessage=" + configShowMessage + "\n").getBytes());
			fos.write(("autoJump=" + configAutoJump + "\n").getBytes());
			fos.write(("doubleTap=" + configDoubleTap + "\n").getBytes());
			fos.write(("doubleTapMs=" + configDoubleTapMs + "\n").getBytes());
			fos.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
