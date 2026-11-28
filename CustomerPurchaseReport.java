
import java.sql.*;
import java.util.Scanner;

public class CustomerPurchaseReport {

    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "MySQL123";

    public static void main(String[] args) {

        try (
            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );
            Scanner sc = new Scanner(System.in)
        ) {
            int choice;

            do {
                System.out.println("\n===== CUSTOMER PURCHASE REPORT =====");
                System.out.println("1. Customer Names and Purchased Products");
                System.out.println("2. Product Names, Quantities and Total Amounts");
                System.out.println("3. Display All Customers");
                System.out.println("4. Total Orders for Each Customer");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a number.");
                    sc.next();
                    choice = 0;
                    continue;
                }

                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        showCustomerPurchases(con);
                        break;

                    case 2:
                        showProductDetails(con);
                        break;

                    case 3:
                        showAllCustomers(con);
                        break;

                    case 4:
                        showOrderCounts(con);
                        break;

                    case 5:
                        System.out.println("Program ended.");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } while (choice != 5);

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // 1. Display customer names with purchased products
    static void showCustomerPurchases(Connection con)
            throws SQLException {

        String sql =
            "SELECT c.customer_name, o.product_name, o.quantity " +
            "FROM customers c " +
            "JOIN orders o " +
            "ON c.customer_name = o.customer_name " +
            "ORDER BY c.customer_name";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nCustomer\tProduct\t\tQuantity");
            System.out.println("----------------------------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getString("customer_name") + "\t\t" +
                    rs.getString("product_name") + "\t\t" +
                    rs.getInt("quantity")
                );
            }
        }
    }

    // 2. Display product names, quantities and total amounts
    static void showProductDetails(Connection con)
            throws SQLException {

        String sql =
            "SELECT product_name, quantity, total_amount " +
            "FROM orders " +
            "ORDER BY product_name";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nProduct\t\tQuantity\tTotal Amount");
            System.out.println("----------------------------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getString("product_name") + "\t\t" +
                    rs.getInt("quantity") + "\t\t" +
                    rs.getDouble("total_amount")
                );
            }
        }
    }

    // 3. Display all customers, including customers without orders
    static void showAllCustomers(Connection con)
            throws SQLException {

        String sql =
            "SELECT c.customer_id, c.customer_name, " +
            "o.product_name, o.quantity " +
            "FROM customers c " +
            "LEFT JOIN orders o " +
            "ON c.customer_name = o.customer_name " +
            "ORDER BY c.customer_id";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nID\tCustomer\tProduct\t\tQuantity");
            System.out.println("----------------------------------------------");

            while (rs.next()) {
                String product = rs.getString("product_name");
                Object quantity = rs.getObject("quantity");

                if (product == null) {
                    product = "No orders";
                }

                System.out.println(
                    rs.getInt("customer_id") + "\t" +
                    rs.getString("customer_name") + "\t\t" +
                    product + "\t\t" +
                    (quantity == null ? "-" : quantity)
                );
            }
        }
    }

    // 4. Display total number of orders for each customer
    static void showOrderCounts(Connection con)
            throws SQLException {

        String sql =
            "SELECT c.customer_name, COUNT(o.order_id) AS total_orders " +
            "FROM customers c " +
            "LEFT JOIN orders o " +
            "ON c.customer_name = o.customer_name " +
            "GROUP BY c.customer_id, c.customer_name " +
            "ORDER BY c.customer_id";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nCustomer\tTotal Orders");
            System.out.println("------------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getString("customer_name") + "\t\t" +
                    rs.getInt("total_orders")
                );
            }
        }
    }
}
