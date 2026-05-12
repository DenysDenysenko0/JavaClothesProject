package sumdu.edu.ua;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.control.Alert;

import sumdu.edu.ua.enums.Size;
import java.util.List;
import java.util.UUID;

/**
 * Controller для JavaFX GUI магазину.
 */
public class StoreGuiController {

    @FXML
    private ComboBox<String> typeComboBox;

    @FXML
    private ComboBox<Size> sizeComboBox;

    @FXML
    private TextField nameField;

    @FXML
    private TextField priceField;

    @FXML
    private TextField brandField;

    @FXML
    private TextField modelQuantityField;

    @FXML
    private TextField extraField;

    @FXML
    private TextField storeQuantityField;

    @FXML
    private TextField uuidSearchField;

    @FXML
    private ListView<String> itemsListView;

    @FXML
    private ListView<String> searchResultListView;

    private Store store;

    @FXML
    private void initialize() {
        store = new Store("GUI Store");
        StoreJsonStorage.loadFromJson(store, "src/main/java/sumdu/edu/ua/input.json");

        typeComboBox.getItems().add("Pants");
        typeComboBox.getItems().add("Shirts");
        typeComboBox.getItems().add("Jackets");
        typeComboBox.getItems().add("Shoes");
        typeComboBox.getSelectionModel().selectFirst();

        sizeComboBox.getItems().add(Size.XS);
        sizeComboBox.getItems().add(Size.S);
        sizeComboBox.getItems().add(Size.M);
        sizeComboBox.getItems().add(Size.L);
        sizeComboBox.getItems().add(Size.XL);
        sizeComboBox.getSelectionModel().select(Size.M);

        refreshList();

        itemsListView.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            if (event.isControlDown() && event.getCode() == KeyCode.C) {
                copySelectedUuidToClipboard();
                event.consume();
            }
        });
    }

    @FXML
    private void handleAdd() {
        try {
            String type = typeComboBox.getValue();
            String name = readText(nameField, "Name cannot be empty");
            Size size = sizeComboBox.getValue();
            double price = Double.parseDouble(readText(priceField, "Price cannot be empty"));
            String brand = readText(brandField, "Brand cannot be empty");
            int modelQuantity = Integer.parseInt(readText(modelQuantityField, "Model quantity cannot be empty"));
            String extra = readText(extraField, "Extra field cannot be empty");
            int storeQuantity = Integer.parseInt(readText(storeQuantityField, "Store quantity cannot be empty"));

            Clothes clothes = createClothes(type, name, size, price, brand, modelQuantity, extra);
            store.addNewClothes(clothes, storeQuantity);
            StoreJsonStorage.saveToJson(store, "src/main/java/sumdu/edu/ua/input.json");

            clearAddFields();
            refreshList();
            showInfo("Інформація", "Товар додано.\nUUID: " + clothes.getUuid());
        } catch (NumberFormatException e) {
            showError("Помилка", "Числові поля заповнені некоректно");
        } catch (IllegalArgumentException e) {
            showError("Помилка", e.getMessage());
        }
    }

    @FXML
    private void handleSearchByUuid() {
        searchResultListView.getItems().clear();

        String rawUuid = uuidSearchField.getText();

        if (rawUuid == null || rawUuid.trim().isEmpty()) {
            showError("Помилка", "Введіть UUID");
            return;
        }

        try {
            UUID uuid = UUID.fromString(rawUuid.trim());
            StoreItem item = store.searchByUuid(uuid);

            if (item == null) {
                showError("Помилка", "Об'єкт не знайдено");
                return;
            }

            Clothes clothes = item.getClothes();

            searchResultListView.getItems().add("UUID: " + clothes.getUuid());
            searchResultListView.getItems().add("Назва: " + clothes.getName());
            searchResultListView.getItems().add("Розмір: " + clothes.getSize());
            searchResultListView.getItems().add("Ціна: " + clothes.getPrice());
            searchResultListView.getItems().add("Бренд: " + clothes.getBrand());
            searchResultListView.getItems().add("Кількість у моделі: " + clothes.getQuantity());
            searchResultListView.getItems().add("Кількість в магазині: " + item.getQuantityInStore());

            if (clothes instanceof Pants pants) {
                searchResultListView.getItems().add("Тип: Pants");
                searchResultListView.getItems().add("Обхват талії: " + pants.getWaistSize());
            } else if (clothes instanceof Shirts shirts) {
                searchResultListView.getItems().add("Тип: Shirts");
                searchResultListView.getItems().add("Довжина рукава: " + shirts.getSleeveLength());
            } else if (clothes instanceof Jackets jackets) {
                searchResultListView.getItems().add("Тип: Jackets");
                searchResultListView.getItems().add("Капюшон: " + jackets.isHasHood());
            } else if (clothes instanceof Shoes shoes) {
                searchResultListView.getItems().add("Тип: Shoes");
                searchResultListView.getItems().add("Матеріал підошви: " + shoes.getSoleMaterial());
            }
        } catch (IllegalArgumentException e) {
            showError("Помилка", "Некоректний формат UUID");
        }
    }

    private Clothes createClothes(String type, String name, Size size, double price, String brand, int modelQuantity, String extra) {
        if ("Pants".equals(type)) {
            return new Pants(name, size, price, brand, modelQuantity, Integer.parseInt(extra));
        }
        if ("Shirts".equals(type)) {
            return new Shirts(name, size, price, brand, modelQuantity, Integer.parseInt(extra));
        }
        if ("Jackets".equals(type)) {
            return new Jackets(name, size, price, brand, modelQuantity, Boolean.parseBoolean(extra));
        }
        if ("Shoes".equals(type)) {
            return new Shoes(name, size, price, brand, modelQuantity, extra);
        }

        throw new IllegalArgumentException("Unknown type: " + type);
    }

    private void refreshList() {
        itemsListView.getItems().clear();

        List<StoreItem> items = store.getItems();
        int i;
        for (i = 0; i < items.size(); i++) {
            StoreItem item = items.get(i);
            Clothes clothes = item.getClothes();
            itemsListView.getItems().add(clothes.getName() + " | UUID: " + clothes.getUuid());
        }
    }

    private String readText(TextField field, String errorMessage) {
        String value = field.getText();
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
        return value.trim();
    }

    private void clearAddFields() {
        nameField.clear();
        priceField.clear();
        brandField.clear();
        modelQuantityField.clear();
        extraField.clear();
        storeQuantityField.clear();
    }

    private void copySelectedUuidToClipboard() {
        int selectedIndex = itemsListView.getSelectionModel().getSelectedIndex();

        if (selectedIndex < 0) {
            showError("Помилка", "Оберіть товар у списку");
            return;
        }

        StoreItem item = store.getItems().get(selectedIndex);
        String uuid = item.getClothes().getUuid().toString();

        ClipboardContent content = new ClipboardContent();
        content.putString(uuid);
        Clipboard.getSystemClipboard().setContent(content);

        showInfo("Інформація", "UUID скопійовано в буфер обміну");
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}