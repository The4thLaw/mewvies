package org.the4thlaw.mewvies.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MewviesBackendApplication {

	public static void main(String[] args) {
		// Disable Spring's auto configuration of logging: we have our own that puts logs in specific locations
		System.setProperty("org.springframework.boot.logging.LoggingSystem", "none");
		SpringApplication.run(MewviesBackendApplication.class, args);
	}

}
