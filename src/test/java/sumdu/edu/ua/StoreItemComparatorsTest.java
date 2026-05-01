package sumdu.edu.ua;

import org.junit.jupiter.api.Test;

import sumdu.edu.ua.enums.Size;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StoreItemComparatorsTest {

    @Test
    void shouldSortStoreItemsByName() {
        List<StoreItem> list = new ArrayList<StoreItem>();
        list.add(new StoreItem(new Shirts("C Shirt", Size.M, 900, "Puma", 3, 60), 4));
        list.add(new StoreItem(new Pants("A Pants", Size.L, 1200, "Nike", 2, 80), 8));
        list.add(new StoreItem(new Shoes("B Shoes", Size.XL, 200, "Lacosta", 2, "Rubber"), 1));

        Collections.sort(list, StoreItemComparators.byName());

        assertEquals("A Pants", list.get(0).getClothes().getName());
        assertEquals("B Shoes", list.get(1).getClothes().getName());
        assertEquals("C Shirt", list.get(2).getClothes().getName());
    }

    @Test
    void shouldSortStoreItemsByPrice() {
        List<StoreItem> list = new ArrayList<StoreItem>();
        list.add(new StoreItem(new Shirts("Shirt", Size.M, 900, "Puma", 3, 60), 4));
        list.add(new StoreItem(new Pants("Pants", Size.L, 1200, "Nike", 2, 80), 8));
        list.add(new StoreItem(new Shoes("Shoes", Size.XL, 200, "Lacosta", 2, "Rubber"), 1));

        Collections.sort(list, StoreItemComparators.byPrice());

        assertEquals("Shoes", list.get(0).getClothes().getName());
        assertEquals("Shirt", list.get(1).getClothes().getName());
        assertEquals("Pants", list.get(2).getClothes().getName());
    }

    @Test
    void shouldSortStoreItemsByStoreQuantityDescending() {
        List<StoreItem> list = new ArrayList<StoreItem>();
        list.add(new StoreItem(new Shirts("Shirt", Size.M, 900, "Puma", 3, 60), 4));
        list.add(new StoreItem(new Pants("Pants", Size.L, 1200, "Nike", 2, 80), 8));
        list.add(new StoreItem(new Shoes("Shoes", Size.XL, 200, "Lacosta", 2, "Rubber"), 1));

        Collections.sort(list, StoreItemComparators.byStoreQuantityDescending());

        assertEquals("Pants", list.get(0).getClothes().getName());
        assertEquals("Shirt", list.get(1).getClothes().getName());
        assertEquals("Shoes", list.get(2).getClothes().getName());
    }
}