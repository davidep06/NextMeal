package nextmeal.dao.file;

import com.google.gson.*;
import nextmeal.dao.PantryItemDAO;
import nextmeal.dao.ProductDAO;
import nextmeal.exception.DAOException;
import nextmeal.model.PantryItem;
import nextmeal.model.Product;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class FilePantryItemDAO implements PantryItemDAO {

    private static final Path FILE = Path.of("data", "pantry.json");
    private final List<PantryItem> pantryItems = new ArrayList<>();

    public FilePantryItemDAO(ProductDAO productDAO) throws DAOException {

        try {

            String json = Files.readString(FILE);
            JsonArray array = JsonParser.parseString(json).getAsJsonArray();
            for (JsonElement element : array) {
                JsonObject pantryItem = element.getAsJsonObject();

                String productName = pantryItem.get("product").getAsString();
                Product product = productDAO.find(productName);
                if (product == null) {
                    throw new DAOException("Unknown product in the pantry file: " + productName);
                }
                int quantity = pantryItem.get("quantity").getAsInt();

                LocalDate expirationDate = LocalDate.parse(pantryItem.get("expirationDate").getAsString());
                pantryItems.add(new PantryItem(product, quantity, expirationDate));
            }

        } catch (IOException e) {
            throw new DAOException("Cannot read the pantry file", e);
        } catch (JsonParseException | IllegalStateException | DateTimeParseException e) {
            throw new DAOException("The pantry file is not valid", e);
        }

    }

    private void write() throws DAOException {
        JsonArray array = new JsonArray();
        for (PantryItem item : pantryItems) {
            JsonObject object = new JsonObject();
            object.addProperty("product", item.getProduct().getName());
            object.addProperty("quantity", item.getQuantity());
            object.addProperty("expirationDate", item.getExpirationDate().toString());
            array.add(object);
        }
        try {
            Files.writeString(FILE, new GsonBuilder().setPrettyPrinting().create().toJson(array));
        } catch (IOException e) {
            throw new DAOException("Cannot write the pantry file", e);
        }
    }

    @Override
    public List<PantryItem> getPantryItems() {
        return List.copyOf(pantryItems);
    }

    @Override
    public void save(PantryItem item) throws DAOException {
        pantryItems.removeIf(old -> old.getProduct().equals(item.getProduct()));
        pantryItems.add(item);
        write();
    }

    @Override
    public void delete(Product product) throws DAOException {
        pantryItems.removeIf(item -> item.getProduct().equals(product));
        write();
    }

}
