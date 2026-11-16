package org.the4thlaw.mewvies.backend.service.exporting;

import java.nio.file.Path;

import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import org.the4thlaw.common.dao.IDatabaseDao;
import org.the4thlaw.commons.exception.CommonException;
import org.the4thlaw.commons.services.exporting.BaseXmlExporter;
import org.the4thlaw.commons.services.exporting.ManyToManyRelation;
import org.the4thlaw.commons.services.io.IDirectoryService;

@Component
public class XmlExporter extends BaseXmlExporter {
	private static final String WATCHER_KEY = "WATCHER_ID";
	private static final String MOVIE_KEY = "MOVIE_ID";

	public XmlExporter(IDatabaseDao databaseDao, IDirectoryService directoryService,
			@Value("${mewvies.application.version}") String version) {
		super("Mewvies", version, "mea", directoryService, databaseDao);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public Path export() throws CommonException {
		// We just wrap with a transaction
		return super.export();
	}

	@Override
	protected void exportModels(XMLStreamWriter xsw) throws XMLStreamException {
		exportModel(xsw, "settings", "setting", "APP_SETTINGS");
		exportModel(xsw, "movies", "movie", "MOVIES");
		exportModel(xsw, "watchers", "watcher", "WATCHERS",
				new ManyToManyRelation("favourite-movies", "favourite-movie", WATCHER_KEY, MOVIE_KEY,
						databaseDao.getRawRecords("WATCHERS_FAVOURITE_MOVIES")),
				new ManyToManyRelation("watch-list", "to-watch", WATCHER_KEY, MOVIE_KEY,
						databaseDao.getRawRecords("WATCHERS_WATCH_LIST")));
	}
}
