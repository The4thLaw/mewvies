package org.the4thlaw.mewvies.backend.web;

import java.util.Arrays;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@Value("classpath*:public/**/index-*.js")
	private Resource[] appJs;
	private String appJsFilename;

	@Value("classpath*:public/**/index-*.css")
	private Resource[] appCss;
	private String appCssFilename;

	@PostConstruct
	private void init() {
		appJsFilename = assertAndGetResource(appJs, "index-*.js");
		appCssFilename = assertAndGetResource(appCss, "index-*.css");
	}

	@GetMapping({ "/", // Regular root
			"/movies/**", // View / edit / add URLs (for deep linking to pages managed by Vue, else you get a 404)
	})
	public String index(Model model) {
		model.addAttribute("appJsFilename", appJsFilename);
		model.addAttribute("appCssFilename", appCssFilename);
		return "index";
	}

	private static String assertAndGetResource(Resource[] resources, String name) {
		if (resources.length != 1) {
			throw new IllegalArgumentException(
					"Could not find a unique resource for " + name + ":" + Arrays.asList(resources));
		}
		return resources[0].getFilename();
	}
}
