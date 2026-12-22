package nextmeal.view.javafx;

import javafx.application.Platform;
import javafx.fxml.FXML;

public class MainMenuGraphicController {

    private Runnable onSearch;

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
