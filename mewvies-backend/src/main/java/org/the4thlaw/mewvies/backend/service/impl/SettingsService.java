package org.the4thlaw.mewvies.backend.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.the4thlaw.mewvies.backend.model.Settings;
import org.the4thlaw.mewvies.backend.repo.ISettingRepo;
import org.the4thlaw.mewvies.backend.service.ISettingsService;

@Service
@Transactional(readOnly = true)
public class SettingsService implements ISettingsService {
	private final ISettingRepo repo;

	public SettingsService(ISettingRepo repo) {
		this.repo = repo;
	}

	@Override
	public Settings getSettings() {
		return new Settings(repo.findAll());
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public Settings save(Settings settings) {
		repo.saveAll(settings.toEntities());
		return getSettings();
	}
}
