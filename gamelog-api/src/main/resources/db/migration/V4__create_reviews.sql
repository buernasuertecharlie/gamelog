-- Puntuación del 1 al 10 y/o texto. Una reseña por usuario y juego.

CREATE TABLE reviews (
 id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 user_id BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
 game_id BIGINT NOT NULL REFERENCES games (id),
 rating SMALLINT,
 body TEXT,
 created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
 updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),
 CONSTRAINT uq_reviews_user_game UNIQUE (user_id, game_id),
 CONSTRAINT ck_reviews_rating CHECK (rating BETWEEN 1 AND 10),
 CONSTRAINT ck_reviews_body_length CHECK (body IS NULL OR char_length(body) <= 5000),
 CONSTRAINT ck_reviews_not_empty CHECK (rating IS NOT NULL OR body IS NOT NULL)
);
CREATE INDEX idx_reviews_game_created ON reviews (game_id, created_at DESC);
CREATE INDEX idx_reviews_user_created ON reviews (user_id, created_at DESC);