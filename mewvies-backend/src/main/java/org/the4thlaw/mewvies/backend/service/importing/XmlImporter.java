package org.the4thlaw.mewvies.backend.service.importing;

import java.io.BufferedInputStream;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

import org.the4thlaw.common.dao.IDatabaseDao;
import org.the4thlaw.commons.services.importing.BaseXmlImporter;
import org.the4thlaw.commons.services.io.IDirectoryService;

@Component
public class XmlImporter extends BaseXmlImporter<IDatabaseDao> {
	private static final Pattern FORMAT_PATTERN = Pattern.compile(".*<library>.*<meta>.*<version.*", Pattern.DOTALL);

	public XmlImporter(IDirectoryService directoryService, IDatabaseDao databaseDao) {
		super("Mewvies", directoryService, databaseDao);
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
		xmlReader.setContentHandler(new XmlHandler(databaseDao));
		xmlReader.parse(new InputSource(xmlBis));
	}
}
