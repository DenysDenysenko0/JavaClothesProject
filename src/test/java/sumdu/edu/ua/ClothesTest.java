package sumdu.edu.ua;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

import sumdu.edu.ua.enums.Size;

class ClothesTest {

    @Test
    void shouldCreateClothesObjects() {
        assertDoesNotThrow(() -> new Pants("Sport Pants", Size.M, 1200, "Nike", 5, 82));
        assertDoesNotThrow(() -> new Jackets("Winter Jacket", Size.XL, 3500, "Columbia", 2, true));
        assertDoesNotThrow(() -> new Shoes("Sneakers", Size.M, 2200, "Puma", 4, "Rubber"));
    }

    @Test
    void shouldCreateStoreItemCorrectly() {
        Shoes shoes = new Shoes("Sneakers", Size.M, 2200, "Puma", 4, "Rubber");
        StoreItem item = new StoreItem(shoes, 7);

        assertEquals("Sneakers", item.getClothes().getName());
        assertEquals(7, item.getQuantityInStore());
    }

    @Test
    void shouldSortByNameUsingComparable() {
        List<Clothes> list = new ArrayList<Clothes>();
        list.add(new Shirts("Zebra T-Shirt", Size.M, 900, "Puma", 3, 60));
        list.add(new Pants("Alephant Pants", Size.L, 1200, "Nike", 2, 80));
        list.add(new Shoes("Bober Shoes", Size.XL, 200, "Lacosta", 2, "Plastic"));

        list.sort(null);

        assertEquals("Alephant Pants", list.get(0).getName());
        assertEquals("Bober Shoes", list.get(1).getName());
        assertEquals("Zebra T-Shirt", list.get(2).getName());
    }
}