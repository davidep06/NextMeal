package nextmeal.view.cli;

import nextmeal.bean.ProductBean;
import nextmeal.bean.RecipeBean;
import nextmeal.controller.ViewRecipeDetailsController;
import nextmeal.exception.RecipeApiException;

public class ViewRecipeDetailsCLI {

    private final ViewRecipeDetailsController controller;

    public ViewRecipeDetailsCLI(ViewRecipeDetailsController controller) {
        this.controller = controller;
    }

    public void show(RecipeBean recipe) {

        try {

            RecipeBean details = controller.getRecipeDetails(recipe);
            System.out.println("\n" + details.getName() + "\n");
            System.out.println("Ingredients:");
            for (ProductBean product : details.getProducts()) {
                System.out.println("\t" + product.getName());
            }
            System.out.println("\nInstructions:\n" + details.getInstructions());

        } catch (RecipeApiException e) {
            System.out.println(e.getMessage());
        }

    }
}
