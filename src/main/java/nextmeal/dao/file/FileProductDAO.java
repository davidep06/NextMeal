package nextmeal.dao.file;

import com.google.gson.*;
import nextmeal.dao.ProductDAO;
import nextmeal.exception.DAOException;
import nextmeal.model.Product;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.List;

public class FileProductDAO implements ProductDAO {

    private static final Path FILE = Path.of("data", "products.json");
    private final Map<String, Product> products = new HashMap<>();

    public FileProductDAO() throws DAOException {

        try {

            String json = Files.readString(FILE);
            JsonArray array = JsonParser.parseString(json).getAsJsonArray();
            for (JsonElement element : array) {
                JsonObject product = element.getAsJsonObject();
                String name = product.get("name").getAsString();
                String category = product.get("category").getAsString();
                products.put(name.toLowerCase(Locale.ROOT), new Product(name, category));
            }

        } catch (IOException e) {
            throw new DAOException("Cannot read the products file", e);
        } catch (JsonParseException | IllegalStateException e) {
            throw new DAOException("The products file is not valid", e);
        }

    }

    @Override
    public Product findOrCreate(String name, String category) {

        String key = name.toLowerCase(Locale.ROOT);

        Product product = products.get(key);
        if(product == null) {
            product = new Product(name, category);
            products.put(key, product);
        }

        return product;
    }

    @Override
    public Product find(String name) {
        return products.get(name.toLowerCase(Locale.ROOT));
    }

    @Override
    public List<Product> findAll() {
        return List.copyOf(products.values());
    }

}
