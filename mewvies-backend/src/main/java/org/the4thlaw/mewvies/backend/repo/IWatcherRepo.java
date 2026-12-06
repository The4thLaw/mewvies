package org.the4thlaw.mewvies.backend.repo;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import org.the4thlaw.mewvies.backend.model.Watcher;
import org.the4thlaw.mewvies.backend.model.WatcherMovie;

public interface IWatcherRepo extends PagingAndSortingRepository<Watcher, Long>, CrudRepository<Watcher, Long> {
	@Query(value = "select * from WATCHERS_WATCH_LIST", nativeQuery = true)
	List<WatcherMovie> getWatchList();

	@Modifying
	@Query(value = "merge into WATCHERS_WATCH_LIST(WATCHER_ID, MOVIE_ID) "
			+ "key (WATCHER_ID, MOVIE_ID) values (:watcher, :movie)", nativeQuery = true)
	void addToWatchList(@Param("watcher") long watcherId, @Param("movie") long movieId);

	@Modifying
	@Query(value = "delete from WATCHERS_WATCH_LIST where WATCHER_ID = :watcher and MOVIE_ID = :movie", nativeQuery = true)
	void removeFromWatchList(@Param("watcher") long watcherId, @Param("movie") long movieId);

	@Query(value = "select * from WATCHERS_FAVOURITE_MOVIES", nativeQuery = true)
	List<WatcherMovie> getFavourites();

	@Modifying
	@Query(value = "merge into WATCHERS_FAVOURITE_MOVIES(WATCHER_ID, MOVIE_ID) "
			+ "key (WATCHER_ID, MOVIE_ID) values (:watcher, :movie)", nativeQuery = true)
	void addToFavourites(@Param("watcher") long watcherId, @Param("movie") long movieId);

	@Modifying
	@Query(value = "delete from WATCHERS_FAVOURITE_MOVIES where WATCHER_ID = :watcher "
			+ "and MOVIE_ID = :movie", nativeQuery = true)
	void removeFromFavourites(@Param("watcher") long watcherId, @Param("movie") long movieId);
}
