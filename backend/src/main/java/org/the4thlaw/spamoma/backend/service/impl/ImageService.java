package org.the4thlaw.spamoma.backend.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.the4thlaw.spamoma.backend.model.Movie;
import org.the4thlaw.spamoma.backend.service.IImageService;

@Service
@Transactional(readOnly = true)
public class ImageService implements IImageService {
	private static final Logger LOGGER = LoggerFactory.getLogger(ImageService.class);

	@Value("${spamoma.images.path}")
	private Path imagesRootPath;

	private Path coverPath;
	private Path backdropPath;

	@PostConstruct
	private void init() throws IOException {
		coverPath = imagesRootPath.resolve("covers");
		backdropPath = imagesRootPath.resolve("backdrops");
		Files.createDirectories(coverPath);
		Files.createDirectories(backdropPath);

		LOGGER.debug("Covers will be stored in {}", coverPath);
		LOGGER.debug("Backdrops will be stored in {}", backdropPath);
	}

	@Override
	public void onSaveMovie(Movie movie) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onLoadMovie(Movie movie) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onLoadMovies(Collection<Movie> movie) {
		// TODO Auto-generated method stub

	}

	@Override
	public Resource getCover(long movieId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Resource getBackdrop(long movieId) {
		// TODO Auto-generated method stub
		return null;
	}

}
