
import java.sql.*;
import java.util.Scanner;

public class SalesRevenueReport {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "MySQL123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                url, user, password
            );

            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n===== SALES REVENUE REPORT =====");
                System.out.println("1. Display all sales");
                System.out.println("2. Calculate total revenue");
                System.out.println("3. Calculate average sales amount");
                System.out.println("4. Find highest sales amount");
                System.out.println("5. Find lowest sales amount");
                System.out.println("6. Count total transactions");
                System.out.println("7. Search sales by date");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1: {
                        String sql = "SELECT * FROM sales ORDER BY sale_id";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {

                            System.out.println(
                                "\nID | Product | Quantity | Amount | Date"
                            );

                            while (rs.next()) {
                                System.out.printf(
                                    "%d | %s | %d | Rs. %.2f | %s%n",
                                    rs.getInt("sale_id"),
                                    rs.getString("product_name"),
                                    rs.getInt("quantity"),
                                    rs.getDouble("amount"),
                                    rs.getDate("sale_date")
                                );
                            }
                        }
                        break;
                    }

                    case 2: {
                        String sql =
                            "SELECT SUM(amount) AS total_revenue FROM sales";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {

                            if (rs.next()) {
                                System.out.printf(
                                    "Total revenue: Rs. %.2f%n",
                                    rs.getDouble("total_revenue")
                                );
                            }
                        }
                        break;
                    }

                    case 3: {
                        String sql =
                            "SELECT AVG(amount) AS average_amount FROM sales";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {

                            if (rs.next()) {
                                System.out.printf(
                                    "Average sales amount: Rs. %.2f%n",
                                    rs.getDouble("average_amount")
                                );
                            }
                        }
                        break;
                    }

                    case 4: {
                        String sql =
                            "SELECT MAX(amount) AS highest_amount FROM sales";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {

                            if (rs.next()) {
                                System.out.printf(
                                    "Highest sales amount: Rs. %.2f%n",
                                    rs.getDouble("highest_amount")
                                );
                            }
                        }
                        break;
                    }

                    case 5: {
                        String sql =
                            "SELECT MIN(amount) AS lowest_amount FROM sales";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {

                            if (rs.next()) {
                                System.out.printf(
                                    "Lowest sales amount: Rs. %.2f%n",
                                    rs.getDouble("lowest_amount")
                                );
                            }
                        }
                        break;
                    }

                    case 6: {
                        String sql =
                            "SELECT COUNT(*) AS total_transactions FROM sales";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {

                            if (rs.next()) {
                                System.out.println(
                                    "Total transactions: " +
                                    rs.getInt("total_transactions")
                                );
                            }
                        }
                        break;
                    }

                    case 7: {
                        System.out.print(
                            "Enter date (YYYY-MM-DD): "
                        );
                        String date = sc.nextLine().trim();

                        String sql =
                            "SELECT * FROM sales WHERE sale_date = ?";

                        try (PreparedStatement ps =
                                 con.prepareStatement(sql)) {

                            ps.setDate(1, Date.valueOf(date));

                            try (ResultSet rs = ps.executeQuery()) {
                                boolean found = false;

                                System.out.println("\nSales on " + date + ":");

                                while (rs.next()) {
                                    System.out.printf(
                                        "%d | %s | Quantity: %d | Rs. %.2f | %s%n",
                                        rs.getInt("sale_id"),
                                        rs.getString("product_name"),
                                        rs.getInt("quantity"),
                                        rs.getDouble("amount"),
                                        rs.getDate("sale_date")
                                    );
                                    found = true;
                                }

                                if (!found) {
                                    System.out.println(
                                        "No sales found for this date."
                                    );
                                }
                            }
                        } catch (IllegalArgumentException e) {
                            System.out.println(
                                "Invalid date. Use YYYY-MM-DD format."
                            );
                        }
                        break;
                    }

                    case 0:
                        System.out.println("Program closed.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 0);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
