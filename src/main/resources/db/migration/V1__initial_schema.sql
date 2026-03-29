-- ============================================================
-- V1: Esquema inicial
-- ============================================================

CREATE TABLE artists (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    country      VARCHAR(50),
    formed_year  INT
);

CREATE TABLE artist_profiles (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    biography    TEXT,
    website      VARCHAR(200),
    instagram    VARCHAR(100),
    artist_id    BIGINT NOT NULL UNIQUE,
    CONSTRAINT fk_profile_artist FOREIGN KEY (artist_id) REFERENCES artists(id)
);

CREATE TABLE albums (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    title         VARCHAR(200) NOT NULL,
    release_year  INT,
    artist_id     BIGINT NOT NULL,
    CONSTRAINT fk_album_artist FOREIGN KEY (artist_id) REFERENCES artists(id)
);

CREATE TABLE genres (
    id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE songs (
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    title             VARCHAR(200) NOT NULL,
    duration_seconds  INT,
    album_id          BIGINT,
    CONSTRAINT fk_song_album FOREIGN KEY (album_id) REFERENCES albums(id)
);

CREATE TABLE song_genres (
    song_id   BIGINT NOT NULL,
    genre_id  BIGINT NOT NULL,
    PRIMARY KEY (song_id, genre_id),
    CONSTRAINT fk_sg_song  FOREIGN KEY (song_id)  REFERENCES songs(id),
    CONSTRAINT fk_sg_genre FOREIGN KEY (genre_id) REFERENCES genres(id)
);

CREATE TABLE users (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    username  VARCHAR(50)  NOT NULL UNIQUE,
    password  VARCHAR(255) NOT NULL,
    role      VARCHAR(20)  NOT NULL DEFAULT 'USER'
);
