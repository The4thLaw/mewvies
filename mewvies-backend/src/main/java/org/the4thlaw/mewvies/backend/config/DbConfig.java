package org.the4thlaw.mewvies.backend.config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.flywaydb.core.Flyway;
import org.h2.jdbcx.JdbcDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;

import org.the4thlaw.commons.services.io.IDirectoryService;
import org.the4thlaw.commons.utils.h2.H2LocalUpgrader;
import org.the4thlaw.commons.utils.h2.H2VersionManager;

@Configuration
public class DbConfig {
	private static final Logger LOGGER = LoggerFactory.getLogger(DbConfig.class);
	private static final String DS_BEAN_NAME = "dataSource";

	private static final String DB_USER = "movies";
	private static final String DB_PASSWORD = "password";
	/** The version of H2 used before we started tracking the version numbers. */
	private static final int PRE_MIGRATION_H2_VERSION = 200;

	@Value("${mewvies.h2.cacheDirectoryName:#{null}}")
	private String h2CacheDirectoryName;

	private boolean requiresRepair = false;

	private final IDirectoryService directoryService;

	DbConfig(IDirectoryService directoryService) {
		this.directoryService = directoryService;
	}

	@Bean(DS_BEAN_NAME)
	DataSource dataSource() throws SQLException {
		Path dataDirectory = directoryService.getDataDirectory();
		String dataDirectoryName = dataDirectory.toAbsolutePath().toString();
		Path databaseFile = dataDirectory.resolve("mewvies.mv.db");
		boolean isNewDatabase = !Files.exists(databaseFile);

		String url = "jdbc:h2:file:" + dataDirectoryName + "/mewvies;collation=French STRENGTH PRIMARY";
		LOGGER.debug("Database URL is {}", url);

		// Potentially migrate the database
		migrateH2IfNeeded(isNewDatabase, dataDirectory.toAbsolutePath(), url);

		LOGGER.info("Starting database...");
		JdbcDataSource ds = new JdbcDataSource();
		ds.setURL(url);
		ds.setUser(DB_USER);
		ds.setPassword(DB_PASSWORD);

		return ds;
	}

	private void migrateH2IfNeeded(boolean isNewDatabase, Path databaseFilePath, String url) {
		Path h2CacheDirectory;
		if (h2CacheDirectoryName != null) {
			h2CacheDirectory = Path.of(h2CacheDirectoryName);
		} else {
			h2CacheDirectory = Path.of("legacy-h2-versions");
		}

		H2LocalUpgrader upgrader = new H2LocalUpgrader(h2CacheDirectory);
		H2VersionManager vm = new H2VersionManager(PRE_MIGRATION_H2_VERSION, databaseFilePath, upgrader);
		// Get the version before the upgrade
		int oldVersion = vm.getCurrentVersion();
		vm.migrateH2IfNeeded(isNewDatabase, url, DB_USER, DB_PASSWORD);

		if (!isNewDatabase && oldVersion == PRE_MIGRATION_H2_VERSION) {
			// H2 at the version of Mewvies 1.4 supported bogus syntax
			// - UNSIGNED INT as a datatype
			// - YEAR accepted as a column name
			// So we need to repair because the SQL files were changes accordingly and their hashes have changed
			LOGGER.info("Migrating from H2 {} requires a Flyway repair", oldVersion);
			requiresRepair = true;
		}
	}

	@Bean(initMethod = "migrate")
	@DependsOn(DS_BEAN_NAME)
	Flyway flyway() throws SQLException {
		Flyway flyway = Flyway.configure()
				.dataSource(dataSource())
				.locations("classpath:db/migration")
				.load();
		if (requiresRepair) {
			flyway.repair();
		}
		return flyway;
	}
}
