package nextmeal.dao.demo;

import nextmeal.dao.DAOFactory;
import nextmeal.dao.PantryItemDAO;
import nextmeal.dao.ProductDAO;
import nextmeal.dao.RecipeDAO;

public class DemoDAOFactory implements DAOFactory {

    private final PantryItemDAO pantryItemDAO;
    private final ProductDAO productDAO;
    private final RecipeDAO recipeDAO;

    public DemoDAOFactory() {

        this.productDAO = new DemoProductDAO();
        this.pantryItemDAO = new DemoPantryItemsDAO(this.productDAO);
        this.recipeDAO = new DemoRecipeDAO(this.productDAO);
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
}
