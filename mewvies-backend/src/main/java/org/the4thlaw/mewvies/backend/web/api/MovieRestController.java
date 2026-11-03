package org.the4thlaw.mewvies.backend.web.api;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.the4thlaw.mewvies.backend.model.Movie;
import org.the4thlaw.mewvies.backend.service.IMovieService;

/**
 * Main controller for API access to movies.
 */
@RestController
@RequestMapping("/api/movies")
public class MovieRestController {
	private final IMovieService service;

	public MovieRestController(IMovieService service) {
		this.service = service;
	}

	@GetMapping(value = { "", "/" }, produces = MediaType.APPLICATION_JSON_VALUE)
	public Iterable<Movie> listMovies() {
		return service.findAll();
	}

	@PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Movie saveNewMovie(@RequestBody Movie movie) {
		return service.save(movie);
	}

	@GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public Movie getMovie(@PathVariable("id") Long id) {
		return service.findById(id);
	}

	@PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Movie saveExistingMovie(@PathVariable("id") Long id, @RequestBody Movie movie) {
		service.assertMovieExists(id);
		return service.save(movie);
	}

	@DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public void deleteMovie(@PathVariable("id") Long id) {
		service.delete(id);
	}
}
