CREATE TABLE conversation (
    id          uuid PRIMARY KEY,
    client_id   uuid NOT NULL,
    title       text NOT NULL,
    created_at  timestamptz NOT NULL DEFAULT now(),
    updated_at  timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ON conversation (client_id, updated_at DESC);

CREATE TABLE message (
    id               uuid PRIMARY KEY,
    conversation_id  uuid NOT NULL REFERENCES conversation(id) ON DELETE CASCADE,
    role             text NOT NULL,
    content          text NOT NULL,
    sources          jsonb,
    created_at       timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ON message (conversation_id, created_at);