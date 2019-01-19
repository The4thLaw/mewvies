package org.the4thlaw.spamoma.backend.web.api;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.the4thlaw.spamoma.backend.model.Movie;

/**
 * Main controller for API access to movies.
 */
@RestController
@RequestMapping("/api/movies")
public class MovieRestController {
	@GetMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public List<Movie> listMovies() {
		Movie m = new Movie();
		m.setId(1L);
		m.setLocalTitle("Despicable Me");
		return Arrays.asList(m);
	}
}
