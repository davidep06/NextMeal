package nextmeal.app;

import nextmeal.model.PantryItem;
import nextmeal.model.Product;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PantryItemTest {

    @Test
    void expiringAndExpiredItems() {
        Product milk = new Product("Milk", "Dairy");
        PantryItem soon = new PantryItem(milk, 1, LocalDate.now().plusDays(2));
        PantryItem expired = new PantryItem(milk, 1, LocalDate.now().minusDays(1));

        assertTrue(soon.isExpiringWithin(3));
        assertTrue(expired.isExpired());
        assertFalse(expired.isExpiringWithin(3));
    }

}
