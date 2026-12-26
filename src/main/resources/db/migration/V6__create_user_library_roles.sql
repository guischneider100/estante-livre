CREATE TABLE user_library_roles (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id BIGINT REFERENCES users(id) NOT NULL,
    library_id BIGINT REFERENCES libraries(id) NOT NULL,
    role VARCHAR(30) NOT NULL,

    CONSTRAINT uk_user_library UNIQUE (user_id, library_id)
);