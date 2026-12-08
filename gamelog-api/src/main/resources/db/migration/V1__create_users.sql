CREATE TABLE users (
 id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 username VARCHAR(30) NOT NULL,
 email VARCHAR(255) NOT NULL,
 password_hash VARCHAR(100) NOT NULL,
 bio VARCHAR(500),
 avatar_updated_at TIMESTAMPTZ,
 created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
 CONSTRAINT ck_users_username CHECK (username ~ '^[A-Za-z0-9_.]{3,30}$')
);

-- Unicidad sin distinguir mayúsculas: no puede haber dos usuarios iguales cuya única diferencia sea
-- mayúscula o minúscula(por ejemplo Ana y ana no pueden ser dos usuarios distintos).

-- Se indexa upper(...) porque es lo que genera Spring Data en findBy...IgnoreCase /existsBy...IgnoreCase,
-- de modo que estas mismas consultas usan el índice.

CREATE UNIQUE INDEX uq_users_username ON users (upper(username));
CREATE UNIQUE INDEX uq_users_email ON users (upper(email));

-- El avatar tiene su propia tabla para evitar cargar los bytes en cada consulta de usuarios.

CREATE TABLE user_avatars (
 user_id BIGINT PRIMARY KEY REFERENCES users (id) ON DELETE CASCADE,
 content_type VARCHAR(50) NOT NULL,
 data BYTEA NOT NULL
);