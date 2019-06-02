package org.the4thlaw.spamoma.backend.web;

import java.util.Arrays;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@Value("classpath*:public/js/app.*.js")
	private Resource[] appJs;
	private String appJsFilename;

	@Value("classpath*:public/css/app.*.css")
	private Resource[] appCss;
	private String appCssFilename;

	@Value("classpath*:public/js/chunk-vendors.*.js")
	private Resource[] vendorJs;
	private String vendorJsFilename;

	@Value("classpath*:public/js/app-legacy.*.js")
	private Resource[] appLegacyJs;
	private String appLegacyJsFilename;

	@Value("classpath*:public/js/chunk-vendors-legacy.*.js")
	private Resource[] vendorLegacyJs;
	private String vendorLegacyJsFilename;

	@Value("classpath*:public/css/chunk-vendors.*.css")
	private Resource[] vendorCss;
	private String vendorCssFilename;

	@PostConstruct
	private void init() {
		appJsFilename = assertAndGetResource(appJs, "app.*.js");
		appCssFilename = assertAndGetResource(appCss, "app.*.css");
		vendorJsFilename = assertAndGetResource(vendorJs, "chunk-vendors.*.js");
		appLegacyJsFilename = assertAndGetResource(appLegacyJs, "app-legacy.*.js");
		vendorLegacyJsFilename = assertAndGetResource(vendorLegacyJs, "chunk-vendors-legacy.*.js");
		vendorCssFilename = assertAndGetResource(vendorCss, "chunk-vendors.*.css");
	}

	@GetMapping({ "/", // Regular root
			"/movies/**", // View / edit / add URLs (for deep linking to pages managed by Vue, else you get a 404)
	})
	public String index(Model model) {
		model.addAttribute("appJsFilename", appJsFilename);
		model.addAttribute("appCssFilename", appCssFilename);
		model.addAttribute("vendorJsFilename", vendorJsFilename);
		model.addAttribute("appLegacyJsFilename", appLegacyJsFilename);
		model.addAttribute("vendorLegacyJsFilename", vendorLegacyJsFilename);
		model.addAttribute("vendorCssFilename", vendorCssFilename);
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
