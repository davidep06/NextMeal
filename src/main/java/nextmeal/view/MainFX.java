package nextmeal.view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import nextmeal.controller.LoginController;
import nextmeal.dao.DAOFactory;
import nextmeal.dao.DAOFactoryProvider;
import nextmeal.dao.PersistenceMode;
import nextmeal.view.javafx.LoginGraphicController;

public class MainFX extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        DAOFactoryProvider.getInstance().initialize(PersistenceMode.FILE);   // per ora fisso
        DAOFactory daoFactory = DAOFactoryProvider.getInstance().getDaoFactory();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));
        Parent root = loader.load();
        LoginGraphicController graphic = loader.getController();
        graphic.setLoginController(new LoginController(daoFactory.getUserDAO()));

        stage.setTitle("NextMeal");
        stage.setScene(new Scene(root));
        stage.show();
    }
}
