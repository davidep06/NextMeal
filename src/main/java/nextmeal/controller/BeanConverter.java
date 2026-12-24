package nextmeal.controller;

import nextmeal.bean.PantryItemBean;
import nextmeal.bean.ProductBean;
import nextmeal.model.PantryItem;
import nextmeal.model.Product;

final class BeanConverter {

    static final int EXPIRING_DAYS = 3;

    private BeanConverter() {
    }

    static ProductBean toBean(Product product) {
        return new ProductBean(product.getName(), product.getCategory());
    }

    static PantryItemBean toBean(PantryItem item) {
        return new PantryItemBean(toBean(item.getProduct()), item.getQuantity(), item.getExpirationDate(),
                item.daysUntilExpiration(), item.isExpiringWithin(EXPIRING_DAYS));
    }
}
