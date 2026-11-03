create table WATCHERS (
	ID int auto_increment primary key,
	NAME varchar(255) not null,
	AVATAR varchar(255) default null
);
create index on WATCHERS(NAME);

create table WATCHERS_FAVOURITE_MOVIES (
	WATCHER_ID int not null,
	MOVIE_ID int not null,
	primary key(WATCHER_ID, MOVIE_ID),
	constraint FK_WATCHERS_FAVOURITES_MOVIES_WATCHER foreign key (WATCHER_ID) references WATCHERS(ID) on delete cascade,
	constraint FK_WATCHERS_FAVOURITES_MOVIES_MOVIE foreign key (MOVIE_ID) references MOVIES(ID) on delete cascade
);

create table WATCHERS_WATCH_LIST (
	WATCHER_ID int not null,
	MOVIE_ID int not null,
	primary key(WATCHER_ID, MOVIE_ID),
	constraint FK_WATCHERS_WATCH_LIST_WATCHER foreign key (WATCHER_ID) references WATCHERS(ID) on delete cascade,
	constraint FK_WATCHERS_WATCH_LIST_MOVIE foreign key (MOVIE_ID) references MOVIES(ID) on delete cascade
);
