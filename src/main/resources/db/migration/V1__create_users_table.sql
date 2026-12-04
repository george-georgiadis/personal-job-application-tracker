CREATE TABLE users (
    id uuid PRIMARY KEY ,
    email VARCHAR(255) NOT NULL ,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(255) NOT NULL DEFAULT 'USER',
        CHECK (role in ('USER', 'ADMIN')),
    created_at timestamptz NOT NULL ,
    updated_at timestamptz NOT NULL
);

CREATE UNIQUE INDEX idx_users_email_lower
ON users (LOWER(email));