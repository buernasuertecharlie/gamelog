-- Caché local de los juegos que llegan del proveedor externo (RAWG o IGDB aún por ver cual utilizar).

CREATE TABLE games (
 id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 provider VARCHAR(20) NOT NULL,
 external_id BIGINT NOT NULL,
 name VARCHAR(255) NOT NULL,
 slug VARCHAR(255),
 summary TEXT,
 cover_url VARCHAR(500),
 released_on DATE,
 genres TEXT,
 platforms TEXT,
 cached_at TIMESTAMPTZ NOT NULL DEFAULT now(),
 detail_cached_at TIMESTAMPTZ,
 CONSTRAINT uq_games_provider_external_id UNIQUE (provider, external_id)
);