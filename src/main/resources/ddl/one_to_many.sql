CREATE TABLE votes
(
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL

);

CREATE TABLE genres
(
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE votes_genres
(
    vote_id  SERIAL NOT NULL REFERENCES votes (id) ON DELETE CASCADE,
    genre_id SERIAL NOT NULL UNIQUE REFERENCES genres (id) ON DELETE CASCADE,
    PRIMARY KEY (vote_id, genre_id)
);