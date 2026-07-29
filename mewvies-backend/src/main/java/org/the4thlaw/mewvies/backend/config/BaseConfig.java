package org.the4thlaw.mewvies.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.the4thlaw.commons.services.io.DirectoryServiceFactory;
import org.the4thlaw.commons.services.io.IDirectoryService;

@Configuration
public class BaseConfig {
	@Bean
	IDirectoryService directoryService() {
		return new DirectoryServiceFactory()
				.withAppName("Mewvies")
				.autoDetectImplementation()
				.build();
	}
}
