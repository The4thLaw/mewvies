package org.the4thlaw.spamoma.backend.config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.h2.jdbcx.JdbcDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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

	@Bean(name = DS_BEAN_NAME)
	public DataSource dataSource() throws SQLException {
		// To debug, use java -cp h2-*.jar org.h2.tools.Console

		Path databaseFile = Path.of("movies.mv.db");
		boolean isNewDatabase = !Files.exists(databaseFile);

		String url = "jdbc:h2:file:./movies;collation=French STRENGTH PRIMARY";
		LOGGER.debug("Database URL is {}", url);

		// Potentially migrate the database
		migrateH2IfNeeded(isNewDatabase, databaseFile.toAbsolutePath().getParent(), url);

		LOGGER.info("Starting database...");
		JdbcDataSource ds = new JdbcDataSource();
		ds.setURL(url);
		ds.setUser(DB_USER);
		ds.setPassword(DB_PASSWORD);

		return ds;
	}

	private static void migrateH2IfNeeded(boolean isNewDatabase, Path databaseFilePath, String url) {
		Path h2CacheDirectory;
		String h2CacheProperty = System.getProperty("spamoma.h2.cacheDirectoryName");
		if (h2CacheProperty != null) {
			h2CacheDirectory = Path.of(h2CacheProperty);
		} else {
			h2CacheDirectory = Path.of("legacy-h2-versions");
		}
		H2LocalUpgrader upgrader = new H2LocalUpgrader(h2CacheDirectory);
		H2VersionManager vm = new H2VersionManager(PRE_MIGRATION_H2_VERSION, databaseFilePath, upgrader);
		vm.migrateH2IfNeeded(isNewDatabase, url, DB_USER, DB_PASSWORD);
	}
}
