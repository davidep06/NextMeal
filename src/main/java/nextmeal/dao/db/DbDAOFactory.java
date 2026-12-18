package nextmeal.dao.db;

import nextmeal.dao.*;
import nextmeal.dao.file.FilePantryItemDAO;
import nextmeal.dao.file.FileProductDAO;
import nextmeal.dao.file.FileRecipeDAO;
import nextmeal.exception.DAOException;

public class DbDAOFactory implements DAOFactory {

    private final UserDAO userDAO;
    private final ProductDAO productDAO;
    private final PantryItemDAO pantryItemDAO;
    private final RecipeDAO recipeDAO;

    // per ora solo gli utenti sono nel database, gli altri DAO restano su file
    public DbDAOFactory() throws DAOException {
        this.userDAO = new DbUserDAO();
        this.productDAO = new FileProductDAO();
        this.pantryItemDAO = new FilePantryItemDAO(productDAO);
        this.recipeDAO = new FileRecipeDAO(productDAO);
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
