package org.the4thlaw.mewvies.backend.web.api;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.the4thlaw.commons.exception.CommonException;
import org.the4thlaw.commons.services.exporting.ExportOutput;
import org.the4thlaw.commons.services.exporting.IExportService;

/**
 * REST controller handling the export of the library?
 */
@RestController
@RequestMapping("/api/manage/export")
public class ExportRestController {
	private final IExportService exportService;

	/**
	 * Default constructor.
	 * 
	 * @param exportService The export service instance.
	 */
	public ExportRestController(IExportService exportService) {
		this.exportService = exportService;
	}

	/**
	 * Exports a file to a specified format.
	 *
	 * @param format The export format.
	 * @param withResources Whether to include resources in the export.
	 * @throws IOException In case of error during download.
	 * @throws CommonException In case of error during export.
	 * @return The export file
	 */
	@GetMapping
	public HttpEntity<Resource> exportFile() throws CommonException, IOException {
		ExportOutput exportedData = exportService.export(true);
		Path file = exportedData.file();

		HttpHeaders headers = new HttpHeaders();

		headers.setLastModified(Files.getLastModifiedTime(file).toMillis());
		headers.setContentLength(Files.size(file));

		headers.setContentType(
				MediaTypeFactory.getMediaType(file.getFileName().toString())
						.orElse(MediaType.APPLICATION_OCTET_STREAM));

		ContentDisposition contentDisp = ContentDisposition.builder("attachment")
				.filename(exportedData.fileName(), StandardCharsets.UTF_8)
				.build();
		headers.setContentDisposition(contentDisp);

		return new HttpEntity<>(new FileSystemResource(file), headers);
	}
}
