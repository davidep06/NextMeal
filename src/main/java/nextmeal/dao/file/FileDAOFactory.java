package nextmeal.dao.file;

import nextmeal.dao.*;
import nextmeal.exception.DAOException;

public class FileDAOFactory implements DAOFactory {

    private final UserDAO userDAO;
    private final ProductDAO productDAO;
    private final PantryItemDAO pantryItemDAO;
    private final RecipeDAO recipeDAO;

    public FileDAOFactory() throws DAOException {
        this.userDAO = new FileUserDAO();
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
