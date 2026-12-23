package nextmeal;

import javafx.application.Application;
import nextmeal.boundary.TheMealApiBoundary;
import nextmeal.controller.LoginController;
import nextmeal.controller.SearchRecipeController;
import nextmeal.controller.ViewRecipeDetailsController;
import nextmeal.dao.DAOFactory;
import nextmeal.dao.DAOFactoryProvider;
import nextmeal.dao.PersistenceMode;
import nextmeal.exception.DAOException;
import nextmeal.view.MainFX;
import nextmeal.view.cli.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        if (args.length > 0 && args[0].equalsIgnoreCase("cli")) {
            runCli();
        } else {
            Application.launch(MainFX.class, args);
        }
    }

    private static void runCli() {

        Scanner scanner = new Scanner(System.in);
        PersistenceMode mode = new PersistenceModeCLI(scanner).choose();
        if (mode == null) {
            return;
        }

        // la modalità la scelgo una volta sola, qui all'avvio
        try {
            DAOFactoryProvider.getInstance().initialize(mode);
        } catch (DAOException e) {
            System.out.println("Cannot start: " + e.getMessage());
            return;
        }

        DAOFactory daoFactory = DAOFactoryProvider.getInstance().getDaoFactory();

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
