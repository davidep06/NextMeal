package nextmeal.dao;

import nextmeal.model.Product;
import java.util.List;

public interface ProductDAO {

    public Product findOrCreate(String name, String category);

    public Product find(String name);
    public List<Product> findAll();

}
