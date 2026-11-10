package org.the4thlaw.mewvies.backend.service;

import java.util.List;
import java.util.Map;

import org.the4thlaw.mewvies.backend.exception.NoSuchWatcherException;
import org.the4thlaw.mewvies.backend.model.Watcher;

public interface IWatcherService {
	/**
	 * Asserts that a watcher exists based on its ID.
	 * 
	 * @param id The watcher identifier.
	 * @return The found watcher.
	 * @throws NoSuchWatcherException if the watcher isn't found.
	 */
	Watcher assertWatcherExists(long id);

	/**
	 * Finds a watcher based on their ID.
	 * 
	 * @param id The watcher identifier.
	 * @return The found watcher.
	 * @throws NoSuchWatcherException if the watcher isn't found.
	 */
	Watcher findById(long id);

	/**
	 * Finds all watchers.
	 * 
	 * @return the watchers.
	 */
	Iterable<Watcher> findAll();

	/**
	 * Saves or updates the provided watcher.
	 * 
	 * @param m The watcher to save or update.
	 * @return The saved watcher (includes the ID for new watchers)
	 */
	Watcher save(Watcher m);

	/**
	 * Deletes a watcher.
	 * 
	 * @param id The identifier of the watcher to delete.
	 * @throws NoSuchWatcherException if the watcher isn't found.
	 */
	void delete(long id);

	/**
	 * Gets the watch list for all watchers.
	 */
	Map<Long, List<Long>> getWatchList();

	/**
	 * Adds a movie to a watcher's watch list.
	 * 
	 * @param watcherId The watcher ID
	 * @param movieId The movie ID
	 */
	void addToWatchList(long watcherId, long movieId);

	/**
	 * Removes a movie from a watcher's watch list.
	 * 
	 * @param watcherId The watcher ID
	 * @param movieId The movie ID
	 */
	void removeFromWatchList(long watcherId, long movieId);

	/**
	 * Gets the favourites for all watchers.
	 */
	Map<Long, List<Long>> getFavourites();

	/**
	 * Adds a movie to a watcher's favourites.
	 * 
	 * @param watcherId The watcher ID
	 * @param movieId The movie ID
	 */
	void addToFavourites(long watcherId, long movieId);

	/**
	 * Removes a movie from a watcher's favourites.
	 * 
	 * @param watcherId The watcher ID
	 * @param movieId The movie ID
	 */
	void removeFromFavourites(long watcherId, long movieId);
}
