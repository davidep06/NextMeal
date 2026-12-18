package nextmeal;

import nextmeal.boundary.TheMealApiBoundary;
import nextmeal.controller.LoginController;
import nextmeal.controller.SearchRecipeController;
import nextmeal.controller.ViewRecipeDetailsController;
import nextmeal.dao.DAOFactory;
import nextmeal.dao.DAOFactoryProvider;
import nextmeal.dao.PersistenceMode;
import nextmeal.exception.DAOException;
import nextmeal.view.LoginCLI;
import nextmeal.view.MainMenuCLI;
import nextmeal.view.SearchRecipeCLI;
import nextmeal.view.ViewRecipeDetailsCLI;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // la modalità la scelgo una volta sola, qui all'avvio
        try {
            DAOFactoryProvider.getInstance().initialize(PersistenceMode.DBMS);
        } catch (DAOException e) {
            System.out.println("Cannot start: " + e.getMessage());
            return;
        }

        DAOFactory daoFactory = DAOFactoryProvider.getInstance().getDaoFactory();

        Scanner scanner = new Scanner(System.in);

        TheMealApiBoundary apiBoundary = new TheMealApiBoundary();

        SearchRecipeController controller = new SearchRecipeController(apiBoundary, daoFactory.getRecipeDAO(), daoFactory.getProductDAO(), daoFactory.getPantryItemDAO());
        ViewRecipeDetailsController detailsController = new ViewRecipeDetailsController(apiBoundary);
        ViewRecipeDetailsCLI detailsCLI = new ViewRecipeDetailsCLI(detailsController);

        SearchRecipeCLI searchRecipeCLI = new SearchRecipeCLI(controller, scanner, detailsCLI);
        MainMenuCLI mainMenuCLI = new MainMenuCLI(scanner, searchRecipeCLI);

        LoginController loginController = new LoginController(daoFactory.getUserDAO());
        LoginCLI loginCLI = new LoginCLI(scanner, loginController);

        if (loginCLI.run()) {
            mainMenuCLI.run();
        }

    }
}
