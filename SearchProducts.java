
import java.sql.*;
import java.util.Scanner;

public class SearchProducts {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/product_db";
        String user = "root";
        String password = "MySQL123";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)) {

            Statement st = con.createStatement();

            // 1. Create product table
            st.executeUpdate("CREATE TABLE IF NOT EXISTS products (" +
                    "product_id INT PRIMARY KEY, product_name VARCHAR(100), price DOUBLE)");

            // 2. Insert 10 products
            st.executeUpdate("INSERT IGNORE INTO products VALUES " +
                    "(1,'Mouse',250),(2,'Keyboard',750),(3,'Headphones',1200)," +
                    "(4,'USB Cable',150),(5,'Monitor',8500),(6,'Laptop',45000)," +
                    "(7,'Webcam',1800),(8,'Speaker',2200),(9,'Pendrive',500)," +
                    "(10,'Printer',6500)");

            // 3. Accept minimum and maximum price
            System.out.print("Enter minimum price: ");
            double min = sc.nextDouble();

            System.out.print("Enter maximum price: ");
            double max = sc.nextDouble();

            if (min > max) {
                System.out.println("Minimum price cannot exceed maximum price.");
                return;
            }

            // 4 and 5. Search and display products in the range
            String sql = "SELECT product_name, price FROM products WHERE price BETWEEN ? AND ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setDouble(1, min);
                ps.setDouble(2, max);

                try (ResultSet rs = ps.executeQuery()) {
                    boolean found = false;

                    while (rs.next()) {
                        System.out.println(rs.getString("product_name") +
                                " - Rs. " + rs.getDouble("price"));
                        found = true;
                    }

                    // 6. Message if no products found
                    if (!found)
                        System.out.println("No products available in this price range.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
