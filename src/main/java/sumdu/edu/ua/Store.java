package sumdu.edu.ua;

import sumdu.edu.ua.enums.Size;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Магазин який агрегує товари.
 */
public class Store {

    private String name;
    private ArrayList<StoreItem> items;

    public Store(String name) {
        setName(name);
        this.items = new ArrayList<StoreItem>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Store name cannot be empty");
        }
        this.name = name.trim();
    }

    public List<StoreItem> getItems() {
        return items;
    }

    public void addNewClothes(Clothes cl, int quantity) {
        if (cl == null) {
            throw new IllegalArgumentException("Clothes cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be more than 0");
        }

        int i;
        for (i = 0; i < items.size(); i++) {
            StoreItem item = items.get(i);
            if (item.getClothes().equals(cl)) {
                item.setQuantityInStore(item.getQuantityInStore() + quantity);
                return;
            }
        }

        items.add(new StoreItem(cl, quantity));
    }

    public List<StoreItem> searchByBrand(String brand) {
        List<StoreItem> result = new ArrayList<StoreItem>();

        int i;
        for (i = 0; i < items.size(); i++) {
            StoreItem item = items.get(i);
            if (item.getClothes().getBrand().equalsIgnoreCase(brand)) {
                result.add(item);
            }
        }

        return result;
    }

    public List<StoreItem> searchBySize(Size size) {
        List<StoreItem> result = new ArrayList<StoreItem>();

        int i;
        for (i = 0; i < items.size(); i++) {
            StoreItem item = items.get(i);
            if (item.getClothes().getSize() == size) {
                result.add(item);
            }
        }

        return result;
    }

    public List<StoreItem> searchByPriceRange(double minPrice, double maxPrice) {
        List<StoreItem> result = new ArrayList<StoreItem>();

        int i;
        for (i = 0; i < items.size(); i++) {
            StoreItem item = items.get(i);
            double price = item.getClothes().getPrice();
            if (price >= minPrice && price <= maxPrice) {
                result.add(item);
            }
        }

        return result;
    }

    public StoreItem searchByUuid(UUID uuid) {
        if (uuid == null) {
            throw new IllegalArgumentException("UUID cannot be null");
        }

        int i;
        for (i = 0; i < items.size(); i++) {
            StoreItem item = items.get(i);
            if (item.getClothes().getUuid().equals(uuid)) {
                return item;
            }
        }

        return null;
    }
}