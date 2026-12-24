package nextmeal.dao.demo;

import nextmeal.dao.ProductDAO;
import nextmeal.model.Product;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.List;

public class DemoProductDAO implements ProductDAO {

    private final Map<String, Product> products = new HashMap<>();

    //se un prodotto non esiste lo creo, restituisco sempre lo stesso oggetto
    @Override
    public Product findOrCreate(String name, String category) {

        String key = name.toLowerCase(Locale.ROOT);

        Product product = products.get(key);
        if(product == null) {
            product = new Product(name, category);
            products.put(key,product);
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
