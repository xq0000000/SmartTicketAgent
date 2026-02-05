-- CREATE EXTENSION vector;

CREATE TABLE ticket_vector (
  id BIGSERIAL PRIMARY KEY,
  ticket_id BIGINT,
  content TEXT,
  embedding VECTOR(1536)
);

CREATE INDEX ON ticket_vector
USING ivfflat (embedding vector_cosine_ops);