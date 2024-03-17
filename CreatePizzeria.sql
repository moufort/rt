DROP TABLE IF EXISTS contient;
DROP TABLE IF EXISTS utilise;
DROP TABLE IF EXISTS commande;
DROP TABLE IF EXISTS pizza;
DROP TABLE IF EXISTS ingredients;
DROP TABLE IF EXISTS users;

CREATE TABLE IF NOT EXISTS ingredients (
    ing_id SERIAL PRIMARY KEY,
    ing_name VARCHAR(64) UNIQUE NOT NULL, 
    ing_price DECIMAL(5,2)
);

CREATE TABLE IF NOT EXISTS pizza (
    piz_id SERIAL PRIMARY KEY,
    piz_name VARCHAR(64) UNIQUE NOT NULL,
    piz_crust VARCHAR(64),
    piz_price DECIMAL(5,2)
);

CREATE TABLE IF NOT EXISTS commande (
    com_id SERIAL PRIMARY KEY, 
    com_user VARCHAR(64), 
    com_date DATE, 
    com_price DECIMAL(5,2)
);

CREATE TABLE IF NOT EXISTS users (
    users_id SERIAL PRIMARY KEY,
    users_login VARCHAR(64) NOT NULL, 
    users_pwd VARCHAR(64)
);

CREATE TABLE IF NOT EXISTS utilise (
    ing_id INTEGER NOT NULL, 
    piz_id INTEGER NOT NULL, 
    PRIMARY KEY (ing_id, piz_id), 
    FOREIGN KEY (ing_id) REFERENCES ingredients(ing_id) ON UPDATE CASCADE ON DELETE CASCADE,
    FOREIGN KEY (piz_id) REFERENCES pizza(piz_id) ON UPDATE CASCADE ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS contient (
    com_id INTEGER NOT NULL, 
    piz_id INTEGER NOT NULL,
    PRIMARY KEY (com_id, piz_id),
    FOREIGN KEY (com_id) REFERENCES commande(com_id) ON UPDATE CASCADE ON DELETE CASCADE, 
    FOREIGN KEY (piz_id) REFERENCES pizza(piz_id) ON UPDATE CASCADE ON DELETE CASCADE
);

INSERT INTO ingredients(ing_name, ing_price)  VALUES ('Lardon', 3);
INSERT INTO ingredients(ing_name, ing_price)  VALUES ('Jambon', 4);
INSERT INTO ingredients(ing_name, ing_price)  VALUES ('Cheddar', 2);
INSERT INTO ingredients(ing_name, ing_price)  VALUES ('Champignon', 3);
INSERT INTO ingredients(ing_name, ing_price)  VALUES ('Chèvre', 4);
INSERT INTO ingredients(ing_name, ing_price)  VALUES ('Miel', 5);
INSERT INTO ingredients(ing_name, ing_price)  VALUES ('Ananas', 1);

INSERT INTO pizza (piz_name, piz_crust, piz_price) VALUES ('Chèvre miel', 'fines', 11);
INSERT INTO pizza (piz_name, piz_crust, piz_price) VALUES ('Ananas', 'fines', 3);

INSERT INTO utilise VALUES (5, 1);
INSERT INTO utilise VALUES (6, 1);
INSERT INTO utilise VALUES (7, 2);

INSERT INTO commande (com_user, com_date, com_price) VALUES ('Quentin', '2004-12-21', 56);
INSERT INTO contient VALUES (1, 2);

INSERT INTO users(users_login, users_pwd)  VALUES ('user', 'user');
