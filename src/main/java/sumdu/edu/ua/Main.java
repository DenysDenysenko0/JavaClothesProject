package sumdu.edu.ua;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import java.util.UUID;

import sumdu.edu.ua.enums.Size;

/**
 * Драйвер програми з консольним меню.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Store store = new Store("Nike Store");
        StoreJsonStorage.loadFromJson(store, "src/main/java/sumdu/edu/ua/input.json");
        boolean running = true;
        System.out.println("Завантажено " + store.getItems().size() + " позицій з JSON файлу");

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Оберіть пункт: ");

            switch (choice) {
                case 1 -> searchMenu(scanner, store);
                case 2 -> createObjectMenu(scanner, store);
                case 3 -> printAll(store);
                case 4 -> printSortedAll(scanner, store);
                case 5 -> {
                    StoreJsonStorage.saveToJson(store, "src/main/java/sumdu/edu/ua/input.json");
                    running = false;
                    System.out.println("Вихід");
                }
                default -> System.out.println("Невірний пункт меню. Число повинно бути 1-5");
            }
        }
        scanner.close();
    }

    private static void searchMenu(Scanner scanner, Store store) {
        boolean searching = true;

        while (searching) {
            System.out.println("\nПошук об'єкта:");
            System.out.println("1. Пошук за брендом");
            System.out.println("2. Пошук за розміром");
            System.out.println("3. Пошук за діапазоном ціни");
            System.out.println("4. Пошук за UUID");
            System.out.println("5. Повернутися в головне меню");

            int choice = readInt(scanner, "Оберіть пункт: ");

            switch (choice) {
                case 1 -> {
                    String brand = readNonEmptyString(scanner, "Введіть бренд для пошуку: ");
                    printStoreSearchResults(store.searchByBrand(brand));
                }
                case 2 -> {
                    Size size = readSize(scanner, "Введіть розмір (XS, S, M, L, XL): ");
                    printStoreSearchResults(store.searchBySize(size));
                }
                case 3 -> {
                    double minPrice = readDouble(scanner, "Введіть мінімальну ціну: ");
                    double maxPrice = readDouble(scanner, "Введіть максимальну ціну: ");

                    while (minPrice > maxPrice) {
                        System.out.println("Мінімальна ціна не може бути більшою за максимум");
                        minPrice = readDouble(scanner, "Введіть мінімальну ціну: ");
                        maxPrice = readDouble(scanner, "Введіть максимальну ціну: ");
                    }

                    printStoreSearchResults(store.searchByPriceRange(minPrice, maxPrice));
                }
                case 4 -> searchByUuid(scanner, store);
                case 5 -> searching = false;
                default -> System.out.println("Невірний пункт меню. Число повинно бути 1-4");
            }
        }
    }

    private static void printStoreSearchResults(List<StoreItem> result) {
        if (result.isEmpty()) {
            System.out.println("Нічого не знайдено");
            return;
        }

        System.out.println("Знайдені товари:");

        int i;
        for (i = 0; i < result.size(); i++) {
            System.out.println((i + 1) + ". " + result.get(i));
        }
    }

    /**
     * Шукає товари за UUID який ввів користувач.
     */
    private static void searchByUuid(Scanner scanner, Store store) {
        String rawUuid = readNonEmptyString(scanner, "Введіть UUID: ");

        try {
            UUID uuid = UUID.fromString(rawUuid);
            StoreItem item = store.searchByUuid(uuid);

            if (item == null) {
                System.out.println("Об'єкт з таким UUID не знайдено");
                return;
            }

            System.out.println("Знайдено:");
            System.out.println(item);
        } catch (IllegalArgumentException e) {
            System.out.println("Некоректний формат UUID");
        }
    }

    /**
     * Виводить товари магазину після сортування за критерієм який обрав користувач.
     */
    private static void printSortedAll(Scanner scanner, Store store) {
        List<StoreItem> items = store.getItems();
        if (items.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }

        Comparator<StoreItem> comparator = readSortComparator(scanner);

        if (comparator == null) {
            System.out.println("Повернення в головне меню.");
            return;
        }

        List<StoreItem> sorted = new ArrayList<StoreItem>();

        int i;
        for (i = 0; i < items.size(); i++) {
            sorted.add(items.get(i));
        }

        Collections.sort(sorted, comparator);

        System.out.println("Відсортовані об'єкти:");
        for (i = 0; i < sorted.size(); i++) {
            System.out.println((i + 1) + ". " + sorted.get(i));
        }
    }

    /**
     * Зчитує вибір критерію сортування і повертає відповідний Comparator.
     *
     * @param scanner об'єкт для зчитування введення з консолі
     * @return Comparator для сортування або null якщо користувач повертається в головне меню
     */
    private static Comparator<StoreItem> readSortComparator(Scanner scanner) {
        while (true) {
            printSortMenu();
            int choice = readInt(scanner, "Оберіть критерій сортування: ");

            switch (choice) {
                case 1 -> {
                    return StoreItemComparators.byName();
                }
                case 2 -> {
                    return StoreItemComparators.byPrice();
                }
                case 3 -> {
                    return StoreItemComparators.byStoreQuantityDescending();
                }
                case 0 -> {
                    return null;
                }
                default -> System.out.println("Невірний пункт меню. Число повинно бути 0-3");
            }
        }
    }

    /**
     * Виводить підменю вибору критерію сортування.
     */
    private static void printSortMenu() {
        System.out.println("\nОберіть критерій сортування:");
        System.out.println("1. Сортувати за назвою");
        System.out.println("2. Сортувати за ціною");
        System.out.println("3. Сортувати за кількістю в магазині");
        System.out.println("0. Повернутися в головне меню");
    }

    private static void createObjectMenu(Scanner scanner, Store store) {

        System.out.println("\nОберіть тип об'єкта:");
        System.out.println("1. Pants");
        System.out.println("2. Shirts");
        System.out.println("3. Jackets");
        System.out.println("4. Shoes");

        int choice = readInt(scanner, "Оберіть пункт: ");

        switch (choice) {
            case 1 -> createPants(scanner, store);
            case 2 -> createShirts(scanner, store);
            case 3 -> createJackets(scanner, store);
            case 4 -> createShoes(scanner, store);
            default -> System.out.println("Невірний вибір типу.");
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Пошук об'єкта");
        System.out.println("2. Створити новий об'єкт");
        System.out.println("3. Показати всі об'єкти");
        System.out.println("4. Вивести відсортовані об'єкти");
        System.out.println("5. Вихід");
    }

    /**
     * Створення штанів.
     */
    private static void createPants(Scanner scanner, Store store) {
        try {
            String name = readNonEmptyString(scanner, "Назва: ");
            Size size = readSize(scanner, "Розмір (XS, S, M, L, XL): ");
            double price = readDouble(scanner, "Ціна: ");
            String brand = readNonEmptyString(scanner, "Бренд: ");
            int modelQuantity = readInt(scanner, "Кількість у моделі: ");
            int waistSize = readInt(scanner, "Обхват талії: ");
            int storeQuantity = readInt(scanner, "Кількість в магазині: ");

            Clothes cl = new Pants(name, size, price, brand, modelQuantity, waistSize);
            store.addNewClothes(cl, storeQuantity);
            System.out.println("Товар додано в магазин");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка валідації: " + e.getMessage());
        }
    }

    /**
     * Створення курток.
     */
    private static void createJackets(Scanner scanner, Store store) {
        try {
            String name = readNonEmptyString(scanner, "Назва: ");
            Size size = readSize(scanner, "Розмір (XS, S, M, L, XL): ");
            double price = readDouble(scanner, "Ціна: ");
            String brand = readNonEmptyString(scanner, "Бренд: ");
            int modelQuantity = readInt(scanner, "Кількість у моделі: ");
            boolean hasHood = readBoolean(scanner, "Чи є капюшон? (true/false): ");
            int storeQuantity = readInt(scanner, "Кількість в магазині: ");

            Clothes cl = new Jackets(name, size, price, brand, modelQuantity, hasHood);
            store.addNewClothes(cl, storeQuantity);
            System.out.println("Товар додано в магазин");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка валідації: " + e.getMessage());
        }
    }

    /**
     * Створення черевиків.
     */
    private static void createShoes(Scanner scanner, Store store) {
        try {
            String name = readNonEmptyString(scanner, "Назва: ");
            Size size = readSize(scanner, "Розмір (XS, S, M, L, XL): ");
            double price = readDouble(scanner, "Ціна: ");
            String brand = readNonEmptyString(scanner, "Бренд: ");
            int modelQuantity = readInt(scanner, "Кількість у моделі: ");
            String soleMaterial = readNonEmptyString(scanner, "Матеріал підошви: ");
            int storeQuantity = readInt(scanner, "Кількість в магазині: ");

            Clothes cl = new Shoes(name, size, price, brand, modelQuantity, soleMaterial);
            store.addNewClothes(cl, storeQuantity);
            System.out.println("Товар додано в магазин");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка валідації: " + e.getMessage());
        }
    }

    /**
     * Створення сорочок.
     */
    private static void createShirts(Scanner scanner, Store store) {
        try {
            String name = readNonEmptyString(scanner, "Назва: ");
            Size size = readSize(scanner, "Розмір (XS, S, M, L, XL): ");
            double price = readDouble(scanner, "Ціна: ");
            String brand = readNonEmptyString(scanner, "Бренд: ");
            int modelQuantity = readInt(scanner, "Кількість у моделі: ");
            int sleeveLength = readInt(scanner, "Довжина рукава: ");
            int storeQuantity = readInt(scanner, "Кількість в магазині: ");

            Clothes cl = new Shirts(name, size, price, brand, modelQuantity, sleeveLength);
            store.addNewClothes(cl, storeQuantity);
            System.out.println("Товар додано в магазин");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка валідації: " + e.getMessage());
        }
    }

    /**
     * Виведення об'єктів.
     */
    private static void printAll(Store store) {
        List<StoreItem> items = store.getItems();
        if (items.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }

        int i;
        for (i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
    }

    /**
     * Безпечне зчитування int з обробкою нечислового вводу.
     */
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Помилка, введіть ціле число");
                scanner.nextLine();
            }
        }
    }

    /**
     * Безпечне зчитування double з обробкою нечислового вводу.
     */
    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Помилка, введіть число");
                scanner.nextLine();
            }
        }
    }

    /**
     * Зчитує непорожній рядок.
     */
    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Помилка, рядок не може бути порожнім");
        }
    }

    /**
     * Зчитує розміру XS, S, M, L або XL.
     */
    private static Size readSize(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim().toUpperCase();
            try {
                return Size.valueOf(raw);
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: допустимі XS,S,M,L,XL");
            }
        }
    }

    /**
     * Зчитує boolean true або false.
     */
    private static boolean readBoolean(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim().toLowerCase();

            if (value.equals("true")) {
                return true;
            }
            if (value.equals("false")) {
                return false;
            }

            System.out.println("Помилка, введіть true або false");
        }
    }
}
