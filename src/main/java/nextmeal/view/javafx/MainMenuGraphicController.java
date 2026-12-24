package nextmeal.view.javafx;

import javafx.application.Platform;
import javafx.fxml.FXML;

public class MainMenuGraphicController {

    private Runnable onSearch;
    private Runnable onManagePantry;
    private Runnable onViewPantry;

    public void setOnManagePantry(Runnable onManagePantry) {
        this.onManagePantry = onManagePantry;
    }

    public void setOnViewPantry(Runnable onViewPantry) {
        this.onViewPantry = onViewPantry;
    }

    @FXML
    private void onViewPantryClick() {
        onViewPantry.run();
    }

    @FXML
    private void onPantryClick() {
        onManagePantry.run();
    }

    public void setOnSearch(Runnable onSearch) {
        this.onSearch = onSearch;
    }

    @FXML
    private void onSearchClick() {
        onSearch.run();
    }

    @FXML
    private void onExitClick() {
        Platform.exit();
    }

}
