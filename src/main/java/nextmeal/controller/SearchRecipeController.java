package nextmeal.controller;

import nextmeal.bean.PantryItemBean;
import nextmeal.bean.ProductBean;
import nextmeal.bean.RecipeBean;
import nextmeal.bean.SearchResultBean;
import nextmeal.boundary.RecipeApiBoundary;
import nextmeal.dao.PantryItemDAO;
import nextmeal.dao.ProductDAO;
import nextmeal.dao.RecipeDAO;
import nextmeal.exception.InvalidInputException;
import nextmeal.exception.RecipeApiException;
import nextmeal.model.PantryItem;
import nextmeal.model.Product;
import nextmeal.model.Recipe;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SearchRecipeController {

    private static final int EXPIRING_DAYS = 3;
    private final RecipeApiBoundary apiBoundary;
    private final RecipeDAO recipeDAO;
    private final ProductDAO productDAO;
    private final PantryItemDAO pantryItemDAO;

    public SearchRecipeController(RecipeApiBoundary apiBoundary, RecipeDAO recipeDAO, ProductDAO productDAO, PantryItemDAO pantryItemDAO) {
        this.apiBoundary = apiBoundary;
        this.recipeDAO = recipeDAO;
        this.productDAO = productDAO;
        this.pantryItemDAO = pantryItemDAO;
    }

    private ProductBean toBean(Product product) {

        return new ProductBean(product.getName(), product.getCategory());
    }

    private PantryItemBean toBean(PantryItem item) {

        ProductBean product = toBean(item.getProduct());

        return new PantryItemBean(product, item.getQuantity(), item.getExpirationDate(), item.daysUntilExpiration(), item.isExpiringWithin(EXPIRING_DAYS));
    }

    private RecipeBean toBean(Recipe recipe) {

        List<ProductBean> products = new ArrayList<>();
        for (Product product : recipe.getProducts()) {
            products.add(toBean(product));
        }

        return new RecipeBean(recipe.getName(), products, recipe.getInstructions(), recipe.getSource());
    }

    // passo dal dao così lo stesso prodotto resta sempre lo stesso oggetto
    private Recipe toRecipe(RecipeBean recipeBean) {

        List<Product> products = new ArrayList<>();
        for(ProductBean productBean : recipeBean.getProducts()) {
            products.add(productDAO.findOrCreate(productBean.getName(), productBean.getCategory()));
        }

        return new Recipe(recipeBean.getName(), products, recipeBean.getInstructions(), recipeBean.getSource());

    }

    private List<PantryItem> getAvailableItems() {
        List<PantryItem> available = new ArrayList<>();
        for (PantryItem item : pantryItemDAO.getPantryItems()) {
            if (!item.isExpired()) {
                available.add(item);
            }
        }
        return available;
    }

    public List<PantryItemBean> getAvailablePantryItems() {

        List<PantryItemBean> beans = new ArrayList<>();
        for (PantryItem item : getAvailableItems()) {
            beans.add(toBean(item));
        }
        beans.sort(Comparator.comparing(PantryItemBean::getExpirationDate));
        return beans;
    }

    // metto prima le ricette che usano più cose in scadenza, a parità quelle che usano più cose che ho
    private List<Recipe> rankRecipes(List<Recipe> recipes, List<PantryItem> availableItems) {

        List<Recipe> ranked = new ArrayList<>(recipes);
        List<Product> expiringProducts = new ArrayList<>();
        List<Product> availableProducts = new ArrayList<>();

        for (PantryItem item : availableItems) {
            availableProducts.add(item.getProduct());
            if (item.isExpiringWithin(EXPIRING_DAYS)) {
                expiringProducts.add(item.getProduct());
            }
        }

        ranked.sort(Comparator.comparingInt((Recipe r) -> r.countUsed(expiringProducts))
                .thenComparingInt(r -> r.countUsed(availableProducts))
                .reversed());

        return ranked;

    }

    public SearchResultBean search(List<ProductBean> selectedProducts) throws InvalidInputException {

        if (selectedProducts == null || selectedProducts.isEmpty()) {
            throw new InvalidInputException("Select at least one product");
        }
        for (ProductBean product : selectedProducts) {
            product.validate();
        }

        List<Product> selected = new ArrayList<>();
        for (ProductBean bean : selectedProducts) {
            selected.add(productDAO.findOrCreate(bean.getName(), bean.getCategory()));
        }

        List<PantryItem> available = getAvailableItems();
        List<Recipe> candidates = new ArrayList<>();
        for (Recipe recipe : recipeDAO.getPersonalRecipes()) {
            if (recipe.countUsed(selected) > 0) {
                candidates.add(recipe);
            }
        }

        List<ProductBean> pantryProducts = new ArrayList<>();
        for (PantryItem item : available) {
            pantryProducts.add(toBean(item.getProduct()));
        }

        boolean apiAvailable = true;
        // se l'api non risponde vado avanti solo con le ricette personali
        try {
            for (RecipeBean bean : apiBoundary.getRecipes(selectedProducts, pantryProducts)) {
                candidates.add(toRecipe(bean));
            }
        } catch (RecipeApiException e) {
            apiAvailable = false;
        }

        List<Recipe> ranked = rankRecipes(candidates, available);

        List<RecipeBean> recipeBeans = new ArrayList<>();
        for (Recipe recipe : ranked) {
            recipeBeans.add(toBean(recipe));
        }

        return new SearchResultBean(recipeBeans, apiAvailable);

    }
}
