package nextmeal.dao;

import nextmeal.exception.DAOException;
import nextmeal.model.PantryItem;
import nextmeal.model.Product;

import java.util.List;

public interface PantryItemDAO {

    public List<PantryItem> getPantryItems();
    public void save(PantryItem item) throws DAOException;
    public void delete(Product product) throws DAOException;

}
