package nextmeal.view.javafx;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import nextmeal.bean.PantryItemBean;
import nextmeal.bean.ProductBean;
import nextmeal.controller.ManagePantryController;
import nextmeal.exception.DAOException;
import nextmeal.exception.InvalidInputException;

import java.util.List;
import java.util.Locale;

public class ManagePantryGraphicController {

    @FXML private Spinner<Integer> quantitySpinner;
    @FXML private DatePicker datePicker;
    @FXML private Label messageLabel;
    @FXML private TextField searchField;
    @FXML private ListView<String> suggestions;

    private List<ProductBean> products;

    private ManagePantryController controller;
    private Runnable onBack;
    private Runnable onView;

    public void setController(ManagePantryController controller) {

        this.controller = controller;
        products = controller.getProducts();
        searchField.textProperty().addListener((observable, oldText, newText) -> showSuggestions(newText));
        quantitySpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));

    }

    private void showSuggestions(String text) {

        suggestions.getItems().clear();
        for (ProductBean product : products) {
            if (!text.isBlank() && product.getName().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT))) {
                suggestions.getItems().add(product.getName());
            }
        }
        // la nascondo se non c'è niente o se ho già scritto il nome completo
        boolean show = !suggestions.getItems().isEmpty() && findProduct(text) == null;
        suggestions.setVisible(show);
        suggestions.setManaged(show);

    }

    private ProductBean findProduct(String name) {

        for (ProductBean product : products) {
            if (product.getName().equalsIgnoreCase(name.trim())) {
                return product;
            }
        }
        return null;

    }

    public void setOnView(Runnable onView) {
        this.onView = onView;
    }

    @FXML
    private void onViewClick() {
        onView.run();
    }

    @FXML
    private void onSuggestionClick() {

        String name = suggestions.getSelectionModel().getSelectedItem();
        if (name != null) {
            searchField.setText(name);
        }

    }

    @FXML
    private void onAddClick() {

        PantryItemBean bean = new PantryItemBean(findProduct(searchField.getText()),
                quantitySpinner.getValue(), datePicker.getValue());
        try {
            controller.saveItem(bean);
            messageLabel.setText(bean.getProduct().getName() + " saved");
        } catch (InvalidInputException | DAOException e) {
            messageLabel.setText(e.getMessage());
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
