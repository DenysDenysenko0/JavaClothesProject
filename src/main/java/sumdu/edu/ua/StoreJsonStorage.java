package sumdu.edu.ua;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.UUID;
import sumdu.edu.ua.enums.Size;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * Клас для збереження і відновлення Store у JSON.
 */
public class StoreJsonStorage {

    public static void loadFromJson(Store store, String fileName) {
        Gson gson = new Gson();

        try {
            FileReader reader = new FileReader(fileName);
            Type listType = new TypeToken<ArrayList<StoreJsonData>>() {}.getType();
            List<StoreJsonData> raw = gson.fromJson(reader, listType);
            reader.close();

            if (raw == null) {
                return;
            }

            int i;
            for (i = 0; i < raw.size(); i++) {
                try {
                    StoreItem item = createStoreItemFromData(raw.get(i));
                    store.addNewClothes(item.getClothes(), item.getQuantityInStore());
                } catch (IllegalArgumentException e) {
                    System.out.println("Некоректний запис JSON: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка читання JSON: " + e.getMessage());
        }
    }

    public static void saveToJson(Store store, String fileName) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        List<StoreJsonData> raw = new ArrayList<StoreJsonData>();

        List<StoreItem> items = store.getItems();
        int i;
        for (i = 0; i < items.size(); i++) {
            raw.add(createDataFromStoreItem(items.get(i)));
        }

        try {
            FileWriter writer = new FileWriter(fileName);
            gson.toJson(raw, writer);
            writer.close();
        } catch (IOException e) {
            System.out.println("Помилка запису JSON: " + e.getMessage());
        }
    }

    private static StoreItem createStoreItemFromData(StoreJsonData d) {
        if (d == null) {
            throw new IllegalArgumentException("StoreJsonData cannot be null");
        }

        Size size = Size.valueOf(d.getSize());
        Clothes clothes;

        UUID uuid = UUID.fromString(d.getUuid());

        if ("Pants".equals(d.getType())) {
            clothes = new Pants(uuid, d.getName(), size, d.getPrice(), d.getBrand(), d.getModelQuantity(), Integer.parseInt(d.getExtra()));
        } else if ("Shirts".equals(d.getType())) {
            clothes = new Shirts(uuid, d.getName(), size, d.getPrice(), d.getBrand(), d.getModelQuantity(), Integer.parseInt(d.getExtra()));
        } else if ("Jackets".equals(d.getType())) {
            clothes = new Jackets(uuid, d.getName(), size, d.getPrice(), d.getBrand(), d.getModelQuantity(), Boolean.parseBoolean(d.getExtra()));
        } else if ("Shoes".equals(d.getType())) {
            clothes = new Shoes(uuid, d.getName(), size, d.getPrice(), d.getBrand(), d.getModelQuantity(), d.getExtra());
        } else {
            throw new IllegalArgumentException("Unknown type: " + d.getType());
        }

        return new StoreItem(clothes, d.getStoreQuantity());
    }

    private static StoreJsonData createDataFromStoreItem(StoreItem item) {
        StoreJsonData d = new StoreJsonData();
        Clothes c = item.getClothes();

        d.setUuid(c.getUuid().toString());
        d.setName(c.getName());
        d.setSize(c.getSize().name());
        d.setPrice(c.getPrice());
        d.setBrand(c.getBrand());
        d.setModelQuantity(c.getQuantity());
        d.setStoreQuantity(item.getQuantityInStore());
        d.setExtra("-");

        if (c instanceof Pants pants) {
            d.setType("Pants");
            d.setExtra(String.valueOf(pants.getWaistSize()));
        } else if (c instanceof Shirts shirts) {
            d.setType("Shirts");
            d.setExtra(String.valueOf(shirts.getSleeveLength()));
        } else if (c instanceof Jackets jackets) {
            d.setType("Jackets");
            d.setExtra(String.valueOf(jackets.isHasHood()));
        } else if (c instanceof Shoes shoes) {
            d.setType("Shoes");
            d.setExtra(shoes.getSoleMaterial());
        } else {
            throw new IllegalArgumentException("Unsupported type");
        }

        return d;
    }
}