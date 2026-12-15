package org.the4thlaw.mewvies.backend.model;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Settings {
	private String tmdbKey;

	public Settings(Iterable<Setting> settings) {
		settings.forEach(s -> {
			switch (s.getKey()) {
				case TMDB_KEY:
					this.tmdbKey = s.getValue();
					break;
				default:
					throw new IllegalArgumentException("Unsupported setting: " + s.getKey());
			}
		});
	}

	public List<Setting> toEntities() {
		return List.of(
				new Setting(SettingKey.TMDB_KEY, tmdbKey == null ? "" : tmdbKey));
	}
}
