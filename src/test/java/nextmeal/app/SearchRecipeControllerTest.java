package nextmeal.app;

import nextmeal.boundary.TheMealApiBoundary;
import nextmeal.controller.SearchRecipeController;
import nextmeal.dao.demo.DemoPantryItemsDAO;
import nextmeal.dao.demo.DemoProductDAO;
import nextmeal.dao.demo.DemoRecipeDAO;
import nextmeal.exception.InvalidInputException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class SearchRecipeControllerTest {

    @Test
    void searchWithoutProductsIsInvalid() {
        DemoProductDAO productDAO = new DemoProductDAO();
        SearchRecipeController controller = new SearchRecipeController(
                new TheMealApiBoundary(), new DemoRecipeDAO(productDAO), productDAO, new DemoPantryItemsDAO(productDAO));

        assertThrows(InvalidInputException.class, () -> controller.search(List.of()));
    }

}
