package org.the4thlaw.mewvies.backend.service;

import java.util.Optional;

import org.springframework.core.io.Resource;

import org.the4thlaw.mewvies.backend.model.Movie;

public interface IImageService {
	void onSaveMovie(Movie movie);

	void onDeleteMovie(Movie movie);

	Resource getCover(String name, Optional<Integer> width);

	Resource getBackdrop(String name, Optional<Integer> width);
}
