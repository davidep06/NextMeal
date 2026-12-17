package nextmeal.dao.demo;

import nextmeal.common.RecipeSource;
import nextmeal.dao.ProductDAO;
import nextmeal.dao.RecipeDAO;
import nextmeal.model.Recipe;

import java.util.ArrayList;
import java.util.List;

public class DemoRecipeDAO implements RecipeDAO {

    private final List<Recipe> recipes;

    public DemoRecipeDAO(ProductDAO productDAO) {

        this.recipes = new ArrayList<>();

        recipes.add(new Recipe("Omelette",
                List.of(productDAO.findOrCreate("Eggs", "Dairy"),
                        productDAO.findOrCreate("Milk", "Dairy")),
                "Beat the eggs with the milk, then cook the mixture in a hot pan until set.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Garlic Chicken",
                List.of(productDAO.findOrCreate("Chicken Breast", "Meat"),
                        productDAO.findOrCreate("Garlic", "Vegetable")),
                "Fry the chopped garlic, add the sliced chicken breast and cook until golden.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Tomato Rice",
                List.of(productDAO.findOrCreate("Tomato", "Vegetable"),
                        productDAO.findOrCreate("Rice", "Grains"),
                        productDAO.findOrCreate("Garlic", "Vegetable")),
                "Boil the rice, then stir in the tomato and garlic cooked in a little oil.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Spaghetti Carbonara",
                List.of(productDAO.findOrCreate("Spaghetti", "Grains"),
                        productDAO.findOrCreate("Guanciale", "Meat"),
                        productDAO.findOrCreate("Eggs", "Dairy"),
                        productDAO.findOrCreate("Pecorino", "Dairy"),
                        productDAO.findOrCreate("Black Pepper", "Spices")),
                "Cook the spaghetti, fry the guanciale, then toss everything off the heat with beaten eggs, grated pecorino and black pepper.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Buttered Pasta",
                List.of(productDAO.findOrCreate("Pasta", "Grains"),
                        productDAO.findOrCreate("Butter", "Dairy"),
                        productDAO.findOrCreate("Parmesan", "Dairy")),
                "Boil the pasta, drain it and toss with butter and grated parmesan.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Mashed Potatoes",
                List.of(productDAO.findOrCreate("Potato", "Vegetable"),
                        productDAO.findOrCreate("Butter", "Dairy"),
                        productDAO.findOrCreate("Milk", "Dairy"),
                        productDAO.findOrCreate("Salt", "Spices")),
                "Boil the potatoes until soft, drain them and mash with warm milk, butter and a pinch of salt.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Tomato Pasta",
                List.of(productDAO.findOrCreate("Pasta", "Grains"),
                        productDAO.findOrCreate("Tomato", "Vegetable"),
                        productDAO.findOrCreate("Garlic", "Vegetable"),
                        productDAO.findOrCreate("Olive Oil", "Oils")),
                "Cook the garlic in olive oil, add the chopped tomatoes and simmer, then toss with the boiled pasta.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Margherita Pizza",
                List.of(productDAO.findOrCreate("Flour", "Grains"),
                        productDAO.findOrCreate("Tomato", "Vegetable"),
                        productDAO.findOrCreate("Mozzarella", "Dairy"),
                        productDAO.findOrCreate("Olive Oil", "Oils"),
                        productDAO.findOrCreate("Salt", "Spices")),
                "Make a dough with flour, water, salt and oil, spread it thin, top with tomato and mozzarella and bake until golden.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Beef Stew",
                List.of(productDAO.findOrCreate("Beef", "Meat"),
                        productDAO.findOrCreate("Potato", "Vegetable"),
                        productDAO.findOrCreate("Carrot", "Vegetable"),
                        productDAO.findOrCreate("Onion", "Vegetable"),
                        productDAO.findOrCreate("Salt", "Spices")),
                "Brown the beef with the onion, add the potatoes, carrots and water, season with salt and simmer for an hour.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Egg Fried Rice",
                List.of(productDAO.findOrCreate("Rice", "Grains"),
                        productDAO.findOrCreate("Eggs", "Dairy"),
                        productDAO.findOrCreate("Onion", "Vegetable"),
                        productDAO.findOrCreate("Carrot", "Vegetable")),
                "Fry the onion and diced carrot, add the cooked rice, push it aside and scramble the eggs into it.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Pancakes",
                List.of(productDAO.findOrCreate("Flour", "Grains"),
                        productDAO.findOrCreate("Eggs", "Dairy"),
                        productDAO.findOrCreate("Milk", "Dairy"),
                        productDAO.findOrCreate("Butter", "Dairy")),
                "Whisk flour, eggs and milk into a batter, then cook ladlefuls in a buttered pan for a minute on each side.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Roast Chicken and Potatoes",
                List.of(productDAO.findOrCreate("Chicken Breast", "Meat"),
                        productDAO.findOrCreate("Potato", "Vegetable"),
                        productDAO.findOrCreate("Garlic", "Vegetable"),
                        productDAO.findOrCreate("Olive Oil", "Oils")),
                "Toss the chicken and potato wedges with garlic and olive oil, then roast until golden and cooked through.", RecipeSource.PERSONAL));
        recipes.add(new Recipe("Caprese Salad",
                List.of(productDAO.findOrCreate("Tomato", "Vegetable"),
                        productDAO.findOrCreate("Mozzarella", "Dairy"),
                        productDAO.findOrCreate("Olive Oil", "Oils")),
                "Slice the tomatoes and the mozzarella, alternate them on a plate and dress with olive oil.", RecipeSource.PERSONAL));
    }

    @Override
    public List<Recipe> getPersonalRecipes() {
        return List.copyOf(recipes);
    }
}
