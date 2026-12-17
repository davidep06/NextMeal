package nextmeal.dao;

import nextmeal.model.Product;

public interface ProductDAO {

    public Product findOrCreate(String name, String category);

    public Product find(String name);
}
