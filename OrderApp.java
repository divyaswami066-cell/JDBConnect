import java.sql.*;
import java.util.Scanner;

public class OrderApp {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college", "root", "MySQL123"
        );

        while (true) {
            System.out.println("\n1.Add Order  2.Display All  3.Search ID");
            System.out.println("4.Customer Orders  5.Update Status");
            System.out.println("6.Pending Orders  7.Delete Cancelled  8.Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            PreparedStatement ps;
            ResultSet rs;

            switch (ch) {
                case 1:
                    ps = con.prepareStatement(
                        "INSERT INTO orders VALUES(?,?,?,?,?,?)"
                    );
                    System.out.print("Order ID: ");
                    ps.setInt(1, sc.nextInt());
                    sc.nextLine();
                    System.out.print("Customer name: ");
                    ps.setString(2, sc.nextLine());
                    System.out.print("Product name: ");
                    ps.setString(3, sc.nextLine());
                    System.out.print("Quantity: ");
                    ps.setInt(4, sc.nextInt());
                    System.out.print("Total amount: ");
                    ps.setDouble(5, sc.nextDouble());
                    sc.nextLine();
                    System.out.print("Order status: ");
                    ps.setString(6, sc.nextLine());
                    ps.executeUpdate();
                    System.out.println("Order added.");
                    break;

                case 2:
                    ps = con.prepareStatement("SELECT * FROM orders");
                    rs = ps.executeQuery();
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " | " +
                            rs.getString(2) + " | " + rs.getString(3) +
                            " | " + rs.getInt(4) + " | " +
                            rs.getDouble(5) + " | " + rs.getString(6));
                    break;

                case 3:
                    System.out.print("Enter order ID: ");
                    int id = sc.nextInt();
                    ps = con.prepareStatement(
                        "SELECT * FROM orders WHERE order_id=?"
                    );
                    ps.setInt(1, id);
                    rs = ps.executeQuery();
                    if (rs.next())
                        System.out.println(rs.getInt(1) + " | " +
                            rs.getString(2) + " | " + rs.getString(3) +
                            " | " + rs.getInt(4) + " | " +
                            rs.getDouble(5) + " | " + rs.getString(6));
                    else
                        System.out.println("Order not found.");
                    break;

                case 4:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    ps = con.prepareStatement(
                        "SELECT * FROM orders WHERE customer_name=?"
                    );
                    ps.setString(1, name);
                    rs = ps.executeQuery();
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " | " +
                            rs.getString(2) + " | " + rs.getString(3) +
                            " | " + rs.getInt(4) + " | " +
                            rs.getDouble(5) + " | " + rs.getString(6));
                    break;

                case 5:
                    System.out.print("Enter order ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New status: ");
                    String status = sc.nextLine();
                    ps = con.prepareStatement(
                        "UPDATE orders SET order_status=? WHERE order_id=?"
                    );
                    ps.setString(1, status);
                    ps.setInt(2, id);
                    System.out.println(ps.executeUpdate() > 0
                        ? "Status updated." : "Order not found.");
                    break;

                case 6:
                    ps = con.prepareStatement(
                        "SELECT * FROM orders WHERE order_status='Pending'"
                    );
                    rs = ps.executeQuery();
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " | " +
                            rs.getString(2) + " | " + rs.getString(3) +
                            " | " + rs.getInt(4) + " | " +
                            rs.getDouble(5) + " | " + rs.getString(6));
                    break;

                case 7:
                    System.out.print("Enter cancelled order ID: ");
                    id = sc.nextInt();
                    ps = con.prepareStatement(
                        "DELETE FROM orders WHERE order_id=? AND order_status='Cancelled'"
                    );
                    ps.setInt(1, id);
                    System.out.println(ps.executeUpdate() > 0
                        ? "Cancelled order deleted." : "Cancelled order not found.");
                    break;

                case 8:
                    con.close();
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}