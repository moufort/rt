DROP TABLE Contient; 
DROP TABLE Commande; 
DROP TABLE Utilisateur; 
DROP TABLE Pizza; 
DROP TABLE Ingredients; 

-- MODIFIER UTILISATEUR EN COMMANDE CAR C'EST DES COMMANDE

CREATE TABLE Ingredients(ing_id SERIAL PRIMARY KEY, ing_nom text, ing_prix int);
CREATE TABLE Pizza(pizza_nom text PRIMARY KEY, pizza_pates text, pizza_prix int);
CREATE TABLE Utilisateur(user_id SERIAL PRIMARY KEY, user_nom text, user_date date);
CREATE TABLE Contient(ing_id int, pizza_nom text, CONSTRAINT pk_contient PRIMARY KEY (ing_id, pizza_nom), CONSTRAINT fk_ing_id FOREIGN KEY (ing_id) REFERENCES Ingredients(ing_id), CONSTRAINT fk_pizza_nom FOREIGN KEY (pizza_nom) REFERENCES Pizza(pizza_nom));
CREATE TABLE Commande(user_id int, pizza_nom text, CONSTRAINT pk_commande PRIMARY KEY (user_id, pizza_nom), CONSTRAINT fk_user_id FOREIGN KEY (user_id) REFERENCES Utilisateur(user_id), CONSTRAINT fk_pizza_nom FOREIGN KEY (pizza_nom) REFERENCES Pizza(pizza_nom));