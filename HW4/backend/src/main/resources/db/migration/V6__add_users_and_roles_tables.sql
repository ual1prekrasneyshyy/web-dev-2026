CREATE TABLE users (
    id BIGSERIAL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    full_name VARCHAR(80) NOT NULL,
    birth_date DATE NOT NULL,
    PRIMARY KEY(id)
);

CREATE TABLE roles (
    id BIGSERIAL,
    name VARCHAR(30) NOT NULL,
    PRIMARY KEY(id)
);

CREATE TABLE users_roles (
    user_id BIGINT,
    role_id BIGINT,
    FOREIGN KEY(user_id) REFERENCES users(id),
    FOREIGN KEY(role_id) REFERENCES roles(id)
)

-- INSERT INTO roles (id, name) VALUES (nextval('roles_id_seq'), 'ROLE_ADMIN');
-- INSERT INTO roles (id, name) VALUES (nextval('roles_id_seq'), 'ROLE_USER');
--
-- -- some_pwd
-- INSERT INTO users (id, username, password, full_name, birth_date) VALUES (nextval('users_id_seq'), 'ual1', '$2y$12$7Cx.ie8WyryhFePrtVlo4.kpsHAcsDhENO0FoWcRHV.lDtu4dfx9O', 'Uali Amangaliyev', '2003-08-09');

