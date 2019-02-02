package org.the4thlaw.spamoma.backend.service.impl;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Collection;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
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
		try {
			Path downloadedCover;
			downloadedCover = downloadImage(movie, movie.getCoverUrl(), coverPath);
			if (downloadedCover != null) {
				movie.setCoverUrl("/images/covers/" + downloadedCover.getFileName());
			}
		} catch (IOException e) {
			LOGGER.warn("Failed to download the cover at {}", movie.getCoverUrl(), e);
			movie.setCoverUrl(null);
		}

		try {
			Path downloadedBackdrop;
			downloadedBackdrop = downloadImage(movie, movie.getBackdropUrl(), backdropPath);
			if (downloadedBackdrop != null) {
				movie.setBackdropUrl("/images/backdrops/" + downloadedBackdrop.getFileName());
			}
		} catch (IOException e) {
			LOGGER.warn("Failed to download the backdrop at {}", movie.getCoverUrl(), e);
			movie.setCoverUrl(null);
		}
	}

	private Path downloadImage(Movie movie, String urlStr, Path targetDirectory)
			throws MalformedURLException, IOException {
		if (urlStr.matches("^https?://.*$")) {
			URL url = new URL(urlStr);
			ReadableByteChannel srcChannel = Channels.newChannel(url.openStream());

			String contentType = URLConnection.guessContentTypeFromName(urlStr);
			LOGGER.info("Content type for '{}' is '{}'", urlStr, contentType);
			String extension = ".dat";
			switch (contentType) {
				case MediaType.IMAGE_JPEG_VALUE:
					extension = ".jpg";
					break;
				case MediaType.IMAGE_PNG_VALUE:
					extension = ".png";
					break;
				default:
					extension = ".dat";
			}
			String fileName = movie.getId().toString() + extension;

			Path dstPath = targetDirectory.resolve(fileName);
			FileChannel dstChannel = FileChannel.open(dstPath, StandardOpenOption.CREATE, StandardOpenOption.WRITE);
			dstChannel.transferFrom(srcChannel, 0, Long.MAX_VALUE);
			LOGGER.info("Movie image saved to {}", dstPath);

			return dstPath;
		}
		return null;
	}

	@Override
	public void onLoadMovie(Movie movie) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onLoadMovies(Collection<Movie> movies) {
		for (Movie movie : movies) {
			onLoadMovie(movie);
		}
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
