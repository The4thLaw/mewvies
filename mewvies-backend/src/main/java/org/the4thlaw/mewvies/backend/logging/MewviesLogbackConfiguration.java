package org.the4thlaw.mewvies.backend.logging;

import org.the4thlaw.commons.services.logging.BaseDirectoryServiceLogbackConfiguration;

public class MewviesLogbackConfiguration extends BaseDirectoryServiceLogbackConfiguration {

	public MewviesLogbackConfiguration() {
		super("Mewvies", "DEBUG", new String[] { "org.the4thlaw" });
	}

}
