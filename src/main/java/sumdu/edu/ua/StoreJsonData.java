package sumdu.edu.ua;

/**
 * Клас для збереження товару магазину.
 */
public class StoreJsonData {

    private String uuid;
    private String type;
    private String name;
    private String size;
    private double price;
    private String brand;
    private int modelQuantity;
    private String extra;
    private int storeQuantity;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getSize() {
        return size;
    }
    public void setSize(String size) {
        this.size = size;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getModelQuantity() {
        return modelQuantity;
    }
    public void setModelQuantity(int modelQuantity) {
        this.modelQuantity = modelQuantity;
    }

    public String getExtra() {
        return extra;
    }
    public void setExtra(String extra) {
        this.extra = extra;
    }

    public int getStoreQuantity() {
        return storeQuantity;
    }
    public void setStoreQuantity(int storeQuantity) {
        this.storeQuantity = storeQuantity;
    }
}