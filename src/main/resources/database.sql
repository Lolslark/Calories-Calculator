CREATE TABLE users(
id SERIAL PRIMARY KEY,
first_name TEXT NOT NULL,
last_name TEXT NOT NULL,
birthday date NOT NULL,
height int NOT NULL,
weight real NOT NULL,
username TEXT NOT NULL UNIQUE,
password text NOT NULL
);

CREATE TABLE steps(
date date NOT NULL,
steps_count int NOT NULL,
user_id int NOT NULL REFERENCES users (id),
PRIMARY KEY(date, user_id)
);