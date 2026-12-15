package org.the4thlaw.mewvies.backend.service.impl;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.the4thlaw.mewvies.backend.exception.NoSuchWatcherException;
import org.the4thlaw.mewvies.backend.model.Watcher;
import org.the4thlaw.mewvies.backend.model.WatcherMovie;
import org.the4thlaw.mewvies.backend.repo.IWatcherRepo;
import org.the4thlaw.mewvies.backend.service.IWatcherService;

@Service
@Transactional(readOnly = true)
public class WatcherService implements IWatcherService {
	private final IWatcherRepo repo;

	public WatcherService(IWatcherRepo repo) {
		this.repo = repo;
	}

	@Override
	public Watcher assertWatcherExists(long id) {
		Optional<Watcher> watcher = repo.findById(id);
		if (watcher.isEmpty()) {
			throw new NoSuchWatcherException(id);
		}
		return watcher.get();
	}

	@Override
	public Watcher findById(long id) {
		return assertWatcherExists(id);
	}

	@Override
	public Iterable<Watcher> findAll() {
		return repo.findAll(Sort.by("name"));
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public Watcher save(Watcher w) {
		if (StringUtils.isBlank(w.getColorMode())) {
			w.setColorMode("auto");
		}
		return repo.save(w);
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public void delete(long id) {
		assertWatcherExists(id);
		repo.deleteById(id);
	}

	private static Map<Long, List<Long>> toWatcherList(List<WatcherMovie> raw) {
		return raw.stream()
				.collect(Collectors.groupingBy(WatcherMovie::getWatcherId,
						Collectors.mapping(WatcherMovie::getMovieId,
								Collectors.toList())));
	}

	@Override
	public Map<Long, List<Long>> getWatchList() {
		List<WatcherMovie> raw = repo.getWatchList();
		return toWatcherList(raw);
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public void addToWatchList(long watcherId, long movieId) {
		repo.addToWatchList(watcherId, movieId);
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public void removeFromWatchList(long watcherId, long movieId) {
		repo.removeFromWatchList(watcherId, movieId);
	}

	@Override
	public Map<Long, List<Long>> getFavourites() {
		List<WatcherMovie> raw = repo.getFavourites();
		return toWatcherList(raw);
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public void addToFavourites(long watcherId, long movieId) {
		repo.addToFavourites(watcherId, movieId);
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public void removeFromFavourites(long watcherId, long movieId) {
		repo.removeFromFavourites(watcherId, movieId);
	}
}
