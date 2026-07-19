create table if not exists administrator
(
username char(15) not null primary key,
name char(25) not null unique,
password char(200) not null
);	