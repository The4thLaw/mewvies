package org.the4thlaw.mewvies.backend.service;

import org.the4thlaw.mewvies.backend.model.Settings;

public interface ISettingsService {
	Settings getSettings();

	Settings save(Settings settings);
}
