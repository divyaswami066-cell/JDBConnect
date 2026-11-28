
import java.sql.*;
import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/electricity_db";
        String user = "root";
        String password = "MySQL123";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)) {

            Statement st = con.createStatement();
            int choice;

            do {
                System.out.println("\n1.Insert Bill  2.Display All  3.Search by ID");
                System.out.println("4.Unpaid Bills  5.Usage > 200 Units");
                System.out.println("6.Update Payment  7.Total Unpaid Amount  0.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Bill ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Customer name: ");
                        String name = sc.nextLine();
                        System.out.print("Units consumed: ");
                        int units = sc.nextInt();
                        System.out.print("Amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Payment status (Paid/Unpaid): ");
                        String status = sc.nextLine();

                        PreparedStatement ins = con.prepareStatement(
                            "INSERT INTO electricity_bills VALUES (?, ?, ?, ?, ?)");
                        ins.setInt(1, id);
                        ins.setString(2, name);
                        ins.setInt(3, units);
                        ins.setDouble(4, amount);
                        ins.setString(5, status);
                        System.out.println(ins.executeUpdate() > 0
                            ? "Bill inserted successfully." : "Bill not inserted.");
                        ins.close();
                        break;

                    case 2:
                        display(st, "SELECT * FROM electricity_bills");
                        break;

                    case 3:
                        System.out.print("Enter bill ID: ");
                        int searchId = sc.nextInt();
                        PreparedStatement search = con.prepareStatement(
                            "SELECT * FROM electricity_bills WHERE bill_id = ?");
                        search.setInt(1, searchId);
                        ResultSet rs = search.executeQuery();
                        if (rs.next()) {
                            System.out.println(rs.getInt("bill_id") + " | " +
                                rs.getString("customer_name") + " | " +
                                rs.getInt("units_consumed") + " | " +
                                rs.getDouble("amount") + " | " +
                                rs.getString("payment_status"));
                        } else {
                            System.out.println("Bill not found.");
                        }
                        rs.close();
                        search.close();
                        break;

                    case 4:
                        display(st, "SELECT * FROM electricity_bills WHERE payment_status = 'Unpaid'");
                        break;

                    case 5:
                        display(st, "SELECT * FROM electricity_bills WHERE units_consumed > 200");
                        break;

                    case 6:
                        System.out.print("Enter bill ID: ");
                        int updateId = sc.nextInt();
                        PreparedStatement upd = con.prepareStatement(
                            "UPDATE electricity_bills SET payment_status = 'Paid' WHERE bill_id = ?");
                        upd.setInt(1, updateId);
                        System.out.println(upd.executeUpdate() > 0
                            ? "Payment status updated." : "Bill not found.");
                        upd.close();
                        break;

                    case 7:
                        ResultSet total = st.executeQuery(
                            "SELECT SUM(amount) AS total FROM electricity_bills WHERE payment_status = 'Unpaid'");
                        total.next();
                        System.out.println("Total unpaid amount: " + total.getDouble("total"));
                        total.close();
                        break;

                    case 0:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != 0);

            st.close();

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    static void display(Statement st, String query) throws SQLException {
        try (ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                System.out.println(rs.getInt("bill_id") + " | " +
                    rs.getString("customer_name") + " | " +
                    rs.getInt("units_consumed") + " units | " +
                    rs.getDouble("amount") + " | " +
                    rs.getString("payment_status"));
            }
        }
    }
}
