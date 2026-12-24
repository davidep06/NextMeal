package nextmeal.view.javafx;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import nextmeal.bean.PantryItemBean;
import nextmeal.bean.ProductBean;
import nextmeal.bean.SearchResultBean;
import nextmeal.controller.SearchRecipeController;
import nextmeal.exception.InvalidInputException;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class PantryGraphicController {

    @FXML
    private VBox itemsBox;
    @FXML private Label errorLabel;

    private SearchRecipeController searchController;
    private Consumer<SearchResultBean> onResults;
    private Runnable onBack;

    public void setSearchController(SearchRecipeController searchController) {
        this.searchController = searchController;
        for (PantryItemBean item : searchController.getAvailableBeanPantryItems()) {
            String text = item.getProduct().getName()
                        + "  x" + item.getQuantity()
                        + "  -  " + item.getDaysUntilExpiration()
                        + " days left";
            CheckBox box = new CheckBox(text);
            box.setUserData(item.getProduct());
            box.setMaxWidth(Double.MAX_VALUE);

            String color = item.isExpiringSoon() ? "#FF474C" : "#F1F1F1";
            box.setStyle("-fx-background-color: "
                        + color
                        + "; -fx-background-radius: 10; -fx-padding: 10; -fx-font-size: 14px; -fx-cursor: hand;");

            itemsBox.getChildren().add(box);
        }
    }

    public void setOnResults(Consumer<SearchResultBean> onResults) {
        this.onResults = onResults;
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    @FXML
    private void onFindClick() {
        List<ProductBean> selected = new ArrayList<>();
        for (Node node : itemsBox.getChildren()) {
            if (((CheckBox) node).isSelected()) {
                selected.add((ProductBean) node.getUserData());
            }
        }
        try {
            onResults.accept(searchController.search(selected));
        } catch (InvalidInputException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onBackClick() {
        onBack.run();
    }

}
