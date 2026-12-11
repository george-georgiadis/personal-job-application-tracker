CREATE TABLE companies (
    id uuid PRIMARY KEY ,
    user_id uuid NOT NULL,
    name TEXT NOT NULL ,
    website VARCHAR(255),
    industry TEXT,
    location VARCHAR(255),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at timestamptz NOT NULL ,
    updated_at timestamptz NOT NULL,
    CONSTRAINT fk_companies_user
                       FOREIGN KEY (user_id)
                       REFERENCES users (id)
                       ON DELETE CASCADE
);

CREATE UNIQUE INDEX idx_companies_user_lower
    ON companies (user_id, LOWER(name));