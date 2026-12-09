package dev.lumenmc.autorun;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WindowRangeTest {
	@Test
	void windowGoesUpToFiveSeconds() {
		assertEquals(1000, DoubleTap.parseWindow("1000"));
		assertEquals(5000, DoubleTap.parseWindow("99999"));
		assertEquals(100, DoubleTap.parseWindow("1"));
		assertEquals(300, DoubleTap.parseWindow(null));
	}
}
