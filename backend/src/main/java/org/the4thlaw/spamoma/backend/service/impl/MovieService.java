package org.the4thlaw.spamoma.backend.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.the4thlaw.spamoma.backend.model.Movie;
import org.the4thlaw.spamoma.backend.repo.IMovieRepo;
import org.the4thlaw.spamoma.backend.service.IMovieService;

@Service
public class MovieService implements IMovieService {
	@Autowired
	private IMovieRepo repo;

	@Override
	public Iterable<Movie> findAll() {
		// TODO: use sort_title
		return repo.findAll(new Sort(Direction.ASC, "localTitle"));
	}

}
