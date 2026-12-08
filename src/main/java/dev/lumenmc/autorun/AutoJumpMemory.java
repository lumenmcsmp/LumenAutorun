package dev.lumenmc.autorun;

/** Remembers the player's auto-jump option only while Auto-Run has overridden it. */
final class AutoJumpMemory {

	private Boolean previous;

	void engage(boolean current) {
		previous = current;
	}

	/** @return the value to restore, or null if Auto-Run never touched the option */
	Boolean release() {
		Boolean value = previous;
		previous = null;
		return value;
	}
}
