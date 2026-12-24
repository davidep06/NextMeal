package nextmeal.dao.demo;

import nextmeal.dao.PantryItemDAO;
import nextmeal.dao.ProductDAO;
import nextmeal.model.PantryItem;
import nextmeal.model.Product;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DemoPantryItemsDAO implements PantryItemDAO {

    private final List<PantryItem> pantryItems;

    public DemoPantryItemsDAO(ProductDAO productDAO) {
        this.pantryItems = new ArrayList<>();

        pantryItems.add(new PantryItem(productDAO.findOrCreate("Milk", "Dairy"),
                1, LocalDate.now().minusDays(1)));
        pantryItems.add(new PantryItem(productDAO.findOrCreate("Chicken Breast", "Meat"),
                2, LocalDate.now()));
        pantryItems.add(new PantryItem(productDAO.findOrCreate("Eggs", "Dairy"),
                6, LocalDate.now().plusDays(2)));
        pantryItems.add(new PantryItem(productDAO.findOrCreate("Tomato", "Vegetable"),
                4, LocalDate.now().plusDays(3)));
        pantryItems.add(new PantryItem(productDAO.findOrCreate("Garlic", "Vegetable"),
                3, LocalDate.now().plusDays(10)));
        pantryItems.add(new PantryItem(productDAO.findOrCreate("Rice", "Grains"),
                1, LocalDate.now().plusDays(30)));
    }

    @Override
    public List<PantryItem> getPantryItems() {
        return List.copyOf(pantryItems);
    }

    @Override
    public void save(PantryItem item) {
        delete(item.getProduct());
        pantryItems.add(item);
    }

    @Override
    public void delete(Product product) {
        pantryItems.removeIf(item -> item.getProduct().equals(product));
    }
}
