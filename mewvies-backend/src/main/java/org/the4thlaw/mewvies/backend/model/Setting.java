package org.the4thlaw.mewvies.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "APP_SETTINGS")
public class Setting {
	@Id
	@Column(name = "setting_key")
	@NotNull
	@Enumerated(EnumType.STRING)
	private SettingKey key;

	@Column(name = "setting_value")
	@NotNull
	private String value;

	public Setting(SettingKey key, String value) {
		this.key = key;
		this.value = value;
	}
}
