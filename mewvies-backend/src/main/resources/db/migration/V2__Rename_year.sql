-- Rename the column no matter the case used in the previous DB
alter table movies alter column if exists "year" rename to release_year;
alter table movies alter column if exists "YEAR" rename to release_year;
