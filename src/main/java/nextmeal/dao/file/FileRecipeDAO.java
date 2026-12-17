package nextmeal.dao.file;

import com.google.gson.*;
import nextmeal.common.RecipeSource;
import nextmeal.dao.ProductDAO;
import nextmeal.dao.RecipeDAO;
import nextmeal.exception.DAOException;
import nextmeal.model.Product;
import nextmeal.model.Recipe;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileRecipeDAO implements RecipeDAO {

    private static final Path FILE = Path.of("data", "recipes.json");
    private final List<Recipe> recipes;

    public FileRecipeDAO(ProductDAO productDAO) throws DAOException {

        try {

            recipes = new ArrayList<>();
            String json = Files.readString(FILE);
            JsonArray array = JsonParser.parseString(json).getAsJsonArray();
            for (JsonElement element : array) {
                JsonObject recipe = element.getAsJsonObject();
                String name = recipe.get("name").getAsString();
                String instructions = recipe.get("instructions").getAsString();

                List<Product> products = new ArrayList<>();
                for (JsonElement productElement : recipe.getAsJsonArray("products")) {
                    String productName = productElement.getAsString();
                    Product product = productDAO.find(productName);
                    if (product == null) {
                        throw new DAOException("Unknown product in the recipes file: " + productName);
                    }
                    products.add(product);
                }

                recipes.add(new Recipe(name, products, instructions, RecipeSource.PERSONAL));
            }

        } catch (IOException e) {
            throw new DAOException("Cannot read the recipes file", e);
        } catch (JsonParseException | IllegalStateException e) {
            throw new DAOException("The recipes file is not valid", e);
        }

    }

    @Override
    public List<Recipe> getPersonalRecipes() {
        return List.copyOf(recipes);
    }
}
