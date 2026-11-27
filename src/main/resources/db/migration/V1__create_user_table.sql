create table if not exists users (
    id bigint primary key generated always as identity,
    first_name varchar(255) not null,
    last_name varchar(255) not null,
    email varchar(255) unique not null,
    password varchar(255) not null,
    created_at timestamp not null default now(),
    updated_at timestamp default null
);
