package org.the4thlaw.mewvies.backend.repo.impl;

import javax.sql.DataSource;

import jakarta.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import org.the4thlaw.common.dao.impl.BaseDatabaseDao;

@Repository
public class MovieDbDao extends BaseDatabaseDao {

	protected MovieDbDao(EntityManager entityManager, DataSource dataSource) {
		super("flyway_schema_history", new String[] { "movies", "watchers" },
				new String[]
				{ "app_settings", "watchers_favourite_movies", "watchers_watch_list" },
				entityManager, dataSource);
	}

}
