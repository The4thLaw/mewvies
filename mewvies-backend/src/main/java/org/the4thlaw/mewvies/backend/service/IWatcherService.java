package org.the4thlaw.mewvies.backend.service;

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
}
