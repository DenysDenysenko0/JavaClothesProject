package sumdu.edu.ua;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Менеджер підключення до PostgreSQL.
 */
public class DatabaseManager {

    private String url;
    private String user;
    private String password;

    public DatabaseManager(String propertiesPath) {
        loadProperties(propertiesPath);
    }

    private void loadProperties(String propertiesPath) {
        if (propertiesPath == null || propertiesPath.trim().isEmpty()) {
            throw new IllegalArgumentException("Path to properties file is empty");
        }

        Properties properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream(propertiesPath);
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            throw new IllegalArgumentException("Cannot read properties file: " + e.getMessage());
        }

        this.url = properties.getProperty("db.url");
        this.user = properties.getProperty("db.user");
        this.password = properties.getProperty("db.password");

        if (url == null || user == null || password == null) {
            throw new IllegalArgumentException("db.url/db.user/db.password must be set in properties");
        }
    }

    public void insertClothesItem(StoreItem item) throws SQLException {
        if (item == null || item.getClothes() == null) {
            throw new IllegalArgumentException("StoreItem cannot be null");
        }

        String sql = "INSERT INTO clothes_items " +
                "(type, name, size, price, brand, model_quantity, store_quantity, waist_size, sleeve_length, has_hood, sole_material) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection connection = DriverManager.getConnection(url, user, password);
        PreparedStatement ps = connection.prepareStatement(sql);

        Clothes c = item.getClothes();

        ps.setString(1, c.getClass().getSimpleName());
        ps.setString(2, c.getName());
        ps.setString(3, c.getSize().name());
        ps.setDouble(4, c.getPrice());
        ps.setString(5, c.getBrand());
        ps.setInt(6, c.getQuantity());
        ps.setInt(7, item.getQuantityInStore());

        if (c instanceof Pants pants) {
            ps.setInt(8, pants.getWaistSize());
        } else {
            ps.setNull(8, java.sql.Types.INTEGER);
        }

        if (c instanceof Shirts shirts) {
            ps.setInt(9, shirts.getSleeveLength());
        } else {
            ps.setNull(9, java.sql.Types.INTEGER);
        }

        if (c instanceof Jackets jackets) {
            ps.setBoolean(10, jackets.isHasHood());
        } else {
            ps.setNull(10, java.sql.Types.BOOLEAN);
        }

        if (c instanceof Shoes shoes) {
            ps.setString(11, shoes.getSoleMaterial());
        } else {
            ps.setNull(11, java.sql.Types.VARCHAR);
        }

        ps.executeUpdate();
        ps.close();
        connection.close();
    }
}