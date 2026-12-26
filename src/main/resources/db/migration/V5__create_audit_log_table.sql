CREATE TABLE audit_logs (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    event_type VARCHAR(50) NOT NULL,
    book_id BIGINT REFERENCES books(id),
    user_id BIGINT REFERENCES users(id) NOT NULL,
    library_id BIGINT REFERENCES libraries(id),
    details TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);