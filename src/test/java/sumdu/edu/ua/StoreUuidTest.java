package sumdu.edu.ua;

import org.junit.jupiter.api.Test;
import sumdu.edu.ua.enums.Size;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StoreUuidTest {

    @Test
    void shouldCreateClothesWithUuid() {
        Shoes shoes = new Shoes("Sneakers", Size.M, 2000, "Puma", 2, "Rubber");

        assertNotNull(shoes.getUuid());
    }

    @Test
    void shouldFindStoreItemByUuid() {
        Store store = new Store("Test Store");
        Shoes shoes = new Shoes("Sneakers", Size.M, 2000, "Puma", 2, "Rubber");
        store.addNewClothes(shoes, 5);

        StoreItem found = store.searchByUuid(shoes.getUuid());

        assertNotNull(found);
        assertEquals("Sneakers", found.getClothes().getName());
    }

    @Test
    void shouldReturnNullWhenUuidNotFound() {
        Store store = new Store("Test Store");
        Shoes shoes = new Shoes("Sneakers", Size.M, 2000, "Puma", 2, "Rubber");
        store.addNewClothes(shoes, 5);

        StoreItem found = store.searchByUuid(UUID.randomUUID());

        assertNull(found);
    }

    @Test
    void shouldThrowExceptionWhenUuidIsNull() {
        Store store = new Store("Test Store");

        assertThrows(IllegalArgumentException.class, () -> store.searchByUuid(null));
    }
}