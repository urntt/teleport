package com.urntt.teleport.gametest;

import com.urntt.teleport.compat.OneConfigBridge;
import org.polyfrost.oneconfig.api.config.v1.Config;

/**
 * Changes OneConfig's settings the way OneConfig's own screens do, through the config tree's properties. Only call it
 * while OneConfig is installed ({@link OneConfigBridge#isAvailable()}); otherwise the class is never loaded, and the
 * tests run without OneConfig.
 */
final class OneConfigTestSupport {
	private OneConfigTestSupport() {
	}

	/** Turns the toggle on the mod's OneConfig card on or off, as clicking it does, and saves. */
	static void setEnabled(final boolean enabled) {
		Config config = (Config) OneConfigBridge.settings().orElseThrow();
		config.getTree().getProp(OneConfigBridge.ENABLED_PROPERTY).setAs(enabled);
		config.save();
	}
}
