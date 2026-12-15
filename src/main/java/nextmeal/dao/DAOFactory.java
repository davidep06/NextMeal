package nextmeal.dao;

public interface DAOFactory {

    public ProductDAO getProductDAO();
    public PantryItemDAO getPantryItemDAO();
    public RecipeDAO getRecipeDAO();
    public UserDAO getUserDAO();

}
