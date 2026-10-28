package org.the4thlaw.mewvies.backend.config;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		Objects.requireNonNull(registry);

		registry.addResourceHandler(
				// Fonts and icons are unlikely to change
				"/**/*.ttf", "/**/*.ico", "/**/*.svg", "/**/*.png",
				// App JS/CSS has cache busting built in
				"/**/assets/index-*",
				// Workbox does as well
				"/**/workbox-*")
				.addResourceLocations("classpath:/public/")
				.setCacheControl(CacheControl.maxAge(60, TimeUnit.DAYS).cachePublic());

		// However, service worker stuff should never be cached
		registry.addResourceHandler("/**/sw.js", "/**/registerSW.js", "/**/manifest.webmanifest")
				.addResourceLocations("classpath:/public/")
				.setCacheControl(CacheControl.noCache());
	}
}
