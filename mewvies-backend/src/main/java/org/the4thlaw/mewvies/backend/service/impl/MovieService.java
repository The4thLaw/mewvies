package org.the4thlaw.mewvies.backend.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.the4thlaw.mewvies.backend.exception.NoSuchMovieException;
import org.the4thlaw.mewvies.backend.model.Movie;
import org.the4thlaw.mewvies.backend.repo.IMovieRepo;
import org.the4thlaw.mewvies.backend.service.IImageService;
import org.the4thlaw.mewvies.backend.service.IMovieService;

@Service
@Transactional(readOnly = true)
public class MovieService implements IMovieService {
	private static final Comparator<Movie> NATURAL_ORDER = Comparator.comparing(Movie::getOrderString);

	private final IImageService imageService;
	private final IMovieRepo repo;

	public MovieService(IMovieRepo repo, IImageService imageService) {
		this.repo = repo;
		this.imageService = imageService;
	}

	@Override
	public Movie assertMovieExists(long id) {
		Optional<Movie> movie = repo.findById(id);
		if (movie.isEmpty()) {
			throw new NoSuchMovieException(id);
		}
		return movie.get();
	}

	@Override
	public Movie findById(long id) {
		return assertMovieExists(id);
	}

	@Override
	public Iterable<Movie> findAll() {
		Iterable<Movie> moviesIt = repo.findAll();
		List<Movie> movieList = new ArrayList<>();
		moviesIt.forEach(movieList::add);
		Collections.sort(movieList, NATURAL_ORDER);
		return movieList;
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public Movie save(Movie m) {
		boolean isNew = m.getId() == null;
		if (!isNew) {
			// We already have an ID so we can save the cover
			imageService.onSaveMovie(m);
		}
		Movie saved = repo.save(m);
		if (isNew) {
			imageService.onSaveMovie(saved);
			// Unfortunately, we must save again
			saved = repo.save(saved);
		}
		return saved;
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public void delete(long id) {
		Movie movie = assertMovieExists(id);
		repo.deleteById(id);
		// Delete the images only if the call to the DB was successful
		imageService.onDeleteMovie(movie);
	}
}
