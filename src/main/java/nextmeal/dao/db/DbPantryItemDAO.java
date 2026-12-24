package nextmeal.dao.db;

import nextmeal.dao.PantryItemDAO;
import nextmeal.dao.ProductDAO;
import nextmeal.exception.DAOException;
import nextmeal.model.PantryItem;
import nextmeal.model.Product;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DbPantryItemDAO implements PantryItemDAO {

    private final List<PantryItem> pantryItems = new ArrayList<>();

    public DbPantryItemDAO(ProductDAO productDAO) throws DAOException {

        String query = "SELECT product_name, quantity, expiration_date FROM pantry_items";

        try (PreparedStatement stm = DbConnection.getInstance().getConnection().prepareStatement(query);
             ResultSet rs = stm.executeQuery()) {

            while (rs.next()) {

                String productName = rs.getString("product_name");
                Product product = productDAO.find(productName);
                if (product == null) {
                    throw new DAOException("Unknown product in the pantry: " + productName);
                }
                int quantity = rs.getInt("quantity");
                LocalDate expirationDate = rs.getObject("expiration_date", LocalDate.class);

                pantryItems.add(new PantryItem(product, quantity, expirationDate));
            }

        } catch (SQLException e) {
            throw new DAOException("Cannot read the pantry items from the database", e);
        }

    }

    @Override
    public List<PantryItem> getPantryItems() {
        return List.copyOf(pantryItems);
    }

    @Override
    public void save(PantryItem item) throws DAOException {

        delete(item.getProduct());
        String query = "INSERT INTO pantry_items (product_name, quantity, expiration_date) VALUES (?, ?, ?)";

        try (PreparedStatement stm = DbConnection.getInstance().getConnection().prepareStatement(query)) {
            stm.setString(1, item.getProduct().getName());
            stm.setInt(2, item.getQuantity());
            stm.setObject(3, item.getExpirationDate());
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new DAOException("Cannot save the pantry item in the database", e);
        }
        pantryItems.add(item);

    }

    @Override
    public void delete(Product product) throws DAOException {

        String query = "DELETE FROM pantry_items WHERE product_name = ?";

        try (PreparedStatement stm = DbConnection.getInstance().getConnection().prepareStatement(query)) {
            stm.setString(1, product.getName());
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new DAOException("Cannot delete the pantry item from the database", e);
        }
        pantryItems.removeIf(item -> item.getProduct().equals(product));

    }

}
