package org.the4thlaw.mewvies.backend.web;

import java.util.Arrays;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

	@Value("classpath*:public/**/index-*.js")
	private Resource[] appJs;
	private String appJsFilename;

	@Value("classpath*:public/**/index-*.css")
	private Resource[] appCss;
	private String appCssFilename;

	@Value("${mewvies.application.buildTime}")
	private String buildTime;

	@Value("${mewvies.application.locale}")
	private String appLocale;

	@PostConstruct
	private void init() {
		appJsFilename = assertAndGetResource(appJs, "index-*.js");
		appCssFilename = assertAndGetResource(appCss, "index-*.css");
	}

	@GetMapping({ "/", "/index.html", // Regular root
			"/login", "/watchers/**", // Watcher pages
			"/movies/**" // View / edit / add URLs (for deep linking to pages managed by Vue, else you get a 404)
	})
	public String index(Model model, HttpServletResponse response) {
		ModelAndView v;
		model.addAttribute("appJsFilename", appJsFilename);
		model.addAttribute("appCssFilename", appCssFilename);
		model.addAttribute("buildTime", buildTime);
		model.addAttribute("appLocale", appLocale);
		// Needed for proper PWA usage: we need to know if the app files change
		response.addHeader("Cache-Control", "no-cache");
		return "index";
	}

	@GetMapping({ "manifest.json", "manifest.webmanifest" })
	public ResponseEntity<Resource> getManifest() {
		Resource manifest = new ClassPathResource("manifest.webmanifest");
		return ResponseEntity.ok()
				.cacheControl(CacheControl.noCache())
				.contentType(MediaType.APPLICATION_JSON)
				.body(manifest);
	}

	private static String assertAndGetResource(Resource[] resources, String name) {
		if (resources.length != 1) {
			throw new IllegalArgumentException(
					"Could not find a unique resource for " + name + ":" + Arrays.asList(resources));
		}
		return resources[0].getFilename();
	}
}
