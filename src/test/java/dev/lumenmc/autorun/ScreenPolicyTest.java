package dev.lumenmc.autorun;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.InBedChatScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.CraftingScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import org.junit.jupiter.api.Test;

class ScreenPolicyTest {

	@Test
	void keepsRunningWithNoScreenChatOrOwnInventory() {
		assertTrue(ScreenPolicy.keepsRunning(null, false));
		assertTrue(ScreenPolicy.keepsRunning(ChatScreen.class, false));
		assertTrue(ScreenPolicy.keepsRunning(InventoryScreen.class, false));
		assertTrue(ScreenPolicy.keepsRunning(CreativeModeInventoryScreen.class, false));
	}

	@Test
	void stopsOnAnyOtherScreen() {
		for (var screen : List.of(PauseScreen.class, DeathScreen.class, TitleScreen.class, ContainerScreen.class,
				ShulkerBoxScreen.class, CraftingScreen.class, InBedChatScreen.class)) {
			assertFalse(ScreenPolicy.keepsRunning(screen, false), screen.getSimpleName());
		}
	}

	@Test
	void stopsOnDeathWhateverIsOpen() {
		assertFalse(ScreenPolicy.keepsRunning(null, true));
		assertFalse(ScreenPolicy.keepsRunning(ChatScreen.class, true));
		assertFalse(ScreenPolicy.keepsRunning(InventoryScreen.class, true));
	}
}
