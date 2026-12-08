package dev.lumenmc.autorun;

/** The keys held while activating must all be released before a direction key can stop Auto-Run. */
final class ActivationGuard {

	private ActivationGuard() {
	}

	static boolean stillHeld(boolean... overriddenAndDown) {
		for (boolean held : overriddenAndDown) {
			if (held) {
				return true;
			}
		}
		return false;
	}
}
