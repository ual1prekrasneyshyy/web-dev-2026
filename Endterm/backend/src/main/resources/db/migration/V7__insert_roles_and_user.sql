INSERT INTO roles (id, name) VALUES (nextval('roles_id_seq'), 'ROLE_ADMIN');
INSERT INTO roles (id, name) VALUES (nextval('roles_id_seq'), 'ROLE_USER');

-- some_pwd
INSERT INTO users (id, username, password, full_name, birth_date) VALUES (nextval('users_id_seq'), 'ual1', '$2y$12$7Cx.ie8WyryhFePrtVlo4.kpsHAcsDhENO0FoWcRHV.lDtu4dfx9O', 'Uali Amangaliyev', '2003-08-09');
INSERT INTO users (id, username, password, full_name, birth_date) VALUES (nextval('users_id_seq'), 'usr1', '$2y$12$7Cx.ie8WyryhFePrtVlo4.kpsHAcsDhENO0FoWcRHV.lDtu4dfx9O', 'First User', '2000-01-02');


INSERT INTO users_roles (user_id, role_id) VALUES ((SELECT id FROM users LIMIT 1), (SELECT id FROM roles WHERE name='ROLE_ADMIN'));
INSERT INTO users_roles (user_id, role_id) VALUES ((SELECT id FROM users LIMIT 1), (SELECT id FROM roles WHERE name='ROLE_USER'));
INSERT INTO users_roles (user_id, role_id) VALUES ((SELECT id FROM users LIMIT 1 OFFSET 1), (SELECT id FROM roles WHERE name='ROLE_USER'));