package nextmeal.bean;

import java.util.ArrayList;
import java.util.List;

public class RecipeBean {

    private String name;
    private List<ProductBean> products;
    private String instructions;

    public RecipeBean(String name, List<ProductBean> products, String instructions) {
        this.name = name;
        this.products = new ArrayList<>(products);
        this.instructions = instructions;
    }

    public String getName() {
        return name;
    }

    public List<ProductBean> getProducts() {
        return new ArrayList<>(products);
    }

    public String getInstructions() {
        return instructions;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setProducts(List<ProductBean> products) {
        this.products = new ArrayList<>(products);
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }
}
