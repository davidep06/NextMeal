package nextmeal.dao.db;

import nextmeal.dao.ProductDAO;
import nextmeal.exception.DAOException;
import nextmeal.model.Product;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.List;

public class DbProductDAO implements ProductDAO {

    private final Map<String, Product> products = new HashMap<>();

    public DbProductDAO() throws DAOException {

        String query = "SELECT name, category FROM products";

        try (PreparedStatement stm = DbConnection.getInstance().getConnection().prepareStatement(query);
             ResultSet rs = stm.executeQuery()) {

            while (rs.next()) {
                String name = rs.getString("name");
                String category = rs.getString("category");
                products.put(name.toLowerCase(Locale.ROOT), new Product(name, category));
            }

        } catch (SQLException e) {
            throw new DAOException("Cannot read the products from the database", e);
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
