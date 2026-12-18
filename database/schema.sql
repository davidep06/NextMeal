DROP DATABASE IF EXISTS nextmeal;
CREATE DATABASE nextmeal;
USE nextmeal;

CREATE TABLE users (
    username VARCHAR(50)  NOT NULL,
    password VARCHAR(100) NOT NULL,
    PRIMARY KEY (username)
);

INSERT INTO users (username, password) VALUES
    ('User1', 'pass1'),
    ('User2', 'pass2'),
    ('User3', 'pass3'),
    ('User4', 'pass4'),
    ('User5', 'pass5');

CREATE TABLE products (
    name     VARCHAR(100) NOT NULL,
    category VARCHAR(50)  NOT NULL,
    PRIMARY KEY (name)
);

INSERT INTO products (name, category) VALUES
    ('Eggs', 'Dairy'),
    ('Milk', 'Dairy'),
    ('Butter', 'Dairy'),
    ('Parmesan', 'Dairy'),
    ('Pecorino', 'Dairy'),
    ('Mozzarella', 'Dairy'),
    ('Chicken Breast', 'Meat'),
    ('Guanciale', 'Meat'),
    ('Beef', 'Meat'),
    ('Tomato', 'Vegetable'),
    ('Garlic', 'Vegetable'),
    ('Onion', 'Vegetable'),
    ('Potato', 'Vegetable'),
    ('Carrot', 'Vegetable'),
    ('Rice', 'Grains'),
    ('Spaghetti', 'Grains'),
    ('Pasta', 'Grains'),
    ('Flour', 'Grains'),
    ('Black Pepper', 'Spices'),
    ('Salt', 'Spices'),
    ('Olive Oil', 'Oils');

CREATE TABLE pantry_items (
    product_name    VARCHAR(100) NOT NULL,
    quantity        INT          NOT NULL,
    expiration_date DATE         NOT NULL,
    PRIMARY KEY (product_name),
    FOREIGN KEY (product_name) REFERENCES products (name)
);

INSERT INTO pantry_items (product_name, quantity, expiration_date) VALUES
    ('Milk', 1, '2026-12-17'),
    ('Chicken Breast', 2, '2026-12-18'),
    ('Eggs', 6, '2026-12-20'),
    ('Tomato', 4, '2026-12-21'),
    ('Garlic', 3, '2026-12-28'),
    ('Rice', 1, '2027-01-17');

CREATE TABLE recipes (
    name         VARCHAR(100) NOT NULL,
    instructions VARCHAR(500) NOT NULL,
    PRIMARY KEY (name)
);

CREATE TABLE recipe_products (
    recipe_name  VARCHAR(100) NOT NULL,
    product_name VARCHAR(100) NOT NULL,
    PRIMARY KEY (recipe_name, product_name),
    FOREIGN KEY (recipe_name) REFERENCES recipes (name),
    FOREIGN KEY (product_name) REFERENCES products (name)
);

INSERT INTO recipes (name, instructions) VALUES
    ('Omelette', 'Beat the eggs with the milk, then cook the mixture in a hot pan until set.'),
    ('Garlic Chicken', 'Fry the chopped garlic, add the sliced chicken breast and cook until golden.'),
    ('Tomato Rice', 'Boil the rice, then stir in the tomato and garlic cooked in a little oil.'),
    ('Spaghetti Carbonara', 'Cook the spaghetti, fry the guanciale, then toss everything off the heat with beaten eggs, grated pecorino and black pepper.'),
    ('Buttered Pasta', 'Boil the pasta, drain it and toss with butter and grated parmesan.'),
    ('Mashed Potatoes', 'Boil the potatoes until soft, drain them and mash with warm milk, butter and a pinch of salt.'),
    ('Tomato Pasta', 'Cook the garlic in olive oil, add the chopped tomatoes and simmer, then toss with the boiled pasta.'),
    ('Margherita Pizza', 'Make a dough with flour, water, salt and oil, spread it thin, top with tomato and mozzarella and bake until golden.'),
    ('Beef Stew', 'Brown the beef with the onion, add the potatoes, carrots and water, season with salt and simmer for an hour.'),
    ('Egg Fried Rice', 'Fry the onion and diced carrot, add the cooked rice, push it aside and scramble the eggs into it.'),
    ('Pancakes', 'Whisk flour, eggs and milk into a batter, then cook ladlefuls in a buttered pan for a minute on each side.'),
    ('Roast Chicken and Potatoes', 'Toss the chicken and potato wedges with garlic and olive oil, then roast until golden and cooked through.'),
    ('Caprese Salad', 'Slice the tomatoes and the mozzarella, alternate them on a plate and dress with olive oil.');

INSERT INTO recipe_products (recipe_name, product_name) VALUES
    ('Omelette', 'Eggs'),
    ('Omelette', 'Milk'),
    ('Garlic Chicken', 'Chicken Breast'),
    ('Garlic Chicken', 'Garlic'),
    ('Tomato Rice', 'Tomato'),
    ('Tomato Rice', 'Rice'),
    ('Tomato Rice', 'Garlic'),
    ('Spaghetti Carbonara', 'Spaghetti'),
    ('Spaghetti Carbonara', 'Guanciale'),
    ('Spaghetti Carbonara', 'Eggs'),
    ('Spaghetti Carbonara', 'Pecorino'),
    ('Spaghetti Carbonara', 'Black Pepper'),
    ('Buttered Pasta', 'Pasta'),
    ('Buttered Pasta', 'Butter'),
    ('Buttered Pasta', 'Parmesan'),
    ('Mashed Potatoes', 'Potato'),
    ('Mashed Potatoes', 'Butter'),
    ('Mashed Potatoes', 'Milk'),
    ('Mashed Potatoes', 'Salt'),
    ('Tomato Pasta', 'Pasta'),
    ('Tomato Pasta', 'Tomato'),
    ('Tomato Pasta', 'Garlic'),
    ('Tomato Pasta', 'Olive Oil'),
    ('Margherita Pizza', 'Flour'),
    ('Margherita Pizza', 'Tomato'),
    ('Margherita Pizza', 'Mozzarella'),
    ('Margherita Pizza', 'Olive Oil'),
    ('Margherita Pizza', 'Salt'),
    ('Beef Stew', 'Beef'),
    ('Beef Stew', 'Potato'),
    ('Beef Stew', 'Carrot'),
    ('Beef Stew', 'Onion'),
    ('Beef Stew', 'Salt'),
    ('Egg Fried Rice', 'Rice'),
    ('Egg Fried Rice', 'Eggs'),
    ('Egg Fried Rice', 'Onion'),
    ('Egg Fried Rice', 'Carrot'),
    ('Pancakes', 'Flour'),
    ('Pancakes', 'Eggs'),
    ('Pancakes', 'Milk'),
    ('Pancakes', 'Butter'),
    ('Roast Chicken and Potatoes', 'Chicken Breast'),
    ('Roast Chicken and Potatoes', 'Potato'),
    ('Roast Chicken and Potatoes', 'Garlic'),
    ('Roast Chicken and Potatoes', 'Olive Oil'),
    ('Caprese Salad', 'Tomato'),
    ('Caprese Salad', 'Mozzarella'),
    ('Caprese Salad', 'Olive Oil');
