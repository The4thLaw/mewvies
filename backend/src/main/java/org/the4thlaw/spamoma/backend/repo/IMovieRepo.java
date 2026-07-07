package org.the4thlaw.spamoma.backend.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import org.the4thlaw.spamoma.backend.model.Movie;

@Repository
public interface IMovieRepo extends PagingAndSortingRepository<Movie, Long>, CrudRepository<Movie, Long> {

}
