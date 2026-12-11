package org.the4thlaw.mewvies.backend.web.api;

import java.util.List;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.the4thlaw.mewvies.backend.exception.NoSuchWatcherException;
import org.the4thlaw.mewvies.backend.model.Watcher;
import org.the4thlaw.mewvies.backend.service.IWatcherService;

/**
 * Main controller for API access to watchers.
 */
@RestController
@RequestMapping("/api/watchers")
public class WatcherRestController {
	private final IWatcherService service;

	/**
	 * Default constructor.
	 * 
	 * @param service The watcher service.
	 */
	public WatcherRestController(IWatcherService service) {
		this.service = service;
	}

	/**
	 * Finds all watchers.
	 * 
	 * @return the watchers.
	 */
	@GetMapping(value = { "", "/" }, produces = MediaType.APPLICATION_JSON_VALUE)
	public Iterable<Watcher> listWatchers() {
		return service.findAll();
	}

	/**
	 * Saves the provided watcher.
	 * 
	 * @param watcher The watcher to save.
	 * @return The saved watcher (includes the ID for new watchers)
	 */
	@PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Watcher saveNewWatcher(@RequestBody Watcher watcher) {
		return service.save(watcher);
	}

	/**
	 * Finds a watcher based on their ID.
	 * 
	 * @param id The watcher identifier.
	 * @return The found watcher.
	 * @throws NoSuchWatcherException if the watcher isn't found.
	 */
	@GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public Watcher getWatcher(@PathVariable Long id) {
		return service.findById(id);
	}

	/**
	 * Updates the provided watcher.
	 * 
	 * @param id The watcher identifier.
	 * @param watcher The watcher to update.
	 * @return The saved watcher
	 */
	@PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Watcher saveExistingWatcher(@PathVariable Long id, @RequestBody Watcher watcher) {
		service.assertWatcherExists(id);
		return service.save(watcher);
	}

	/**
	 * Deletes a watcher.
	 * 
	 * @param id The identifier of the watcher to delete.
	 * @throws NoSuchWatcherException if the watcher isn't found.
	 */
	@DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public void deleteWatcher(@PathVariable Long id) {
		service.delete(id);
	}

	/**
	 * Gets the watch list for all watchers.
	 */
	@GetMapping("/watch-list")
	public Map<Long, List<Long>> getWatchList() {
		return service.getWatchList();
	}

	/**
	 * Adds a movie to a watcher's watch list.
	 * 
	 * @param watcherId The watcher ID
	 * @param movieId The movie ID
	 */
	@PostMapping(value = "/{watcher}/watch-list/{movie}", consumes = "*/*", produces = MediaType.APPLICATION_JSON_VALUE)
	public void addToWatchList(@PathVariable("watcher") long watcherId, @PathVariable("movie") long movieId) {
		service.addToWatchList(watcherId, movieId);
	}

	/**
	 * Removes a movie from a watcher's watch list.
	 * 
	 * @param watcherId The watcher ID
	 * @param movieId The movie ID
	 */
	@DeleteMapping("/{watcher}/watch-list/{movie}")
	public void removeFromWatchList(@PathVariable("watcher") long watcherId, @PathVariable("movie") long movieId) {
		service.removeFromWatchList(watcherId, movieId);
	}

	/**
	 * Gets the favourites for all watchers.
	 */
	@GetMapping("/favourites")
	public Map<Long, List<Long>> getFavourites() {
		return service.getFavourites();
	}

	/**
	 * Adds a movie to a watcher's favourites.
	 * 
	 * @param watcherId The watcher ID
	 * @param movieId The movie ID
	 */
	@PostMapping(value = "/{watcher}/favourites/{movie}", consumes = "*/*", produces = MediaType.APPLICATION_JSON_VALUE)
	public void addToFavourites(@PathVariable("watcher") long watcherId, @PathVariable("movie") long movieId) {
		service.addToFavourites(watcherId, movieId);
	}

	/**
	 * Removes a movie from a watcher's favourites.
	 * 
	 * @param watcherId The watcher ID
	 * @param movieId The movie ID
	 */
	@DeleteMapping("/{watcher}/favourites/{movie}")
	public void removeFromFavourites(@PathVariable("watcher") long watcherId, @PathVariable("movie") long movieId) {
		service.removeFromFavourites(watcherId, movieId);
	}
}
