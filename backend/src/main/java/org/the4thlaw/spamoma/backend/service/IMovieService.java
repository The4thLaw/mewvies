package org.the4thlaw.spamoma.backend.service;

import org.the4thlaw.spamoma.backend.model.Movie;

public interface IMovieService {
	Iterable<Movie> findAll();
}
