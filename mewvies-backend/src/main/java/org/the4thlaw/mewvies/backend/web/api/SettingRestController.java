package org.the4thlaw.mewvies.backend.web.api;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.the4thlaw.mewvies.backend.model.Settings;
import org.the4thlaw.mewvies.backend.service.ISettingsService;

/**
 * Main controller for API access to settings.
 */
@RestController
@RequestMapping("/api/settings")
public class SettingRestController {
	private final ISettingsService service;

	/**
	 * Default constructor.
	 * @param service The settings service instance.
	 */
	public SettingRestController(ISettingsService service) {
		this.service = service;
	}

	/**
	 * Gets all settings.
	 * @return The settings.
	 */
	@GetMapping(value = { "", "/" }, produces = MediaType.APPLICATION_JSON_VALUE)
	public Settings getSettings() {
		return service.getSettings();
	}

	/**
	 * Saves the settings.
	 * @param settings The settings to save.
	 * @return The saved settings.
	 */
	@PutMapping(value = { "",
			"/" }, consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Settings saveSettings(@RequestBody Settings settings) {
		return service.save(settings);
	}
}
