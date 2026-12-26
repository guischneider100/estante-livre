CREATE TABLE transactions (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    book_id BIGINT REFERENCES books(id) NOT NULL,
    user_id BIGINT REFERENCES users(id) NOT NULL,
    type VARCHAR(30) NOT NULL,
    confirmation_status VARCHAR(30) NOT NULL,
    origin_library_id BIGINT REFERENCES libraries(id),
    destination_library_id BIGINT REFERENCES libraries(id),
    previous_book_status VARCHAR(30),
    previous_borrower_id BIGINT REFERENCES users(id),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);