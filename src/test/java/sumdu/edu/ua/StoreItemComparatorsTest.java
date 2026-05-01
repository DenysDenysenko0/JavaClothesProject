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

    @Test
    void shouldKeepSingleItemAfterSorting() {
        List<StoreItem> list = new ArrayList<StoreItem>();
        list.add(new StoreItem(new Shoes("Only Shoes", Size.M, 1500, "Puma", 1, "Rubber"), 3));

        Collections.sort(list, StoreItemComparators.byPrice());

        assertEquals(1, list.size());
        assertEquals("Only Shoes", list.get(0).getClothes().getName());
    }

    @Test
    void shouldSortByNameWhenPricesAreEqual() {
        List<StoreItem> list = new ArrayList<StoreItem>();
        list.add(new StoreItem(new Shoes("C Shoes", Size.M, 1000, "Puma", 1, "Rubber"), 3));
        list.add(new StoreItem(new Pants("A Pants", Size.L, 1000, "Nike", 2, 80), 5));
        list.add(new StoreItem(new Shirts("B Shirt", Size.S, 1000, "Adidas", 4, 55), 2));

        Collections.sort(list, StoreItemComparators.byPrice());

        assertEquals("A Pants", list.get(0).getClothes().getName());
        assertEquals("B Shirt", list.get(1).getClothes().getName());
        assertEquals("C Shoes", list.get(2).getClothes().getName());
    }

    @Test
    void shouldSortEmptyListWithoutError() {
        List<StoreItem> list = new ArrayList<StoreItem>();

        Collections.sort(list, StoreItemComparators.byName());

        assertEquals(0, list.size());
    }
}