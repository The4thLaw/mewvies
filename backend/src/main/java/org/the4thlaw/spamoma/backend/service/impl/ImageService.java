package org.the4thlaw.spamoma.backend.service.impl;

import java.awt.image.BufferedImage;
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
import java.util.Optional;

import javax.annotation.PostConstruct;
import javax.imageio.ImageIO;

import org.imgscalr.Scalr;
import org.imgscalr.Scalr.Method;
import org.imgscalr.Scalr.Mode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.the4thlaw.spamoma.backend.exception.NoSuchImageException;
import org.the4thlaw.spamoma.backend.model.Movie;
import org.the4thlaw.spamoma.backend.service.IImageService;

// TODO: delete all covers, backdrops on Movie delete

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
			LOGGER.debug("Content type for '{}' is '{}'", urlStr, contentType);
			String extension = ".dat";
			switch (contentType) {
				case MediaType.IMAGE_JPEG_VALUE:
					extension = ".jpg";
					break;
				case MediaType.IMAGE_PNG_VALUE:
					extension = ".png";
					break;
				default:
					LOGGER.warn("Unknown content type: {}", contentType);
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
	public Resource getCover(String name, Optional<Integer> width) {
		return getImage(coverPath, name, width);
	}

	@Override
	public Resource getBackdrop(String name, Optional<Integer> width) {
		return getImage(backdropPath, name, width);
	}

	private static Resource getImage(Path directory, String name, Optional<Integer> width) {
		Path imagePath = directory.resolve(name);
		if (!Files.isReadable(imagePath)) {
			LOGGER.info("No image found at {}", imagePath);
			throw new NoSuchImageException(name);
		}

		if (width.isPresent()) {
			int desiredWidth = width.get();

			String resizedFilename = name.replaceAll("^(.+)(\\.[a-z]+)$", "$1@" + width.get() + "$2");
			Path resizedPath = directory.resolve(resizedFilename);
			LOGGER.debug("Looking for {}", resizedPath);
			if (Files.isReadable(resizedPath)) {
				return new FileSystemResource(resizedPath);
			}

			BufferedImage buffImage;
			try {
				buffImage = ImageIO.read(imagePath.toFile());
			} catch (IOException e) {
				throw new RuntimeException("Failed to load " + imagePath, e);
			}

			int originalWidth = buffImage.getWidth();
			if (desiredWidth >= originalWidth) {
				// Return the original image, we don't have anything larger
				return new FileSystemResource(imagePath);
			}

			BufferedImage buffThumb = Scalr.resize(buffImage, Method.ULTRA_QUALITY, Mode.FIT_TO_WIDTH, desiredWidth, 0,
					Scalr.OP_ANTIALIAS);

			try {
				String extension = name.substring(name.lastIndexOf('.') + 1);
				ImageIO.write(buffThumb, extension, resizedPath.toFile());
				return new FileSystemResource(resizedPath);
			} catch (IOException e) {
				// Ensure we don't store invalid contents
				try {
					Files.delete(resizedPath);
				} catch (IOException e1) {
					// Do nothing
				}
				throw new RuntimeException("Failed to save " + resizedPath, e);
			} finally {
				buffImage.flush();
				buffThumb.flush();
			}
		} else {
			return new FileSystemResource(imagePath);
		}
	}

}
