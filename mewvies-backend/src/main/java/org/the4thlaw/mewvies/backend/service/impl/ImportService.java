package org.the4thlaw.mewvies.backend.service.impl;

import java.io.InputStream;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import org.the4thlaw.common.dao.IDatabaseDao;
import org.the4thlaw.commons.exception.CommonException;
import org.the4thlaw.commons.services.importing.IImporter;
import org.the4thlaw.commons.services.importing.impl.BaseImportService;
import org.the4thlaw.commons.services.io.IDirectoryService;

@Service
@Validated
public class ImportService extends BaseImportService<IDatabaseDao> {
	public ImportService(List<IImporter> importers, IDirectoryService directoryService, IDatabaseDao databaseDao) {
		super("Mewvies", directoryService, databaseDao);
		importers.forEach(this::registerImporter);
	}

	@Transactional(rollbackFor = Throwable.class)
	@Override
	public void importFile(String originalFilename, InputStream content) throws CommonException {
		super.importFile(originalFilename, content);
	}
}
