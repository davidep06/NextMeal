package nextmeal.bean;

import nextmeal.exception.InvalidInputException;

public class ProductBean {

    private String name;
    private String category;

    public ProductBean(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void validate() throws InvalidInputException {

        if(this.name == null || this.name.isBlank()) {
            throw new InvalidInputException("Product name is required");
        }

    }
}
