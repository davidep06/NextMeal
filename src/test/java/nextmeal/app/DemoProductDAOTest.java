package nextmeal.app;

import nextmeal.dao.demo.DemoProductDAO;
import nextmeal.model.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

public class DemoProductDAOTest {

    @Test
    void sameProductIsTheSameObject() {
        DemoProductDAO dao = new DemoProductDAO();
        Product first = dao.findOrCreate("Eggs", "Dairy");
        Product second = dao.findOrCreate("eggs", "Dairy");

        assertSame(first, second);
    }

}
