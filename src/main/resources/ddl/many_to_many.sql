CREATE TABLE votes
(
    vote_id SERIAL PRIMARY KEY,
    name     VARCHAR(100) NOT NULL
);

CREATE TABLE genres
(
    genre_id  SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE votes_genres_mapping
(
    vote_id   INT NOT NULL REFERENCES votes (vote_id) ON DELETE CASCADE,
    genre_id INT NOT NULL REFERENCES genres (genre_id) ON DELETE CASCADE,
    PRIMARY KEY (vote_id, genre_id)
);