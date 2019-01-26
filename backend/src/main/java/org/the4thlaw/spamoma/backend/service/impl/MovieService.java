package org.the4thlaw.spamoma.backend.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.the4thlaw.spamoma.backend.exception.NoSuchMovieException;
import org.the4thlaw.spamoma.backend.model.Movie;
import org.the4thlaw.spamoma.backend.repo.IMovieRepo;
import org.the4thlaw.spamoma.backend.service.IMovieService;

@Service
@Transactional(readOnly = true)
public class MovieService implements IMovieService {
	@Autowired
	private IMovieRepo repo;

	@Override
	public Movie assertMovieExists(long id) {
		Optional<Movie> movie = repo.findById(id);
		if (!movie.isPresent()) {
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
		// TODO: use sort_title
		return repo.findAll(new Sort(Direction.ASC, "localTitle"));
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public Movie save(Movie m) {
		// TODO: manage the images
		return repo.save(m);
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public void delete(long id) {
		assertMovieExists(id);
		repo.deleteById(id);
	}
}
