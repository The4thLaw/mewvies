delete from APP_SETTINGS where SETTING_KEY = 'COLOR_MODE';

alter table WATCHERS add column COLOR_MODE varchar(31) not null default 'auto';
