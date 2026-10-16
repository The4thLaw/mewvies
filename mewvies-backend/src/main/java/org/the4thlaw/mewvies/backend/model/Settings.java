package org.the4thlaw.mewvies.backend.model;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Settings {
	private String tmdbKey;
	private String colorMode;

	public Settings(Iterable<Setting> settings) {
		settings.forEach(s -> {
			switch (s.getKey()) {
				case TMDB_KEY:
					this.tmdbKey = s.getValue();
					break;
				case COLOR_MODE:
					this.colorMode = s.getValue();
					break;
				default:
					throw new IllegalArgumentException("Unsupported setting: " + s.getKey());
			}
		});
	}

	public List<Setting> toEntities() {
		return List.of(
				new Setting(SettingKey.TMDB_KEY, tmdbKey == null ? "" : tmdbKey),
				new Setting(SettingKey.COLOR_MODE, colorMode));
	}
}
