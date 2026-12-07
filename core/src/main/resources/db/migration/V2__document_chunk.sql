CREATE EXTENSION IF NOT EXISTS vector;
CREATE TABLE document_chunk (
    id         uuid PRIMARY KEY,
    content    text NOT NULL,
    metadata   jsonb NOT NULL DEFAULT '{}'::jsonb,
    embedding  vector(768) NOT NULL
);

CREATE INDEX document_chunk_embedding_idx
    ON document_chunk USING hnsw (embedding vector_cosine_ops);