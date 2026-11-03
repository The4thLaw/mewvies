package org.the4thlaw.mewvies.backend.service.impl;

import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.the4thlaw.mewvies.backend.exception.NoSuchWatcherException;
import org.the4thlaw.mewvies.backend.model.Watcher;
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
		return repo.save(w);
	}

	@Override
	@Transactional(readOnly = false, rollbackFor = Exception.class)
	public void delete(long id) {
		assertWatcherExists(id);
		repo.deleteById(id);
	}
}
