package sumdu.edu.ua;

import org.junit.jupiter.api.Test;
import sumdu.edu.ua.enums.Size;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StoreTest {

    @Test
    void shouldIncreaseStoreQuantityForExistingItem() {
        Store store = new Store("Test Store");
        Clothes c1 = new Clothes("T-Shirt", Size.M, 500, "Nike", 10);
        Clothes c2 = new Clothes("T-Shirt", Size.M, 500, "Nike", 10);

        store.addNewClothes(c1, 2);
        store.addNewClothes(c2, 3);

        assertEquals(1, store.getItems().size());
        assertEquals(5, store.getItems().get(0).getQuantityInStore());
    }

    @Test
    void shouldFindItemsByBrand() {
        Store store = new Store("Test Store");
        store.addNewClothes(new Clothes("T-Shirt", Size.M, 500, "Nike", 10), 2);
        store.addNewClothes(new Clothes("Hoodie", Size.L, 900, "Nike", 10), 4);

        List<StoreItem> result = store.searchBySize(Size.L);
        assertEquals(1, result.size());
    }
}