package org.the4thlaw.mewvies.backend.service.importing;

import javax.sql.DataSource;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

import org.the4thlaw.common.dao.IDatabaseDao;
import org.the4thlaw.commons.services.importing.BaseRelationsHolder;
import org.the4thlaw.commons.services.importing.BaseXmlHandler;

public class XmlHandler extends BaseXmlHandler<IDatabaseDao, BaseRelationsHolder> {
	/**
	 * Initializes structures for the handler.
	 */
	public XmlHandler(IDatabaseDao databaseDao, DataSource dataSource) {
		super(databaseDao, new BaseRelationsHolder());
	}

	@Override
	public void startElement(String uri, String localName, String qName, Attributes attributes)
			throws SAXException {
		super.startElement(uri, localName, qName, attributes);
		switch (localName) {
			case "movie":
				createLine(localName + "s", attributes);
				break;
			case "setting":
				createLine("app_settings", attributes);
			default:
				// Do nothing
		}
	}

	@Override
	public void endElement(String uri, String localName, String qName) throws SAXException {
		super.endElement(uri, localName, qName);
	}
}
