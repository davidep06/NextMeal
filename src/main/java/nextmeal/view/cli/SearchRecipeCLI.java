package nextmeal.view.cli;

import nextmeal.bean.PantryItemBean;
import nextmeal.bean.ProductBean;
import nextmeal.bean.RecipeBean;
import nextmeal.bean.SearchResultBean;
import nextmeal.controller.SearchRecipeController;
import nextmeal.exception.InvalidInputException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SearchRecipeCLI {

    private final SearchRecipeController controller;
    private final Scanner scanner;
    private final ViewRecipeDetailsCLI detailsCLI;

    public SearchRecipeCLI(SearchRecipeController controller, Scanner scanner, ViewRecipeDetailsCLI detailsCLI) {
        this.controller = controller;
        this.scanner = scanner;
        this.detailsCLI = detailsCLI;
    }

    private void showPantry(List<PantryItemBean> items) {

        int count = 0;
        for(PantryItemBean bean : items) {
            count++;
            String line = count + ". "
                    + bean.getProduct().getName()
                    + " - Quantity: "
                    + bean.getQuantity()
                    + " - Expires in "
                    + bean.getDaysUntilExpiration()
                    + " days ";
            if(bean.isExpiringSoon()) {
                line += " (Expiring soon!)";
            }
            System.out.println(line);
        }

    }

    private List<ProductBean> parseSelection(String line, List<PantryItemBean> items) {

        String[] pieces = line.split(",");

        List<ProductBean> result = new ArrayList<>();
        for (String piece : pieces) {
            try {
                int nr = Integer.parseInt(piece.trim());
                if (nr > 0 && nr <= items.size()) {
                    result.add(items.get(nr - 1).getProduct());
                } else {
                    System.out.println("Ignored, no product with number " + nr);
                }
            } catch (NumberFormatException e) {
                System.out.println("Ignored, not a number: " + piece);
            }
        }

        return result;

    }

    private void showResult(SearchResultBean result) {

        if (!result.isApiAvailable()) {
            System.out.println("Online recipes not available, showing only your personal ones");
        }

        if (result.getRecipes().isEmpty()) {
            System.out.println("No recipes found");
            return;
        }

        int count = 0;
        for(RecipeBean recipe : result.getRecipes()) {
            count++;
            System.out.println(count + ". " + recipe.getName());
            for(ProductBean product : recipe.getProducts()) {
                System.out.println("\t- " + product.getName());
            }
        }

    }

    private void browseRecipes(SearchResultBean result) {

        showResult(result);
        if(result.getRecipes().isEmpty()) return;
        boolean back = false;
        while(!back) {

            try {

                System.out.println("Type recipe number for details or 0 to go back to the pantry");

                String line = scanner.nextLine();
                int nr = Integer.parseInt(line);

                if (nr == 0) {
                    back = true;
                } else if (nr > 0 && nr <= result.getRecipes().size()) {
                    detailsCLI.show(result.getRecipes().get(nr - 1));
                    if(askGoBack()) {
                        showResult(result);
                    }
                    else {
                        back = true;
                    }
                } else {
                    System.out.println("No recipe with number " + nr);
                }

            } catch (NumberFormatException e) {
                System.out.println("Not a number");
            }
        }

    }

    private boolean askGoBack() {
        while (true) {
            System.out.println("\nType 1 to go back to the recipes or 0 to go back to the pantry");
            String line = scanner.nextLine().trim();
            if (line.equals("1")) {
                return true;
            }
            if (line.equals("0")) {
                return false;
            }
            System.out.println("Choose 1 or 0");
        }
    }

    public void run() {

        List<PantryItemBean> pantryItems = controller.getAvailableBeanPantryItems();
        if (pantryItems.isEmpty()) {
            System.out.println("Pantry is empty!");
            return;
        }

        while (true) {
            System.out.println("Choose the products that you want to use from your pantry: ");
            showPantry(pantryItems);
            System.out.println("\nChoose products (e.g. 1,3,4) or 0 to go back");

            String line = scanner.nextLine().trim();
            if (line.equals("0")) {
                return;
            }

            try {
                browseRecipes(controller.search(parseSelection(line, pantryItems)));
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }

    }

}
