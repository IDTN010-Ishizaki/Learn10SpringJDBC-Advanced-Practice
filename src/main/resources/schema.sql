CREATE TABLE IF NOT EXISTS movies(
    id BIGINT PRIMARY KEY AUTO_INCREMENT, 
    title VARCHAR(100) NOT NULL, -- とりあえずタイトルがあればOK
    releaseYear INTEGER, -- 年のみ
    director VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS reviews(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    movie_id BIGINT NOT NULL,
    rating REAL NOT NULL, -- 1.0 ~ 5.0の間に
    comment VARCHAR(8000), -- Steamは8,000文字らしい
    reviewer VARCHAR(100) -- 匿名レビューもOKに
);