package nextmeal.dao.file;

import nextmeal.dao.*;
import nextmeal.dao.demo.DemoDAOFactory;
import nextmeal.exception.DAOException;

public class FileDAOFactory implements DAOFactory {

    private final DAOFactory demo = new DemoDAOFactory();
    private final UserDAO userDAO;
    private final ProductDAO productDAO;

    public FileDAOFactory() throws DAOException {
        this.userDAO = new FileUserDAO();
        this.productDAO = new FileProductDAO();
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
        return demo.getPantryItemDAO();
    }

    @Override
    public RecipeDAO getRecipeDAO() {
        return demo.getRecipeDAO();
    }

}
