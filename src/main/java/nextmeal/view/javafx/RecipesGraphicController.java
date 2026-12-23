package nextmeal.view.javafx;

import javafx.fxml.FXML;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import nextmeal.bean.RecipeBean;
import nextmeal.bean.SearchResultBean;

import java.util.function.Consumer;

public class RecipesGraphicController {

    @FXML private VBox recipesBox;
    @FXML private Label messageLabel;

    private Consumer<RecipeBean> onSelect;
    private Runnable onBack;

    public void setResult(SearchResultBean result) {
        if (!result.isApiAvailable()) {
            messageLabel.setText("Online recipes not available");
        } else if (result.getRecipes().isEmpty()) {
            messageLabel.setText("No recipes found");
        }
        int count = 0;
        for (RecipeBean recipe : result.getRecipes()) {
            count++;
            Hyperlink link = new Hyperlink(count + ". " + recipe.getName());
            link.setWrapText(true);
            link.setStyle("-fx-text-fill: #2B2B2B; -fx-font-family: 'Segoe UI'; -fx-font-size: 16px; -fx-border-color: transparent;");
            link.setOnAction(event -> onSelect.accept(recipe));
            recipesBox.getChildren().add(link);
        }
    }

    public void setOnSelect(Consumer<RecipeBean> onSelect) {
        this.onSelect = onSelect;
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    @FXML
    private void onBackClick() {
        onBack.run();
    }

}
