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
    }

    @Override
    public List<Recipe> getPersonalRecipes() {
        return List.copyOf(recipes);
    }
}
