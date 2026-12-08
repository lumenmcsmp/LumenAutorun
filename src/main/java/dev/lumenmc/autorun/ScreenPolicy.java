package dev.lumenmc.autorun;

import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.InBedChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;

/** Which situations Auto-Run survives: playing, chatting or looking at your own inventory, while alive. */
final class ScreenPolicy {

	private ScreenPolicy() {
	}

	/** @param screen the class of the open screen, or null when none is open */
	static boolean keepsRunning(Class<? extends Screen> screen, boolean dead) {
		if (dead) {
			return false;
		}
		if (screen == null) {
			return true;
		}
		if (InBedChatScreen.class.isAssignableFrom(screen)) {
			return false; // the sleeping screen, not a chat opened on the way
		}
		return ChatScreen.class.isAssignableFrom(screen)
				|| InventoryScreen.class.isAssignableFrom(screen)
				|| CreativeModeInventoryScreen.class.isAssignableFrom(screen);
	}
}
