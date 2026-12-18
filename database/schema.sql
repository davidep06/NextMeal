CREATE DATABASE IF NOT EXISTS nextmeal;
USE nextmeal;

CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50)  NOT NULL,
    password VARCHAR(100) NOT NULL,
    PRIMARY KEY (username)
);

INSERT INTO users (username, password) VALUES
    ('User1', 'pass1'),
    ('User2', 'pass2'),
    ('User3', 'pass3'),
    ('User4', 'pass4'),
    ('User5', 'pass5');
