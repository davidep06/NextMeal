package nextmeal.dao.demo;

import nextmeal.dao.*;

public class DemoDAOFactory implements DAOFactory {

    private final PantryItemDAO pantryItemDAO;
    private final ProductDAO productDAO;
    private final RecipeDAO recipeDAO;
    private final UserDAO userDAO;

    public DemoDAOFactory() {

        // uso un solo dao dei prodotti per tutti, altrimenti avrei dei doppioni
        this.productDAO = new DemoProductDAO();
        this.pantryItemDAO = new DemoPantryItemsDAO(this.productDAO);
        this.recipeDAO = new DemoRecipeDAO(this.productDAO);
        this.userDAO = new DemoUserDAO();
    }

    @Override
    public PantryItemDAO getPantryItemDAO() {
        return pantryItemDAO;
    }

    @Override
    public ProductDAO getProductDAO() {
        return productDAO;
    }

    @Override
    public RecipeDAO getRecipeDAO() {
        return recipeDAO;
    }

    @Override
    public UserDAO getUserDAO() {
        return userDAO;
    }
}
