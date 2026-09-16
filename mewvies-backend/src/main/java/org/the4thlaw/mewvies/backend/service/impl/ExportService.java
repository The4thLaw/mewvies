package org.the4thlaw.mewvies.backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import org.the4thlaw.commons.exception.CommonException;
import org.the4thlaw.commons.services.exporting.ExportOutput;
import org.the4thlaw.commons.services.exporting.IExporter;
import org.the4thlaw.commons.services.exporting.impl.BaseExportService;
import org.the4thlaw.commons.services.io.IDirectoryService;

@Service
@Validated
public class ExportService extends BaseExportService {
	public ExportService(List<IExporter> exporters, IDirectoryService directoryService) {
		super("Mewvies", directoryService);
		exporters.forEach(this::registerExporter);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public ExportOutput export(boolean withResources) throws CommonException {
		return super.export(withResources);
	}
}
