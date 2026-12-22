package nextmeal.view.javafx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import nextmeal.bean.UserBean;
import nextmeal.controller.LoginController;
import nextmeal.exception.DAOException;
import nextmeal.exception.InvalidInputException;
import nextmeal.exception.LoginFailedException;

public class LoginGraphicController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private LoginController loginController;
    private Runnable onSuccess;

    public void setOnSuccess(Runnable onSuccess) {
        this.onSuccess = onSuccess;
    }

    public void setLoginController(LoginController loginController) {
        this.loginController = loginController;
    }

    @FXML
    private void onLoginClick() {
        try {
            loginController.login(new UserBean(usernameField.getText(), passwordField.getText()));
            onSuccess.run();
        } catch (InvalidInputException | LoginFailedException | DAOException e) {
            errorLabel.setText(e.getMessage());
        }
    }
}
