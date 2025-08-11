CREATE TABLE votes
(
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE genres
(
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE vote_genre
(
    vote_id  INTEGER NOT NULL UNIQUE,
    genre_id INTEGER NOT NULL UNIQUE,

    PRIMARY KEY (vote_id, genre_id),
    FOREIGN KEY (vote_id) REFERENCES votes (id) ON DELETE CASCADE,
    FOREIGN KEY (genre_id) REFERENCES genres (id) ON DELETE RESTRICT
);