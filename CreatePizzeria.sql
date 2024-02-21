DROP TABLE Contient; 
DROP TABLE Utilise; 
DROP TABLE Commande; 
DROP TABLE Pizza; 
DROP TABLE Ingredients; 

-- MODIFIER UTILISATEUR EN COMMANDE CAR C'EST DES COMMANDE

CREATE TABLE Ingredients(ing_id SERIAL PRIMARY KEY, ing_nom text, ing_prix int);
CREATE TABLE Pizza(pizza_nom text PRIMARY KEY, pizza_pates text, pizza_prix int);
CREATE TABLE Commande(commande_id SERIAL PRIMARY KEY, commande_user text, commande_date date, prix_final int);
CREATE TABLE Utilise(ing_id int, pizza_nom text, CONSTRAINT pk_contient PRIMARY KEY (ing_id, pizza_nom), CONSTRAINT fk_ing_id FOREIGN KEY (ing_id) REFERENCES Ingredients(ing_id), CONSTRAINT fk_pizza_nom FOREIGN KEY (pizza_nom) REFERENCES Pizza(pizza_nom));
CREATE TABLE Contient(commande_id int, pizza_nom text, CONSTRAINT pk_commande PRIMARY KEY (commande_id, pizza_nom), CONSTRAINT fk_commande_id FOREIGN KEY (commande_id) REFERENCES Utilisateur(commande_id), CONSTRAINT fk_pizza_nom FOREIGN KEY (pizza_nom) REFERENCES Pizza(pizza_nom));


INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('lardon', 3);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Jambon', 4);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Cheddar', 2);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Champignon', 3);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Chévre', 4);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Miel', 5);
INSERT INTO ingredients(ing_nom, ing_prix)  VALUES ('Ananas', 1);