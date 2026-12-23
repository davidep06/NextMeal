package nextmeal.view.javafx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import nextmeal.bean.ProductBean;
import nextmeal.bean.RecipeBean;
import nextmeal.controller.ViewRecipeDetailsController;
import nextmeal.exception.RecipeApiException;

public class DetailsGraphicController {

    @FXML
    private Label nameLabel;
    @FXML private Label instructionsLabel;
    @FXML private FlowPane ingredientsBox;

    private Runnable onBack;

    public void setRecipe(ViewRecipeDetailsController controller, RecipeBean recipe) {
        try {
            RecipeBean details = controller.getRecipeDetails(recipe);
            nameLabel.setText(details.getName());
            for (ProductBean product : details.getProducts()) {
                Label chip = new Label(product.getName());
                chip.setStyle("-fx-background-color: #E8F5E9; -fx-text-fill: #1B5E20; "
                        + "-fx-background-radius: 12; -fx-padding: 5 12; -fx-font-size: 13px;");
                ingredientsBox.getChildren().add(chip);
            }
            instructionsLabel.setText(details.getInstructions());
        } catch (RecipeApiException e) {
            nameLabel.setText(recipe.getName());
            instructionsLabel.setText(e.getMessage());
        }
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    @FXML
    private void onBackClick() {
        onBack.run();
    }
}
