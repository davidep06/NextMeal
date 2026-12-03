package nextmeal.model;

import java.util.List;

public class Recipe {

    private final String name;
    private final List<Product> products;
    private final String instructions;

    public Recipe(String name, List<Product> products, String instructions) {
        this.name = name;
        this.products = List.copyOf(products);
        this.instructions = instructions;
    }

    public String getName() {
        return name;
    }

    public List<Product> getProducts() {
        return products;
    }

    public String getInstructions() {
        return instructions;
    }

    public int countUsed(List<Product> candidates) {
        int count = 0;
        for(Product product : products) {
            if(candidates.contains(product)) {
                count++;
            }
        }
        return count;
    }
}
