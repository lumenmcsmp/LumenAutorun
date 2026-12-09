package dev.lumenmc.autorun;

import com.mojang.blaze3d.platform.InputConstants;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

import dev.lumenmc.ui.config.ConfigBuilder;
import dev.lumenmc.ui.config.ModMenuSupport;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class LumenAutorunModMenu implements ModMenuApi {

	private static final String K = "config." + LumenAutorunMod.MODID + ".";

	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return ModMenuSupport.factory(LumenAutorunModMenu::screen);
	}

	public static Screen screen(Screen parent) {
		return ConfigBuilder.create(Component.translatable("title." + LumenAutorunMod.MODID + ".config"))
				.onSave(() -> LumenAutorunMod.saveConfig(LumenAutorunMod.CFG_FILE))
				.section(Component.translatable(K + "general").getString())
				.key(Component.translatable(LumenAutorunMod.toggleAutoRunKey.getName()),
						LumenAutorunModMenu::currentKey,
						LumenAutorunModMenu::bindKey,
						LumenAutorunMod.toggleAutoRunKey.getDefaultKey(), null)
				.tooltip(Component.translatable(K + "key.description"))
				.toggle(Component.translatable(K + "doubleTap"), () -> LumenAutorunMod.configDoubleTap,
						v -> LumenAutorunMod.configDoubleTap = v, true)
				.tooltip(Component.translatable(K + "doubleTap.description"))
				.integer(Component.translatable(K + "doubleTapMs"), () -> LumenAutorunMod.configDoubleTapMs,
						v -> LumenAutorunMod.configDoubleTapMs = v, 300, DoubleTap.MIN_MS, DoubleTap.MAX_MS)
				.tooltip(Component.translatable(K + "doubleTapMs.description"))
				.toggle(Component.translatable(K + "alwaysSprint"), () -> LumenAutorunMod.configSprint,
						v -> LumenAutorunMod.configSprint = v, false)
				.tooltip(Component.translatable(K + "alwaysSprint.description"))
				.toggle(Component.translatable(K + "persistAutoRun"), () -> LumenAutorunMod.configPersistAutoRun,
						v -> LumenAutorunMod.configPersistAutoRun = v, false)
				.tooltip(Component.translatable(K + "persistAutoRun.description"))
				.toggle(Component.translatable(K + "showMessage"), () -> LumenAutorunMod.configShowMessage,
						v -> LumenAutorunMod.configShowMessage = v, true)
				.tooltip(Component.translatable(K + "showMessage.description"))
				.toggle(Component.translatable("options.autoJump"), () -> LumenAutorunMod.configAutoJump,
						v -> LumenAutorunMod.configAutoJump = v, true)
				.tooltip(Component.translatable(K + "autoJump.description"))
				.build(parent);
	}

	private static InputConstants.Key currentKey() {
		return InputConstants.getKey(LumenAutorunMod.toggleAutoRunKey.saveString());
	}

	/** Rebinds the same KeyMapping the Controls screen edits, so both always agree. */
	private static void bindKey(InputConstants.Key key) {
		KeyMapping mapping = LumenAutorunMod.toggleAutoRunKey;
		mapping.setKey(key);
		KeyMapping.resetMapping();
		Minecraft.getInstance().options.save();
	}
}
