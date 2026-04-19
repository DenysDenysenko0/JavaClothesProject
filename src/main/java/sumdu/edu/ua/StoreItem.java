package sumdu.edu.ua;

/**
 * Товар у магазині та його кількість.
 */
public class StoreItem {

    private Clothes clothes;
    private int quantityInStore;

    public StoreItem(Clothes clothes, int quantityInStore) {
        setClothes(clothes);
        setQuantityInStore(quantityInStore);
    }

    public Clothes getClothes() {
        return clothes;
    }

    public void setClothes(Clothes clothes) {
        if (clothes == null) {
            throw new IllegalArgumentException("Clothes cannot be null");
        }
        this.clothes = clothes;
    }

    public int getQuantityInStore() {
        return quantityInStore;
    }

    public void setQuantityInStore(int quantityInStore) {
        if (quantityInStore <= 0) {
            throw new IllegalArgumentException("Store quantity must be greater than 0");
        }
        this.quantityInStore = quantityInStore;
    }

    @Override
    public String toString() {
        return clothes + ", storeQuantity=" + quantityInStore;
    }
}