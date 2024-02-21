DROP TABLE Contient; 
DROP TABLE Utilise; 
DROP TABLE Commande; 
DROP TABLE Pizza; 
DROP TABLE Ingredients; 

-- MODIFIER UTILISATEUR EN COMMANDE CAR C'EST DES COMMANDE

CREATE TABLE Ingredients(ing_id SERIAL PRIMARY KEY, ing_nom text, ing_prix int);
CREATE TABLE Pizza(pizza_id SERIAL PRIMARY KEY, pizza_nom text, pizza_pates text, pizza_prix int);
CREATE TABLE Commande(commande_id SERIAL PRIMARY KEY, commande_user text, commande_date date, prix_final int);
CREATE TABLE Utilise(ing_id int, pizza_id int, CONSTRAINT pk_contient PRIMARY KEY (ing_id, pizza_id), CONSTRAINT fk_ing_id FOREIGN KEY (ing_id) REFERENCES Ingredients(ing_id), CONSTRAINT pizza_id FOREIGN KEY (pizza_id) REFERENCES Pizza(pizza_id));
CREATE TABLE Contient(commande_id int, pizza_id int, CONSTRAINT pk_commande PRIMARY KEY (commande_id, pizza_id), CONSTRAINT fk_commande_id FOREIGN KEY (commande_id) REFERENCES Commande(commande_id), CONSTRAINT pizza_id FOREIGN KEY (pizza_id) REFERENCES Pizza(pizza_id));


INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('lardon', 3);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Jambon', 4);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Cheddar', 2);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Champignon', 3);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Chévre', 4);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Miel', 5);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Ananas', 1);

INSERT INTO Pizza VALUES (1,'Chévre miel', 'fines', 11);
INSERT INTO Utilise VALUES (5, 1);
INSERT INTO Utilise VALUES (6, 1);

INSERT INTO Pizza VALUES (2,'Ananas', 'fines', 3);
INSERT INTO Utilise VALUES (7, 2);

INSERT INTO Commande VALUES (1, 'Quentin', '2004-12-21', 56);
INSERT INTO Utilise VALUES (1, 2);
