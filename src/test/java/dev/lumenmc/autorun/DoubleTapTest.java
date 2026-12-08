package dev.lumenmc.autorun;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DoubleTapTest {

	@Test
	void firstPressIsNeverADoubleTap() {
		assertFalse(new DoubleTap().press(1000, 300));
	}

	@Test
	void secondPressInsideWindowCounts() {
		DoubleTap d = new DoubleTap();
		d.press(1000, 300);
		assertTrue(d.press(1300, 300));
	}

	@Test
	void secondPressOutsideWindowStartsANewPair() {
		DoubleTap d = new DoubleTap();
		d.press(1000, 300);
		assertFalse(d.press(1301, 300));
		assertTrue(d.press(1400, 300));
	}

	@Test
	void thirdQuickPressDoesNotChain() {
		DoubleTap d = new DoubleTap();
		d.press(0, 300);
		assertTrue(d.press(100, 300));
		assertFalse(d.press(200, 300));
	}

	@Test
	void resetForgetsThePreviousPress() {
		DoubleTap d = new DoubleTap();
		d.press(0, 300);
		d.reset();
		assertFalse(d.press(100, 300));
	}
}
