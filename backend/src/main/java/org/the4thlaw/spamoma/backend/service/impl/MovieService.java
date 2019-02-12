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
import org.the4thlaw.spamoma.backend.service.IImageService;
import org.the4thlaw.spamoma.backend.service.IMovieService;

@Service
@Transactional(readOnly = true)
public class MovieService implements IMovieService {
	@Autowired
	private IImageService imageService;

	@Autowired
	private IMovieRepo repo;

	@Override
	public Movie assertMovieExists(long id) {
		Optional<Movie> movie = repo.findById(id);
		if (!movie.isPresent()) {
			throw new NoSuchMovieException(id);
		}
		Movie loaded = movie.get();
		imageService.onLoadMovie(loaded);
		return loaded;
	}

	@Override
	public Movie findById(long id) {
		return assertMovieExists(id);
	}

	@Override
	public Iterable<Movie> findAll() {
		// TODO: use sort_title
		Iterable<Movie> loaded = repo.findAll(new Sort(Direction.ASC, "localTitle"));
		imageService.onLoadMovies(loaded);
		return loaded;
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
		assertMovieExists(id);
		repo.deleteById(id);
	}
}
