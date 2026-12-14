package nextmeal;

import nextmeal.boundary.TheMealApiBoundary;
import nextmeal.controller.SearchRecipeController;
import nextmeal.controller.ViewRecipeDetailsController;
import nextmeal.dao.DAOFactory;
import nextmeal.dao.DAOFactoryProvider;
import nextmeal.dao.PersistenceMode;
import nextmeal.view.SearchRecipeCLI;
import nextmeal.view.ViewRecipeDetailsCLI;

public class Main {
    public static void main(String[] args) {

        // la modalità la scelgo una volta sola, qui all'avvio
        DAOFactoryProvider.getInstance().initialize(PersistenceMode.DEMO);
        DAOFactory daoFactory = DAOFactoryProvider.getInstance().getDaoFactory();
        TheMealApiBoundary apiBoundary = new TheMealApiBoundary();

        SearchRecipeController controller = new SearchRecipeController(apiBoundary, daoFactory.getRecipeDAO(), daoFactory.getProductDAO(), daoFactory.getPantryItemDAO());

        ViewRecipeDetailsController detailsController = new ViewRecipeDetailsController(apiBoundary);
        ViewRecipeDetailsCLI detailsCLI = new ViewRecipeDetailsCLI(detailsController);

        SearchRecipeCLI searchRecipeCLI = new SearchRecipeCLI(controller, detailsCLI);
        searchRecipeCLI.run();
    }
}
