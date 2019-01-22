package org.the4thlaw.spamoma.backend.web.api;

import javax.websocket.server.PathParam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.the4thlaw.spamoma.backend.model.Movie;
import org.the4thlaw.spamoma.backend.service.IMovieService;

/**
 * Main controller for API access to movies.
 */
@RestController
@RequestMapping("/api/movies")
public class MovieRestController {
	@Autowired
	private IMovieService service;

	@GetMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Iterable<Movie> listMovies() {
		return service.findAll();
	}

	@PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Movie saveNewMovie(@RequestBody Movie movie) {
		return service.save(movie);
	}

	@PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Movie saveExistingMovie(@PathParam("id") Long id, @RequestBody Movie movie) {
		service.assertMovieExists(id);
		return service.save(movie);
	}

	@DeleteMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public void deleteMovie(@PathParam("id") Long id) {
		service.delete(id);
	}
}
