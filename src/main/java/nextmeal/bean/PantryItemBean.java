package nextmeal.bean;

import java.time.LocalDate;

public class PantryItemBean {

    private ProductBean product;
    private int quantity;
    private LocalDate expirationDate;
    private long daysUntilExpiration;
    private boolean expiringSoon;

    public PantryItemBean(ProductBean product, int quantity, LocalDate expirationDate, long daysUntilExpiration, boolean expiringSoon) {
        this.product = product;
        this.quantity = quantity;
        this.expirationDate = expirationDate;
        this.daysUntilExpiration = daysUntilExpiration;
        this.expiringSoon = expiringSoon;
    }

    public PantryItemBean(ProductBean product, int quantity, LocalDate expirationDate) {
        this.product = product;
        this.quantity = quantity;
        this.expirationDate = expirationDate;
    }

    public ProductBean getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setProduct(ProductBean product) {
        this.product = product;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public long getDaysUntilExpiration() {
        return daysUntilExpiration;
    }

    public boolean isExpiringSoon() {
        return expiringSoon;
    }

    public void setDaysUntilExpiration(long daysUntilExpiration) {
        this.daysUntilExpiration = daysUntilExpiration;
    }

    public void setExpiringSoon(boolean expiringSoon) {
        this.expiringSoon = expiringSoon;
    }
}
