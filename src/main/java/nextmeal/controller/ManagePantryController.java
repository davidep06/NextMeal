package nextmeal.controller;

import nextmeal.bean.PantryItemBean;
import nextmeal.bean.ProductBean;
import nextmeal.dao.PantryItemDAO;
import nextmeal.dao.ProductDAO;
import nextmeal.exception.DAOException;
import nextmeal.exception.InvalidInputException;
import nextmeal.model.PantryItem;
import nextmeal.model.Product;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class ManagePantryController {

    private final PantryItemDAO pantryItemDAO;
    private final ProductDAO productDAO;

    public ManagePantryController(PantryItemDAO pantryItemDAO, ProductDAO productDAO) {
        this.pantryItemDAO = pantryItemDAO;
        this.productDAO = productDAO;
    }

    private void validate(PantryItemBean bean) throws InvalidInputException {
        if (bean.getProduct() == null) {
            throw new InvalidInputException("Choose a product");
        }
        bean.getProduct().validate();
        if (bean.getQuantity() <= 0) {
            throw new InvalidInputException("Quantity must be greater than zero");
        }
        if (bean.getExpirationDate() == null || bean.getExpirationDate().isBefore(LocalDate.now())) {
            throw new InvalidInputException("Choose a date from today on");
        }
    }

    public void saveItem(PantryItemBean bean) throws DAOException, InvalidInputException {

        validate(bean);
        Product product = productDAO.find(bean.getProduct().getName());
        PantryItem item = new PantryItem(product, bean.getQuantity(), bean.getExpirationDate());
        pantryItemDAO.save(item);

    }

    public void deleteItem(PantryItemBean bean) throws DAOException {

        Product product = productDAO.find(bean.getProduct().getName());
        pantryItemDAO.delete(product);

    }

    public List<PantryItemBean> showPantry() {

        List<PantryItemBean> beans = new ArrayList<>();
        for(PantryItem item : pantryItemDAO.getPantryItems()) {
            beans.add(BeanConverter.toBean(item));
        }
        beans.sort(Comparator.comparing(PantryItemBean::getExpirationDate));
        return beans;

    }

    public List<ProductBean> getProducts() {

        List<ProductBean> beans = new ArrayList<>();
        for(Product product : productDAO.findAll()) {
            beans.add(BeanConverter.toBean(product));
        }
        beans.sort(Comparator.comparing(ProductBean::getName));
        return beans;

    }

}
