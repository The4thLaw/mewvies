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

		// Fonts and icons are unlikely to change
		registry.addResourceHandler("/**/*.ttf")
				.addResourceLocations("classpath:/public/")
				.setCacheControl(CacheControl.maxAge(60, TimeUnit.DAYS).cachePublic());
		registry.addResourceHandler("/**/*.ico")
				.addResourceLocations("classpath:/public/")
				.setCacheControl(CacheControl.maxAge(60, TimeUnit.DAYS).cachePublic());

		// App JS/CSS has cache busting built in
		registry.addResourceHandler("/**/assets/index-*")
				.addResourceLocations("classpath:/public/")
				.setCacheControl(CacheControl.maxAge(60, TimeUnit.DAYS).cachePublic());
	}
}
