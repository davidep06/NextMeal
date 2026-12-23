package nextmeal.view;

import javafx.application.Application;
import javafx.stage.Stage;
import nextmeal.bean.SearchResultBean;
import nextmeal.boundary.TheMealApiBoundary;
import nextmeal.controller.LoginController;
import nextmeal.controller.SearchRecipeController;
import nextmeal.dao.DAOFactory;
import nextmeal.dao.DAOFactoryProvider;
import nextmeal.dao.PersistenceMode;
import nextmeal.view.javafx.*;

public class MainFX extends Application {

    private SceneNavigator navigator;
    private SearchRecipeController searchController;

    @Override
    public void start(Stage stage) throws Exception {

        DAOFactoryProvider.getInstance().initialize(PersistenceMode.FILE);   // per ora fisso
        DAOFactory daoFactory = DAOFactoryProvider.getInstance().getDaoFactory();

        navigator = new SceneNavigator(stage);
        searchController = new SearchRecipeController(new TheMealApiBoundary(), daoFactory.getRecipeDAO(),
                daoFactory.getProductDAO(), daoFactory.getPantryItemDAO());

        LoginGraphicController login = navigator.show("/login.fxml");
        login.setLoginController(new LoginController(daoFactory.getUserDAO()));
        login.setOnSuccess(this::showMenu);

        stage.setTitle("NextMeal");
        stage.show();
    }

    private void showMenu() {
        MainMenuGraphicController menu = navigator.show("/menu.fxml");
        menu.setOnSearch(this::showPantry);
    }

    private void showPantry() {
        PantryGraphicController pantry = navigator.show("/pantry.fxml");
        pantry.setSearchController(searchController);
        pantry.setOnBack(this::showMenu);
        pantry.setOnResults(result -> {
            pantry.setOnResults(this::showRecipes);
        });
    }

    private void showRecipes(SearchResultBean result) {
        RecipesGraphicController recipes = navigator.show("/recipes.fxml");
        recipes.setResult(result);
        recipes.setOnBack(this::showPantry);
        recipes.setOnSelect(recipe -> {
            // qui apriro il dettaglio della ricetta
        });
    }

}
