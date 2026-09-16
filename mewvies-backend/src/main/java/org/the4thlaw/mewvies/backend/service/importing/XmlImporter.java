package org.the4thlaw.mewvies.backend.service.importing;

import java.io.BufferedInputStream;
import java.util.regex.Pattern;

import javax.sql.DataSource;

import org.springframework.stereotype.Component;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

import org.the4thlaw.common.dao.IDatabaseDao;
import org.the4thlaw.commons.services.importing.BaseXmlImporter;
import org.the4thlaw.commons.services.io.IDirectoryService;

@Component
public class XmlImporter extends BaseXmlImporter<IDatabaseDao> {
	private static final Pattern FORMAT_PATTERN = Pattern.compile(".*<library>.*<meta>.*<version.*", Pattern.DOTALL);

	protected final DataSource dataSource;

	public XmlImporter(IDirectoryService directoryService, IDatabaseDao databaseDao, DataSource dataSource) {
		super("Mewvies", directoryService, databaseDao);
		this.dataSource = dataSource;
	}

	@Override
	protected String getZipExtension() {
		return "mea";
	}

	@Override
	protected Pattern getSniffPattern() {
		return FORMAT_PATTERN;
	}

	@Override
	protected void parseAndImport(BufferedInputStream xmlBis, XMLReader xmlReader) throws Exception {
		xmlReader.setContentHandler(new XmlHandler(databaseDao, dataSource));
		xmlReader.parse(new InputSource(xmlBis));
	}
}
