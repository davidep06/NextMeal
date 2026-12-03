package nextmeal.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PantryItem {

    private final Product product;
    private final int quantity;
    private final LocalDate expirationDate;

    public PantryItem(Product product, int quantity, LocalDate expirationDate) {
        this.product = product;
        this.quantity = quantity;
        this.expirationDate = expirationDate;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public long daysUntilExpiration() {
        return ChronoUnit.DAYS.between(LocalDate.now(), expirationDate);
    }

    public boolean isExpired() {
        return expirationDate.isBefore(LocalDate.now());
    }

    public boolean isExpiringWithin(int days) {
        return !isExpired() && daysUntilExpiration() <= days;
    }
}
