package nextmeal.view;

import javafx.application.Application;
import javafx.stage.Stage;
import nextmeal.controller.LoginController;
import nextmeal.dao.DAOFactory;
import nextmeal.dao.DAOFactoryProvider;
import nextmeal.dao.PersistenceMode;
import nextmeal.view.javafx.LoginGraphicController;
import nextmeal.view.javafx.MainMenuGraphicController;
import nextmeal.view.javafx.SceneNavigator;

public class MainFX extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        DAOFactoryProvider.getInstance().initialize(PersistenceMode.FILE);   // per ora fisso
        DAOFactory daoFactory = DAOFactoryProvider.getInstance().getDaoFactory();

        SceneNavigator navigator = new SceneNavigator(stage);

        LoginGraphicController login = navigator.show("/login.fxml");
        login.setLoginController(new LoginController(daoFactory.getUserDAO()));
        login.setOnSuccess(() -> {
            MainMenuGraphicController menu = navigator.show("/menu.fxml");
            menu.setOnSearch(() -> {
                // qui apriro la pagina della dispensa
            });
        });

        stage.setTitle("NextMeal");
        stage.show();
    }
}
