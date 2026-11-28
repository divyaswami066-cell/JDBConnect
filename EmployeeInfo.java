import java.sql.*;
import java.util.Scanner;

public class EmployeeInfo {
    public static void main(String[] args) {

        String username = "root";
        String password = "admin@123";
        String url = "jdbc:mysql://localhost:3306/college";

        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(url, username, password)) {

            System.out.println("Database connected successfully!");

            String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setInt(1, 1);
                ps.setString(2, "khanam");
                ps.setString(3, "chittor");
                ps.setInt(4, 200000);
                ps.setString(5, "AI&DS");
                ps.executeUpdate();

                ps.setInt(1, 2);
                ps.setString(2, "sana");
                ps.setString(3, "chittor");
                ps.setInt(4, 2000000);
                ps.setString(5, "AI");
                ps.executeUpdate();

                ps.setInt(1, 3);
                ps.setString(2, "khanumm");
                ps.setString(3, "chittor");
                ps.setInt(4, 500000);
                ps.setString(5, "DS");
                ps.executeUpdate();
            }

            System.out.println("Employees inserted successfully!");

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM employees")) {

                System.out.println("\nEmployee Details:");

                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " " +
                            rs.getString(2) + " " +
                            rs.getString(3) + " " +
                            rs.getInt(4) + " " +
                            rs.getString(5));
                }
            }

            System.out.print("\nEnter Employees ID to search: ");
            int searchid = sc.nextInt();

            String searchQuery = "SELECT * FROM employees WHERE employee_id = ?";

            try (PreparedStatement ps1 = con.prepareStatement(searchQuery)) {

                ps1.setInt(1, searchid);

                try (ResultSet rs1 = ps1.executeQuery()) {

                    if (rs1.next()) {
                        System.out.println("\nEmployee found:");
                        System.out.println(rs1.getInt(1) + " " +
                                rs1.getString(2) + " " +
                                rs1.getString(3) + " " +
                                rs1.getInt(4) + " " +
                                rs1.getString(5));
                    } else {
                        System.out.println("Employees not found.");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input: Please enter a number.");
        }
    }
}