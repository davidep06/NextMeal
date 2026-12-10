package nextmeal.bean;

import nextmeal.common.RecipeSource;

import java.util.ArrayList;
import java.util.List;

public class RecipeBean {

    private String name;
    private List<ProductBean> products;
    private String instructions;
    private RecipeSource source;

    public RecipeBean(String name, List<ProductBean> products, String instructions, RecipeSource source) {
        this.name = name;
        this.products = new ArrayList<>(products);
        this.instructions = instructions;
        this.source = source;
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

    public RecipeSource getSource() {
        return source;
    }

    public void setSource(RecipeSource source) {
        this.source = source;
    }
}
