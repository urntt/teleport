package com.urntt.teleport.compat.oneconfig;

import com.urntt.teleport.TeleportClient;
import com.urntt.teleport.compat.OneConfigBridge;
import com.urntt.teleport.config.MultiplayerRules;
import com.urntt.teleport.config.SettingKeys;
import com.urntt.teleport.config.SettingValues;
import com.urntt.teleport.config.TeleportConfig;
import com.urntt.teleport.config.TeleportSettings;
import org.jspecify.annotations.Nullable;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.MasterToggle;
import org.polyfrost.oneconfig.api.config.v1.annotations.Number;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

/**
 * The settings OneConfig manages in OneConfig mode: the mod's toggle on its card, off by default, and the Click TP
 * settings, with the same defaults as the mod's own. There are no multiplayer rules; OneConfig's profiles take their
 * place, so once the toggle is on, the mod teleports in singleplayer and on every server. Titles, descriptions and
 * subcategories are the mod's translation keys, which OneConfig translates.
 */
public final class TeleportOneConfig extends Config implements TeleportSettings {
	/** The mod icon, as named in {@code fabric.mod.json}, as a resource path for OneConfig's mod card. */
	private static final String ICON_PATH = "/assets/" + TeleportClient.MOD_ID + "/icon.png";

	/** The toggle on the mod's OneConfig card. While it is off, the mod is turned off. */
	@MasterToggle
	public boolean enabled = SettingValues.ONECONFIG_DEFAULTS.enabled();

	@Switch(
			title = SettingKeys.CLICK_TP,
			description = SettingKeys.CLICK_TP + SettingKeys.DESCRIPTION,
			subcategory = SettingKeys.SECTION_CLICK_TP)
	public boolean clickTp = SettingValues.ONECONFIG_DEFAULTS.clickTp();

	@Number(
			title = SettingKeys.CLICK_TP_REACH,
			description = SettingKeys.CLICK_TP_REACH + SettingKeys.DESCRIPTION,
			subcategory = SettingKeys.SECTION_CLICK_TP,
			min = TeleportConfig.MIN_CLICK_TP_REACH,
			max = TeleportConfig.MAX_CLICK_TP_REACH)
	public int clickTpReach = SettingValues.ONECONFIG_DEFAULTS.clickTpReach();

	@Switch(
			title = SettingKeys.CLICK_TP_PREVIEW,
			description = SettingKeys.CLICK_TP_PREVIEW + SettingKeys.DESCRIPTION,
			subcategory = SettingKeys.SECTION_CLICK_TP)
	public boolean clickTpPreview = SettingValues.ONECONFIG_DEFAULTS.clickTpPreview();

	public TeleportOneConfig() {
		super(OneConfigBridge.CONFIG_FILE_NAME, ICON_PATH, TeleportClient.MOD_ID, Category.UTILITY);
	}

	/**
	 * Changes Click TP and saves it, as the Click TP key does in OneConfig mode. The value goes through OneConfig's
	 * property, which updates the field and the mod's page; assigning the field would leave the page showing the old
	 * value. Setting the property does not write the file, so save afterwards.
	 */
	void setClickTpAndSave(final boolean clickTp) {
		this.getTree().getProp(OneConfigBridge.CLICK_TP_PROPERTY).setAs(clickTp);
		this.save();
	}

	@Override
	public boolean enabled() {
		return this.enabled;
	}

	@Override
	public boolean clickTp() {
		return this.clickTp;
	}

	@Override
	public int clickTpReach() {
		return TeleportConfig.clampReach(this.clickTpReach);
	}

	@Override
	public boolean clickTpPreview() {
		return this.clickTpPreview;
	}

	/** OneConfig has no multiplayer rules; its profiles take their place. */
	@Override
	public @Nullable MultiplayerRules multiplayerRules() {
		return SettingValues.ONECONFIG_DEFAULTS.multiplayerRules();
	}
}
