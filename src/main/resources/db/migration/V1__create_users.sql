CREATE TABLE users (
    id                BIGSERIAL    PRIMARY KEY,
    username          VARCHAR(32)  NOT NULL,
    email             VARCHAR(128) NOT NULL,
    password_hash     VARCHAR(100) NOT NULL,
    display_name      VARCHAR(64),
    status            VARCHAR(16)  NOT NULL DEFAULT 'ACTIVE',
    token_version     INT          NOT NULL DEFAULT 0,
    failed_count      INT          NOT NULL DEFAULT 0,
    locked_until      TIMESTAMPTZ,
    email_verified_at TIMESTAMPTZ,
    last_login_at     TIMESTAMPTZ,
    created_at        TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at        TIMESTAMPTZ  NOT NULL DEFAULT now(),
    deleted_at        TIMESTAMPTZ,
    CONSTRAINT ck_users_status CHECK (status IN ('ACTIVE','LOCKED','DISABLED'))
);

CREATE UNIQUE INDEX uk_users_username_active
    ON users (lower(username)) WHERE deleted_at IS NULL;
CREATE UNIQUE INDEX uk_users_email_active
    ON users (lower(email))    WHERE deleted_at IS NULL;