package nextmeal.boundary;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import nextmeal.bean.ProductBean;
import nextmeal.bean.RecipeBean;
import nextmeal.common.RecipeSource;
import nextmeal.exception.RecipeApiException;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TheMealApiBoundary implements RecipeApiBoundary {

    private static final String BASE_URL = "https://www.themealdb.com/api/json/v1/1/";
    private static final Duration TIMEOUT = Duration.ofSeconds(5);
    private final HttpClient client;

    public TheMealApiBoundary() {
        this.client = HttpClient.newHttpClient();
    }

    @Override
    public List<RecipeBean> getRecipes(List<ProductBean> selectedProducts, List<ProductBean> pantryProducts) throws RecipeApiException {

        // l'api filtra un ingrediente alla volta, quindi mi segno quali miei prodotti usa ogni ricetta
        Map<String, List<ProductBean>> usedByRecipe = new LinkedHashMap<>();

        for (ProductBean product : pantryProducts) {
            for (String name : fetchRecipeNames(product)) {
                usedByRecipe.computeIfAbsent(name, key -> new ArrayList<>()).add(product);
            }
        }

        List<RecipeBean> recipes = new ArrayList<>();

        for (Map.Entry<String, List<ProductBean>> entry : usedByRecipe.entrySet()) {
            if (usesAny(entry.getValue(), selectedProducts)) {
                recipes.add(new RecipeBean(entry.getKey(), entry.getValue(), "", RecipeSource.API));
            }
        }

        return recipes;
    }

    private String sendRequest(String url) throws RecipeApiException {

        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).timeout((TIMEOUT)).GET().build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new RecipeApiException("TheMealDB answered with statuts " + response.statusCode());
            }
            return response.body();
        } catch (IOException e) {
            throw new RecipeApiException("TheMealDB is not reachable", e);
        } catch (InterruptedException e) {
            // rimetto il segnale di interruzione, altrimenti lo perdo
            Thread.currentThread().interrupt();
            throw new RecipeApiException("The request to TheMealDB was interrupted", e);
        }
    }

    private List<String> parseRecipeNames(String json) throws RecipeApiException {

        List<String> names = new ArrayList<>();

        try {
            JsonElement meals = JsonParser.parseString(json).getAsJsonObject().get("meals");
            if (meals == null || meals.isJsonNull()) {
                return names;
            }
            for (JsonElement meal : meals.getAsJsonArray()) {
                names.add(meal.getAsJsonObject().get("strMeal").getAsString());
            }
            return names;
        } catch (JsonParseException | IllegalStateException e) {
            throw new RecipeApiException("Unexpected answer from TheMealDB", e);
        }
    }

    private List<String> fetchRecipeNames(ProductBean product) throws RecipeApiException {

        String ingredient = URLEncoder.encode(product.getName(), StandardCharsets.UTF_8);
        String body = sendRequest(BASE_URL + "filter.php?i=" + ingredient);
        return parseRecipeNames(body);

    }

    private boolean usesAny(List<ProductBean> used, List<ProductBean> selected) {

        for (ProductBean usedProduct : used) {
            for (ProductBean selectedProduct : selected) {

                if (usedProduct.getName().equalsIgnoreCase(selectedProduct.getName())) {
                    return true;
                }

            }
        }
        return false;
    }

    @Override
    public RecipeBean getRecipeDetails(String recipeName) throws RecipeApiException {

        String searchTerm = recipeName.split("&")[0].trim();
        String encodedName = URLEncoder.encode(searchTerm, StandardCharsets.UTF_8);
        String body = sendRequest(BASE_URL + "search.php?s=" + encodedName);
        return parseRecipeDetails(body, recipeName);

    }

    private RecipeBean parseRecipeDetails(String json, String recipeName) throws RecipeApiException {

        try {
            JsonElement meals = JsonParser.parseString(json).getAsJsonObject().get("meals");
            if (meals == null || meals.isJsonNull()) {
                throw new RecipeApiException("Recipe not found on TheMealDB");
            }

            // la ricerca trova anche nomi simili, prendo solo quello identico
            for (JsonElement element : meals.getAsJsonArray()) {
                JsonObject meal = element.getAsJsonObject();
                String name = meal.get("strMeal").getAsString();
                if (name.equalsIgnoreCase(recipeName)) {
                    String instructions = meal.get("strInstructions").getAsString();
                    return new RecipeBean(name, parseIngredients(meal), instructions, RecipeSource.API);
                }
            }
            throw new RecipeApiException("Recipe not found on TheMealDB");
        } catch (JsonParseException | IllegalStateException e) {
            throw new RecipeApiException("Unexpected answer from TheMealDB", e);
        }
    }

    private List<ProductBean> parseIngredients(JsonObject meal) {

        List<ProductBean> ingredients = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            JsonElement field = meal.get("strIngredient" + i);
            if (field != null && !field.isJsonNull() && !field.getAsString().isBlank()) {
                ingredients.add(new ProductBean(field.getAsString(), ""));
            }
        }
        return ingredients;

    }


}
