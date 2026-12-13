package org.the4thlaw.mewvies.backend.service.impl;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.nio.file.StandardOpenOption;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.stream.Stream;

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

import org.the4thlaw.commons.services.image.BaseImageService;
import org.the4thlaw.commons.services.io.IDirectoryService;
import org.the4thlaw.mewvies.backend.exception.ImageProcessingException;
import org.the4thlaw.mewvies.backend.exception.NoSuchImageException;
import org.the4thlaw.mewvies.backend.model.Movie;
import org.the4thlaw.mewvies.backend.service.IImageService;

@Service
@Transactional(readOnly = true)
public class ImageService extends BaseImageService implements IImageService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ImageService.class);

	private static final Pattern HTTP_URL_PATTERN = Pattern.compile("^https?://.*$");
	private static final Pattern FILENAME_PATTERN = Pattern.compile("^(.+)(\\.[a-z]+)$");

	@Value("${server.servlet.context-path:}")
	private String contextRoot;

	private final IDirectoryService directoryService;
	private final Path imagesRootPath;
	private final Path coverPath;
	private final Path backdropPath;

	public ImageService(IDirectoryService directoryService) throws IOException {
		this.directoryService = directoryService;
		imagesRootPath = directoryService.getImagesDirectory();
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
				String[] colors = getColors(downloadedCover);
				movie.setCoverDominantColor(colors[0]);
				movie.setCoverSignificantColor(colors[1]);
			} else if (movie.getCoverUrl() == null) {
				movie.setCoverDominantColor(null);
				movie.setCoverSignificantColor(null);
			}
		} catch (IOException | URISyntaxException | ImageProcessingException e) {
			LOGGER.warn("Failed to download and process the cover at {}", movie.getCoverUrl(), e);
			movie.setCoverUrl(null);
			movie.setCoverDominantColor(null);
			movie.setCoverSignificantColor(null);
		}

		try {
			Path downloadedBackdrop;
			downloadedBackdrop = downloadImage(movie, movie.getBackdropUrl(), backdropPath);
			if (downloadedBackdrop != null) {
				movie.setBackdropUrl("/images/backdrops/" + downloadedBackdrop.getFileName());
				String[] colors = getColors(downloadedBackdrop);
				movie.setBackdropDominantColor(colors[0]);
				movie.setBackdropSignificantColor(colors[1]);
			} else if (movie.getBackdropUrl() == null) {
				movie.setBackdropDominantColor(null);
				movie.setBackdropSignificantColor(null);
			}
		} catch (IOException | URISyntaxException | ImageProcessingException e) {
			LOGGER.warn("Failed to download and process the backdrop at {}", movie.getCoverUrl(), e);
			movie.setBackdropUrl(null);
			movie.setBackdropDominantColor(null);
			movie.setBackdropSignificantColor(null);
		}

		clearThumbnails(movie);
	}

	@Override
	public void onDeleteMovie(Movie movie) {
		deleteImages(coverPath, movie.getId());
		deleteImages(backdropPath, movie.getId());
		clearThumbnails(movie);
	}

	private void clearThumbnails(Movie movie) {
		deleteImages(directoryService.getThumbnailsDirectory().resolve(coverPath.getFileName()), movie.getId());
		deleteImages(directoryService.getThumbnailsDirectory().resolve(backdropPath.getFileName()), movie.getId());
	}

	private static Path downloadImage(Movie movie, String urlStr, Path targetDirectory)
			throws URISyntaxException, IOException {
		if (urlStr != null && HTTP_URL_PATTERN.matcher(urlStr).matches()) {
			deleteImages(targetDirectory, movie.getId());

			URL url = new URI(urlStr).toURL();
			ReadableByteChannel srcChannel = Channels.newChannel(url.openStream());

			String contentType = URLConnection.guessContentTypeFromName(urlStr);
			LOGGER.debug("Content type for '{}' is '{}'", urlStr, contentType);
			String extension;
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
		} else if (urlStr == null) {
			// Nothing to download, so we should clear whatever used to exist
			deleteImages(targetDirectory, movie.getId());
		}
		return null;
	}

	@Override
	public Resource getCover(String name, Optional<Integer> width) {
		return getImage(coverPath, name, width);
	}

	@Override
	public Resource getBackdrop(String name, Optional<Integer> width) {
		return getImage(backdropPath, name, width);
	}

	private Resource getImage(Path directory, String name, Optional<Integer> width) {
		Path imagePath = directory.resolve(name);
		if (!Files.isReadable(imagePath)) {
			LOGGER.info("No image found at {}", imagePath);
			throw new NoSuchImageException(name);
		}

		if (width.isPresent()) {
			int desiredWidth = width.get();

			String resizedFilename = FILENAME_PATTERN.matcher(name).replaceAll("$1@" + width.get() + "$2");
			Path thumbDir = directoryService.getThumbnailsDirectory()
					.resolve(directory.getFileName());
			try {
				Files.createDirectories(thumbDir);
			} catch (IOException e) {
				throw new ImageProcessingException("Failed to create " + thumbDir, e);
			}
			Path resizedPath = thumbDir.resolve(resizedFilename);
			LOGGER.debug("Looking for {}", resizedPath);
			if (Files.isReadable(resizedPath)) {
				return new FileSystemResource(resizedPath);
			}

			BufferedImage buffImage = loadImage(imagePath);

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
				LOGGER.debug("Thumbnail written to {}", resizedPath);
				return new FileSystemResource(resizedPath);
			} catch (IOException e) {
				// Ensure we don't store invalid contents
				try {
					Files.delete(resizedPath);
				} catch (IOException _) {
					// Do nothing
				}
				throw new ImageProcessingException("Failed to save " + resizedPath, e);
			} finally {
				buffImage.flush();
				buffThumb.flush();
			}
		} else {
			return new FileSystemResource(imagePath);
		}
	}

	private static void deleteImages(Path root, long id) {
		if (!Files.isDirectory(root)) {
			// Silently ignore missing directories
			return;
		}

		final PathMatcher pathMatcherRaw = FileSystems.getDefault().getPathMatcher("glob:**/" + id + ".*");
		final PathMatcher pathMatcherTHumb = FileSystems.getDefault().getPathMatcher("glob:**/" + id + "@*.*");

		try (Stream<Path> pathStream = Files.list(root)) {
			pathStream//
					.filter(path -> pathMatcherRaw.matches(path) || pathMatcherTHumb.matches(path))//
					.forEach(ImageService::deleteImage);
		} catch (IOException e) {
			LOGGER.warn("Failed to delete an image or list images to delete", e);
		}

	}

	private static void deleteImage(Path file) {
		LOGGER.debug("Deleting image {}", file);
		try {
			Files.delete(file);
		} catch (IOException _) {
			LOGGER.warn("Failed to delete {}, you could have cache issues", file);
		}
	}

}
