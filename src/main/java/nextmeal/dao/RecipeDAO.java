package nextmeal.dao;

import nextmeal.model.Recipe;

import java.util.List;

public interface RecipeDAO {

    public List<Recipe> getPersonalRecipes();
}
