package org.the4thlaw.spamoma.backend.service;

import org.the4thlaw.spamoma.backend.exception.NoSuchMovieException;
import org.the4thlaw.spamoma.backend.model.Movie;

public interface IMovieService {
	/**
	 * Asserts that a movie exists based on its ID.
	 * 
	 * @param id The movie identifier.
	 * @return The found movie.
	 * @throws NoSuchMovieException if the movie isn't found.
	 */
	Movie assertMovieExists(long id);

	/**
	 * Finds a movie based on its ID.
	 * 
	 * @param id The movie identifier.
	 * @return The found movie.
	 * @throws NoSuchMovieException if the movie isn't found.
	 */
	Movie findById(long id);

	/**
	 * Finds all movies.
	 * 
	 * @return the movies.
	 */
	Iterable<Movie> findAll();

	/**
	 * Saves or updates the provided movie.
	 * 
	 * @param m The movie to save or update.
	 * @return The saved movie (includes the ID for new movies)
	 */
	Movie save(Movie m);

	/**
	 * Deletes a movie.
	 * 
	 * @param id The identifier of the movie to delete.
	 * @throws NoSuchMovieException if the movie isn't found.
	 */
	void delete(long id);
}
