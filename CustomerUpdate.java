
import java.sql.*;
import java.util.Scanner;
public class CustomerUpdate {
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

            System.out.print("Enter customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            // Search customer details
            PreparedStatement search = con.prepareStatement(
                "SELECT * FROM customers WHERE customer_id = ?"
            );
            search.setInt(1, id);

            ResultSet rs = search.executeQuery();

            if (rs.next()) {
                System.out.println("\nExisting Customer Details:");
                System.out.println("Name: " +
                    rs.getString("customer_name"));
                System.out.println("Email: " +
                    rs.getString("email"));
                System.out.println("Phone: " +
                    rs.getString("phone"));

                System.out.print("\nEnter new email: ");
                String email = sc.nextLine();

                System.out.print("Enter new phone: ");
                String phone = sc.nextLine();

                // Update customer details
                PreparedStatement update = con.prepareStatement(
                    "UPDATE customers SET email = ?, phone = ? " +
                    "WHERE customer_id = ?"
                );

                update.setString(1, email);
                update.setString(2, phone);
                update.setInt(3, id);

                int rows = update.executeUpdate();

                if (rows > 0) {
                    System.out.println(
                        "\nCustomer details updated successfully!"
                    );
                } else {
                    System.out.println("No changes made.");
                }
                update.close();
                // Display updated details
                PreparedStatement display = con.prepareStatement(
                    "SELECT * FROM customers WHERE customer_id = ?"
                );
                display.setInt(1, id);
                ResultSet updatedRs = display.executeQuery();

                if (updatedRs.next()) {
                    System.out.println("\nUpdated Customer Details:");
                    System.out.println("Customer ID: " +
                        updatedRs.getInt("customer_id"));
                    System.out.println("Name: " +
                        updatedRs.getString("customer_name"));
                    System.out.println("Email: " +
                        updatedRs.getString("email"));
                    System.out.println("Phone: " +
                        updatedRs.getString("phone"));
                }

                updatedRs.close();
                display.close();

            } else {
                System.out.println("Customer ID not found.");
            }

            rs.close();
            search.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
