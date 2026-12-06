CREATE TABLE IF NOT EXISTS sessions
(
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_Id    BIGINT      NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    hash_id    CHAR(64)    NOT NULL UNIQUE,
    created_at timestamptz not null default now(),
    expires_at timestamptz not null
);