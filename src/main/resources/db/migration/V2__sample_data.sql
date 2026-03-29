-- ============================================================
-- V2: Datos de ejemplo
-- ============================================================

INSERT INTO artists (name, country, formed_year) VALUES
    ('Metallica',       'USA',     1981),
    ('Iron Maiden',     'UK',      1975),
    ('Megadeth',        'USA',     1983),
    ('Black Sabbath',   'UK',      1968),
    ('Slayer',          'USA',     1981);

INSERT INTO artist_profiles (biography, website, instagram, artist_id) VALUES
    ('Thrash metal band from San Francisco', 'https://metallica.com', '@metallica', 1),
    ('NWOBHM pioneers from London',          'https://ironmaiden.com', '@ironmaiden', 2);

INSERT INTO albums (title, release_year, artist_id) VALUES
    ('Kill Em All',         1983, 1),
    ('Master of Puppets',   1986, 1),
    ('The Black Album',     1991, 1),
    ('The Number of the Beast', 1982, 2),
    ('Powerslave',          1984, 2),
    ('Peace Sells',         1986, 3),
    ('Paranoid',            1970, 4);

INSERT INTO genres (name) VALUES
    ('Thrash Metal'),
    ('Heavy Metal'),
    ('Speed Metal'),
    ('Death Metal'),
    ('Doom Metal');

INSERT INTO songs (title, duration_seconds, album_id) VALUES
    ('Hit the Lights',           257, 1),
    ('Seek and Destroy',         415, 1),
    ('Battery',                  312, 2),
    ('Master of Puppets',        515, 2),
    ('The Trooper',              248, 4),
    ('Run to the Hills',         238, 4),
    ('Peace Sells',              234, 6),
    ('War Pigs',                 477, 7);

INSERT INTO song_genres VALUES (1,1),(1,3),(2,1),(3,1),(4,1),(5,2),(6,2),(7,1),(8,2),(8,5);

-- Password: 'password123' encoded with BCrypt
INSERT INTO users (username, password, role) VALUES
    ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN'),
    ('user',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'USER');
