CREATE TABLE refresh_tokens (
    id          BIGSERIAL    PRIMARY KEY,
    user_id     BIGINT       NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    token_hash  VARCHAR(64)  NOT NULL UNIQUE,
    expires_at  TIMESTAMPTZ  NOT NULL,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    revoked_at  TIMESTAMPTZ,
    replaced_by VARCHAR(64),
    user_agent  VARCHAR(255),
    ip          VARCHAR(64)
);
CREATE INDEX idx_refresh_user ON refresh_tokens(user_id);
CREATE INDEX idx_refresh_expires ON refresh_tokens(expires_at) WHERE revoked_at IS NULL;

CREATE TABLE login_attempts (
    id         BIGSERIAL    PRIMARY KEY,
    identifier VARCHAR(128) NOT NULL,
    ip         VARCHAR(64),
    success    BOOLEAN      NOT NULL,
    reason     VARCHAR(64),
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);
CREATE INDEX idx_login_attempts_lookup ON login_attempts(identifier, created_at DESC);

CREATE TABLE email_verifications (
    id          BIGSERIAL    PRIMARY KEY,
    email       VARCHAR(128) NOT NULL,
    purpose     VARCHAR(32)  NOT NULL,
    code_hash   VARCHAR(64)  NOT NULL,
    expires_at  TIMESTAMPTZ  NOT NULL,
    consumed_at TIMESTAMPTZ,
    attempts    INT          NOT NULL DEFAULT 0,
    ip          VARCHAR(64),
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT ck_email_purpose CHECK (purpose IN ('REGISTER','RESET_PASSWORD'))
);
CREATE INDEX idx_email_verif_lookup ON email_verifications(email, purpose, created_at DESC);