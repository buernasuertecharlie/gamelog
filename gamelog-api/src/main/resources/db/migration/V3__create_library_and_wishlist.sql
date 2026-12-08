CREATE TABLE library_entries (
 id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 user_id BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
 game_id BIGINT NOT NULL REFERENCES games (id),
 status VARCHAR(20) NOT NULL,
 added_at TIMESTAMPTZ NOT NULL DEFAULT now(),
 CONSTRAINT uq_library_entries_user_game UNIQUE (user_id, game_id),
 CONSTRAINT ck_library_entries_status CHECK (status IN ('PLAYED', 'PLAYING','DROPPED'))
);

CREATE INDEX idx_library_entries_user_status ON library_entries (user_id, status,added_at DESC);
CREATE INDEX idx_library_entries_game ON library_entries (game_id);
CREATE TABLE wishlist_items (
 id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 user_id BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
 game_id BIGINT NOT NULL REFERENCES games (id),
 added_at TIMESTAMPTZ NOT NULL DEFAULT now(),
 CONSTRAINT uq_wishlist_items_user_game UNIQUE (user_id, game_id)
);

CREATE INDEX idx_wishlist_items_user_added ON wishlist_items (user_id, added_at DESC);
CREATE INDEX idx_wishlist_items_game ON wishlist_items (game_id);
