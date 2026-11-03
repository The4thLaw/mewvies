package org.the4thlaw.mewvies.backend.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import org.the4thlaw.mewvies.backend.model.Watcher;

public interface IWatcherRepo extends PagingAndSortingRepository<Watcher, Long>, CrudRepository<Watcher, Long> {

}
