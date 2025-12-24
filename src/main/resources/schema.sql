DROP TABLE IF EXISTS translations CASCADE;
DROP TABLE IF EXISTS words CASCADE;
DROP TABLE IF EXISTS languages CASCADE;

CREATE TABLE languages (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    code VARCHAR(3) UNIQUE NOT NULL,
    name VARCHAR(50) NOT NULL
);
INSERT INTO languages (code, name) VALUES
('ru', 'Russian'),
('fr', 'French');

CREATE TABLE words (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    text VARCHAR(255) NOT NULL,
    language_id BIGINT NOT NULL,
    UNIQUE (text, language_id),
    FOREIGN KEY (language_id) REFERENCES languages(id)
);

INSERT INTO words (text, language_id) VALUES
('кот', 1),
('чёрный', 1);

CREATE TABLE translations (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    word_id BIGINT NOT NULL,
    translation VARCHAR(255) NOT NULL,
    language_id BIGINT NOT NULL,
    UNIQUE (word_id, language_id),
    FOREIGN KEY (word_id) REFERENCES words(id) ON DELETE CASCADE,
    FOREIGN KEY (language_id) REFERENCES languages(id)
);

INSERT INTO translations (word_id, translation, language_id) VALUES
(1, 'chat', 2),
(2, 'noir', 2);
