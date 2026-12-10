package nextmeal.boundary;

import nextmeal.bean.ProductBean;
import nextmeal.bean.RecipeBean;
import nextmeal.exception.RecipeApiException;

import java.util.List;

public interface RecipeApiBoundary {

    public List<RecipeBean> getRecipes(List<ProductBean> selectedProducts,
                                       List<ProductBean> pantryProducts) throws RecipeApiException;

    public RecipeBean getRecipeDetails(String recipeName) throws RecipeApiException;
}
