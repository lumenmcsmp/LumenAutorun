package dev.lumenmc.autorun;

/**
 * Pure double-tap detector: no Minecraft imports so it can be unit tested.
 * Feed it every press with a timestamp in milliseconds.
 */
public final class DoubleTap {

	private long lastPress = Long.MIN_VALUE;

	/**
	 * Registers a press.
	 *
	 * @return true when this press completes a double tap (two presses at most
	 *         {@code windowMs} apart). A completed double tap resets the
	 *         detector, so a third quick press starts a new pair.
	 */
	public boolean press(long nowMs, long windowMs) {
		if (lastPress != Long.MIN_VALUE && nowMs - lastPress <= windowMs) {
			lastPress = Long.MIN_VALUE;
			return true;
		}
		lastPress = nowMs;
		return false;
	}

	public void reset() {
		lastPress = Long.MIN_VALUE;
	}
}
