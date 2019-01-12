package org.the4thlaw.spamoma.backend.web;

import javax.annotation.PostConstruct;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	@PostConstruct
	private void init() {
		System.err.println("----\n----\n----\n----\nTAISTE");

	}

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("message", "Hello world");
		return "index";
	}
}
