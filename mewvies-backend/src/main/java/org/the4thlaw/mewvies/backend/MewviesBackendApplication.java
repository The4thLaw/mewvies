package org.the4thlaw.mewvies.backend;

import org.slf4j.bridge.SLF4JBridgeHandler;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MewviesBackendApplication {

	public static void main(String[] args) {
		// Install the JUL to SLF4J bridge
		SLF4JBridgeHandler.removeHandlersForRootLogger();
		SLF4JBridgeHandler.install();

		// Disable Spring's auto configuration of logging: we have our own that puts logs in specific locations
		System.setProperty("org.springframework.boot.logging.LoggingSystem", "none");
		SpringApplication.run(MewviesBackendApplication.class, args);
	}

}
