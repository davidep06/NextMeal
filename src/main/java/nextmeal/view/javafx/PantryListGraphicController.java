package nextmeal.view.javafx;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import nextmeal.bean.PantryItemBean;
import nextmeal.controller.ManagePantryController;
import nextmeal.exception.DAOException;

public class PantryListGraphicController {

    @FXML
    private VBox itemsBox;
    @FXML private Label messageLabel;

    private ManagePantryController controller;
    private Runnable onBack;

    private void remove(PantryItemBean item) {
        try {
            controller.deleteItem(item);
            showItems();
        } catch (DAOException e) {
            messageLabel.setText(e.getMessage());
        }
    }

    private void showItems() {
        itemsBox.getChildren().clear();
        for (PantryItemBean item : controller.showPantry()) {
            Label text = new Label(item.getProduct().getName() + "  x" + item.getQuantity()
                    + "  -  " + item.getExpirationDate());
            Region space = new Region();
            HBox.setHgrow(space, Priority.ALWAYS);
            Button remove = new Button("Remove");
            remove.setOnAction(event -> remove(item));

            HBox row = new HBox(10, text, space, remove);
            row.setAlignment(Pos.CENTER_LEFT);
            String color = item.getDaysUntilExpiration() < 0 ? "#FFCDD2" : "#F1F1F1";
            row.setStyle("-fx-background-color: " + color + "; -fx-background-radius: 10; -fx-padding: 8;");
            itemsBox.getChildren().add(row);
        }
    }

    public void setController(ManagePantryController controller) {
        this.controller = controller;
        showItems();
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    @FXML
    private void onBackClick() {
        onBack.run();
    }

}
