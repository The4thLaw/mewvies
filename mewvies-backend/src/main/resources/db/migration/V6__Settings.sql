create table APP_SETTINGS (
    SETTING_KEY varchar(255) primary key,
    SETTING_VALUE varchar(255) not null
);

insert into APP_SETTINGS(SETTING_KEY, SETTING_VALUE) values ('COLOR_MODE', 'auto');
