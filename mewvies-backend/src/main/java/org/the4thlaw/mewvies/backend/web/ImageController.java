package org.the4thlaw.mewvies.backend.web;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import org.the4thlaw.mewvies.backend.service.IImageService;

@RestController
@RequestMapping("/images")
public class ImageController {
	private final IImageService service;

	public ImageController(IImageService service) {
		this.service = service;
	}

	@GetMapping("/covers/{name}")
	public ResponseEntity<Resource> getCover(@PathVariable String name,
			@RequestParam(name = "w", required = false) Optional<Integer> width) {
		Resource res = service.getCover(name, width);
		return ResponseEntity.ok()//
				.cacheControl(CacheControl.maxAge(60, TimeUnit.DAYS).cachePublic())//
				.contentType(MediaTypeFactory.getMediaType(res).get()).body(res);
	}

	@GetMapping("/backdrops/{name}")
	public ResponseEntity<Resource> getBackdrop(@PathVariable String name,
			@RequestParam(name = "w", required = false) Optional<Integer> width) {
		Resource res = service.getBackdrop(name, width);
		return ResponseEntity.ok()//
				.cacheControl(CacheControl.maxAge(60, TimeUnit.DAYS).cachePublic())//
				.contentType(MediaTypeFactory.getMediaType(res).get()).body(res);
	}
}
