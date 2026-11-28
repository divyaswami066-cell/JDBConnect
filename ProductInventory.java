import java.sql.*;
import java.util.Scanner;

public class ProductInventory {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "MySQL123";

        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(url, user, password)) {

            while (true) {
                System.out.println("\n1.Insert 2.Display 3.Search 4.Category 5.Low Stock 6.Count 7.Exit");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 7) break;

                if (choice == 1) {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Category: ");
                    String category = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Stock: ");
                    int stock = sc.nextInt();
                    sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO products VALUES (?, ?, ?, ?, ?)");

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, category);
                    ps.setDouble(4, price);
                    ps.setInt(5, stock);
                    ps.executeUpdate();
                    ps.close();
                    System.out.println("Product inserted!");

                } else if (choice == 2) {
                    ResultSet rs = con.createStatement()
                            .executeQuery("SELECT * FROM products");

                    while (rs.next()) printProduct(rs);

                } else if (choice == 3) {
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM products WHERE product_id=?");
                    ps.setInt(1, id);
                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) printProduct(rs);
                    else System.out.println("Product not found!");

                } else if (choice == 4) {
                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM products WHERE category=?");
                    ps.setString(1, category);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) printProduct(rs);

                } else if (choice == 5) {
                    ResultSet rs = con.createStatement().executeQuery(
                            "SELECT * FROM products WHERE stock_quantity<10");

                    while (rs.next()) printProduct(rs);

                } else if (choice == 6) {
                    ResultSet rs = con.createStatement()
                            .executeQuery("SELECT COUNT(*) FROM products");

                    if (rs.next())
                        System.out.println("Total Products: " + rs.getInt(1));

                } else {
                    System.out.println("Invalid choice!");
                }
            }

            System.out.println("Program closed!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static void printProduct(ResultSet rs) throws SQLException {
        System.out.println(rs.getInt(1) + " " +
                rs.getString(2) + " " +
                rs.getString(3) + " " +
                rs.getDouble(4) + " " +
                rs.getInt(5));
    }
}