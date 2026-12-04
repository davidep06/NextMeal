package nextmeal.bean;

import java.util.ArrayList;
import java.util.List;

public class SearchResultBean {

    private List<RecipeBean> recipes;
    private boolean apiAvailable;

    public SearchResultBean(List<RecipeBean> recipes, boolean apiAvailable) {
        this.recipes = new ArrayList<>(recipes);
        this.apiAvailable = apiAvailable;
    }

    public List<RecipeBean> getRecipes() {
        return new ArrayList<>(recipes);
    }

    public boolean isApiAvailable() {
        return apiAvailable;
    }

    public void setRecipes(List<RecipeBean> recipes) {
        this.recipes = new ArrayList<>(recipes);
    }

    public void setApiAvailable(boolean apiAvailable) {
        this.apiAvailable = apiAvailable;
    }
}
