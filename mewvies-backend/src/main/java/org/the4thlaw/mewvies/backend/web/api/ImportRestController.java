package org.the4thlaw.mewvies.backend.web.api;

import java.io.IOException;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import org.the4thlaw.commons.exception.CommonErrorCode;
import org.the4thlaw.commons.exception.CommonException;
import org.the4thlaw.commons.services.importing.IImportService;

/**
 * REST controller handling the import of collections.
 */
@RestController
@RequestMapping("/api/manage/import")
public class ImportRestController {
	private final IImportService importService;

	/**
	 * Default constructor.
	 * 
	 * @param importService The import service instance.
	 */
	public ImportRestController(IImportService importService) {
		this.importService = importService;
	}

	/**
	 * Imports the selected file.
	 *
	 * @param upload The file to import.
	 * @return Always <code>true</code>
	 * @throws CommonException If import fails.
	 */
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public boolean importFile(@RequestParam("importFile") MultipartFile upload) throws CommonException {
		try {
			importService.importFile(upload.getOriginalFilename(), upload.getInputStream());
		} catch (IOException e) {
			throw new CommonException(CommonErrorCode.IMPORT_IO_ERROR, e);
		}
		return true;
	}
}
