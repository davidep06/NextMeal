package nextmeal.dao.file;

import nextmeal.dao.*;
import nextmeal.dao.demo.DemoDAOFactory;
import nextmeal.exception.DAOException;

public class FileDAOFactory implements DAOFactory {

    private final DAOFactory demo = new DemoDAOFactory();
    private final UserDAO userDAO;

    public FileDAOFactory() throws DAOException {
        this.userDAO = new FileUserDAO();
    }

    @Override
    public UserDAO getUserDAO() {
        return userDAO;
    }

    @Override
    public ProductDAO getProductDAO() {
        return demo.getProductDAO();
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
