package nextmeal.dao.db;

import nextmeal.dao.*;
import nextmeal.exception.DAOException;

public class DbDAOFactory implements DAOFactory {

    private final UserDAO userDAO;
    private final ProductDAO productDAO;
    private final PantryItemDAO pantryItemDAO;
    private final RecipeDAO recipeDAO;

    public DbDAOFactory() throws DAOException {
        this.userDAO = new DbUserDAO();
        this.productDAO = new DbProductDAO();
        this.pantryItemDAO = new DbPantryItemDAO(productDAO);
        this.recipeDAO = new DbRecipeDAO(productDAO);
    }

    @Override
    public UserDAO getUserDAO() {
        return userDAO;
    }

    @Override
    public ProductDAO getProductDAO() {
        return productDAO;
    }

    @Override
    public PantryItemDAO getPantryItemDAO() {
        return pantryItemDAO;
    }

    @Override
    public RecipeDAO getRecipeDAO() {
        return recipeDAO;
    }

}
