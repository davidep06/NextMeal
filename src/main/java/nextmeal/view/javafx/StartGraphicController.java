package nextmeal.view.javafx;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import nextmeal.dao.PersistenceMode;

import java.util.function.Consumer;

public class StartGraphicController {

    @FXML private RadioButton fileButton;
    @FXML private RadioButton databaseButton;
    @FXML private Label errorLabel;

    private Consumer<PersistenceMode> onChoose;

    public void setOnChoose(Consumer<PersistenceMode> onChoose) {
        this.onChoose = onChoose;
    }

    public void showError(String message) {
        errorLabel.setText(message);
    }

    @FXML
    private void onEnterClick() {
        PersistenceMode mode = PersistenceMode.DEMO;
        if (fileButton.isSelected()) {
            mode = PersistenceMode.FILE;
        } else if (databaseButton.isSelected()) {
            mode = PersistenceMode.DBMS;
        }
        onChoose.accept(mode);
    }

    @FXML
    private void onExitClick() {
        Platform.exit();
    }

}
