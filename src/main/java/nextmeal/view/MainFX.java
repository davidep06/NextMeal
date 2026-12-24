package nextmeal.view;

import javafx.application.Application;
import javafx.stage.Stage;
import nextmeal.bean.RecipeBean;
import nextmeal.bean.SearchResultBean;
import nextmeal.boundary.TheMealApiBoundary;
import nextmeal.controller.LoginController;
import nextmeal.controller.ManagePantryController;
import nextmeal.controller.SearchRecipeController;
import nextmeal.controller.ViewRecipeDetailsController;
import nextmeal.dao.DAOFactory;
import nextmeal.dao.DAOFactoryProvider;
import nextmeal.dao.PersistenceMode;
import nextmeal.exception.DAOException;
import nextmeal.view.javafx.*;

public class MainFX extends Application {

    private SceneNavigator navigator;
    private SearchRecipeController searchController;
    private ViewRecipeDetailsController detailsController;
    private ManagePantryController managePantryController;

    @Override
    public void start(Stage stage) throws Exception {

        navigator = new SceneNavigator(stage);
        showStart();
        stage.setTitle("NextMeal");
        stage.show();

    }

    private void showStart() {
        StartGraphicController startPage = navigator.show("/start.fxml");
        startPage.setOnChoose(mode -> {
            try {
                DAOFactoryProvider.getInstance().initialize(mode);
                showLogin();
            } catch (DAOException e) {
                startPage.showError(e.getMessage());
            }
        });
    }

    private void showLogin() {
        DAOFactory daoFactory = DAOFactoryProvider.getInstance().getDaoFactory();
        TheMealApiBoundary apiBoundary = new TheMealApiBoundary();
        searchController = new SearchRecipeController(apiBoundary, daoFactory.getRecipeDAO(),
                daoFactory.getProductDAO(), daoFactory.getPantryItemDAO());
        detailsController = new ViewRecipeDetailsController(apiBoundary);

        managePantryController = new ManagePantryController(daoFactory.getPantryItemDAO(), daoFactory.getProductDAO());

        LoginGraphicController login = navigator.show("/login.fxml");
        login.setLoginController(new LoginController(daoFactory.getUserDAO()));
        login.setOnSuccess(this::showMenu);
    }

    private void showMenu() {
        MainMenuGraphicController menu = navigator.show("/menu.fxml");
        menu.setOnSearch(this::showPantry);
        menu.setOnManagePantry(this::showManagePantry);
        menu.setOnViewPantry(() -> showPantryList(this::showMenu));
    }

    private void showPantry() {
        PantryGraphicController pantry = navigator.show("/pantry.fxml");
        pantry.setSearchController(searchController);
        pantry.setOnBack(this::showMenu);
        pantry.setOnResults(this::showRecipes);
    }

    private void showRecipes(SearchResultBean result) {
        RecipesGraphicController recipes = navigator.show("/recipes.fxml");
        recipes.setResult(result);
        recipes.setOnBack(this::showPantry);
        recipes.setOnSelect(recipe -> showDetails(recipe, result));
    }

    private void showDetails(RecipeBean recipe, SearchResultBean result) {
        DetailsGraphicController details = navigator.show("/details.fxml");
        details.setRecipe(detailsController, recipe);
        details.setOnBack(() -> showRecipes(result));
    }

    private void showManagePantry() {
        ManagePantryGraphicController page = navigator.show("/manage-pantry.fxml");
        page.setController(managePantryController);
        page.setOnBack(this::showMenu);
        page.setOnView(() -> showPantryList(this::showManagePantry));
    }

    private void showPantryList(Runnable back) {
        PantryListGraphicController page = navigator.show("/pantry-list.fxml");
        page.setController(managePantryController);
        page.setOnBack(back);
    }

}
