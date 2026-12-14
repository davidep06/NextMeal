package nextmeal.controller;

import nextmeal.bean.RecipeBean;
import nextmeal.boundary.RecipeApiBoundary;
import nextmeal.common.RecipeSource;
import nextmeal.exception.RecipeApiException;

public class ViewRecipeDetailsController {

    private final RecipeApiBoundary recipeApiBoundary;

    public ViewRecipeDetailsController(RecipeApiBoundary recipeApiBoundary) {

        this.recipeApiBoundary = recipeApiBoundary;
    }

    public RecipeBean getRecipeDetails(RecipeBean recipe) throws RecipeApiException {

        if(recipe.getSource() == RecipeSource.API) {
            return recipeApiBoundary.getRecipeDetails(recipe.getName());
        }
        return recipe;

    }

}
