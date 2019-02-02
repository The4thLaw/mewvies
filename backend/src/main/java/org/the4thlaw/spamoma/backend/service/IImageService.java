package org.the4thlaw.spamoma.backend.service;

import java.util.Collection;

import org.springframework.core.io.Resource;
import org.the4thlaw.spamoma.backend.model.Movie;

public interface IImageService {
	void onSaveMovie(Movie movie);

	void onLoadMovie(Movie movie);

	void onLoadMovies(Collection<Movie> movies);

	Resource getCover(long movieId);

	Resource getBackdrop(long movieId);
}
