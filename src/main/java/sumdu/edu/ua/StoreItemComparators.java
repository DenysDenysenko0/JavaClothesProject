package sumdu.edu.ua;

import java.util.Comparator;

/**
 * Допоміжний клас який створює Comparator для сортування товарів магазину.
 */
public final class StoreItemComparators {

    private StoreItemComparators() {
    }

    /**
     * Створює Comparator для сортування за назвою товару.
     *
     * @return Comparator який сортує товари за назвою від A до Z
     */
    public static Comparator<StoreItem> byName() {
        return new Comparator<StoreItem>() {
            @Override
            public int compare(StoreItem o1, StoreItem o2) {
                return o1.getClothes().getName().compareToIgnoreCase(o2.getClothes().getName());
            }
        };
    }

    /**
     * Створює Comparator для сортування за ціною.
     *
     * @return Comparator який сортує товари від дешевших до дорожчих
     */
    public static Comparator<StoreItem> byPrice() {
        return new Comparator<StoreItem>() {
            @Override
            public int compare(StoreItem o1, StoreItem o2) {
                int result = Double.compare(o1.getClothes().getPrice(), o2.getClothes().getPrice());

                if (result == 0) {
                    result = o1.getClothes().getName().compareToIgnoreCase(o2.getClothes().getName());
                }

                return result;
            }
        };
    }

    /**
     * Створює Comparator для сортування за кількістю товару в магазині.
     *
     * @return Comparator який сортує товари від більшої кількості до меншої
     */
    public static Comparator<StoreItem> byStoreQuantityDescending() {
        return new Comparator<StoreItem>() {
            @Override
            public int compare(StoreItem o1, StoreItem o2) {
                int result = Integer.compare(o2.getQuantityInStore(), o1.getQuantityInStore());

                if (result == 0) {
                    result = o1.getClothes().getName().compareToIgnoreCase(o2.getClothes().getName());
                }

                return result;
            }
        };
    }
}