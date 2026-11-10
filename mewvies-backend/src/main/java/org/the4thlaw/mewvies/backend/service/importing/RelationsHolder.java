package org.the4thlaw.mewvies.backend.service.importing;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.xml.sax.Attributes;

import org.the4thlaw.commons.services.importing.BaseRelationsHolder;

public class RelationsHolder extends BaseRelationsHolder {
	private static final String FK_WATCHER_ID = "watcher_id";
	private static final String FK_MOVIE_ID = "movie_id";

	private final List<Map<String, String>> watcherFavourites = new ArrayList<>();
	private final List<Map<String, String>> watchList = new ArrayList<>();

	public RelationsHolder() {
		allRelations.put("watchers_favourite_movies", watcherFavourites);
		allRelations.put("watchers_watch_list", watchList);
	}

	public void addWatcherFavourite(String watcherId, Attributes attributes) {
		watcherFavourites.add(join(FK_WATCHER_ID, watcherId, FK_MOVIE_ID, attributes.getValue("ref")));
	}

	public void addToWatchList(String watcherId, Attributes attributes) {
		watchList.add(join(FK_WATCHER_ID, watcherId, FK_MOVIE_ID, attributes.getValue("ref")));
	}
}
