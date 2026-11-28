import java.sql.*;
import java.util.Scanner;

public class CustomerManagement {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "MySQL123";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");

            while (true) {
                System.out.println("\n1. Register Customer");
                System.out.println("2. Display All Customers");
                System.out.println("3. Search Customer by ID");
                System.out.println("4. Search Customer by Phone");
                System.out.println("5. Display Customers by City");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Enter customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter city: ");
                    String city = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO customers VALUES (?, ?, ?, ?, ?)");

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, email);
                    ps.setString(4, phone);
                    ps.setString(5, city);

                    ps.executeUpdate();
                    System.out.println("Customer registered successfully!");
                }

                else if (choice == 2) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM customers");

                    if (!rs.isBeforeFirst()) {
                        System.out.println("No customers found.");
                    } else {
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + " " +
                                    rs.getString(2) + " " +
                                    rs.getString(3) + " " +
                                    rs.getString(4) + " " +
                                    rs.getString(5));
                        }
                    }
                }

                else if (choice == 3) {
                    System.out.print("Enter customer ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM customers WHERE customer_id = ?");
                    ps.setInt(1, id);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        System.out.println(rs.getInt(1) + " " +
                                rs.getString(2) + " " +
                                rs.getString(3) + " " +
                                rs.getString(4) + " " +
                                rs.getString(5));
                    } else {
                        System.out.println("Customer not found.");
                    }
                }

                else if (choice == 4) {
                    sc.nextLine();
                    System.out.print("Enter phone number: ");
                    String phone = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM customers WHERE phone = ?");
                    ps.setString(1, phone);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        System.out.println(rs.getInt(1) + " " +
                                rs.getString(2) + " " +
                                rs.getString(3) + " " +
                                rs.getString(4) + " " +
                                rs.getString(5));
                    } else {
                        System.out.println("Customer not found.");
                    }
                }

                else if (choice == 5) {
                    System.out.print("Enter city: ");
                    String city = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM customers WHERE city = ?");
                    ps.setString(1, city);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        do {
                            System.out.println(rs.getInt(1) + " " +
                                    rs.getString(2) + " " +
                                    rs.getString(3) + " " +
                                    rs.getString(4) + " " +
                                    rs.getString(5));
                        } while (rs.next());
                    } else {
                        System.out.println("Customer not found.");
                    }
                }

                else if (choice == 6) {
                    System.out.println("Exiting application.");
                    con.close();
                    sc.close();
                    break;
                }

                else {
                    System.out.println("Invalid choice.");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}