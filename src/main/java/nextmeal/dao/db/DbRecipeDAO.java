package nextmeal.dao.db;

import nextmeal.common.RecipeSource;
import nextmeal.dao.ProductDAO;
import nextmeal.dao.RecipeDAO;
import nextmeal.exception.DAOException;
import nextmeal.model.Product;
import nextmeal.model.Recipe;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DbRecipeDAO implements RecipeDAO {

    private final List<Recipe> recipes = new ArrayList<>();

    public DbRecipeDAO(ProductDAO productDAO) throws DAOException {

        Map<String, String> instructions = new LinkedHashMap<>();
        Map<String, List<Product>> products = new LinkedHashMap<>();

        String query = """
                        SELECT r.name, r.instructions, rp.product_name
                        FROM recipes r
                        JOIN recipe_products rp ON r.name = rp.recipe_name
                        ORDER BY r.name
                        """;

        try (PreparedStatement stm = DbConnection.getInstance().getConnection().prepareStatement(query);
             ResultSet rs = stm.executeQuery()) {

            while (rs.next()) {
                String name = rs.getString("name");
                String productName = rs.getString("product_name");

                Product product = productDAO.find(productName);
                if (product == null) {
                    throw new DAOException("Unknown product in the recipes: " + productName);
                }

                instructions.put(name, rs.getString("instructions"));
                products.computeIfAbsent(name, key -> new ArrayList<>()).add(product);
            }

            for (Map.Entry<String, List<Product>> entry : products.entrySet()) {
                String name = entry.getKey();
                recipes.add(new Recipe(name, entry.getValue(), instructions.get(name), RecipeSource.PERSONAL));
            }

        } catch (SQLException e) {
            throw new DAOException("Cannot read the recipes from the database", e);
        }

    }

    @Override
    public List<Recipe> getPersonalRecipes() {
        return List.copyOf(recipes);
    }

}
