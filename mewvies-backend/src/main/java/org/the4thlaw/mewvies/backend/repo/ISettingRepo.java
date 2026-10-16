package org.the4thlaw.mewvies.backend.repo;

import org.springframework.data.repository.CrudRepository;

import org.the4thlaw.mewvies.backend.model.Setting;
import org.the4thlaw.mewvies.backend.model.SettingKey;

public interface ISettingRepo extends CrudRepository<Setting, SettingKey> {

}
