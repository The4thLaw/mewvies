package org.the4thlaw.mewvies.backend.service.importing;

import javax.sql.DataSource;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

import org.the4thlaw.common.dao.IDatabaseDao;
import org.the4thlaw.commons.services.importing.BaseXmlHandler;

public class XmlHandler extends BaseXmlHandler<IDatabaseDao, RelationsHolder> {
	private String watcherId;

	/**
	 * Initializes structures for the handler.
	 */
	public XmlHandler(IDatabaseDao databaseDao, DataSource dataSource) {
		super(databaseDao, new RelationsHolder());
	}

	@Override
	public void startElement(String uri, String localName, String qName, Attributes attributes)
			throws SAXException {
		super.startElement(uri, localName, qName, attributes);
		switch (localName) {
			case "watcher":
				watcherId = attributes.getValue("id");
			case "movie":
				createLine(localName + "s", attributes);
				break;
			case "setting":
				createLine("app_settings", attributes);
				break;
			case "favourite-movie":
				relations.addWatcherFavourite(watcherId, attributes);
				break;
			case "to-watch":
				relations.addToWatchList(watcherId, attributes);
				break;
			default:
				// Do nothing
		}
	}

	@Override
	public void endElement(String uri, String localName, String qName) throws SAXException {
		super.endElement(uri, localName, qName);
	}
}
