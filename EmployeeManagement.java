import java.sql.*;
import java.util.Scanner;

public class EmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "MySQL123";

        try {
            // 1. Connect Java to MySQL
            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database connected successfully!");

            while (true) {

                System.out.println("\n===== EMPLOYEE INFORMATION MANAGEMENT =====");
                System.out.println("1. Insert Employee");
                System.out.println("2. Display All Employees");
                System.out.println("3. Search Employee by ID");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        // Insert employee information

                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Designation: ");
                        String designation = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        String insertQuery =
                                "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps =
                                con.prepareStatement(insertQuery);

                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setString(3, designation);
                        ps.setDouble(4, salary);
                        ps.setString(5, department);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println(
                                    "Employee inserted successfully!");
                        }

                        ps.close();
                        break;

                    case 2:
                        // Display all employees

                        String displayQuery =
                                "SELECT * FROM employees";

                        PreparedStatement ps2 =
                                con.prepareStatement(displayQuery);

                        ResultSet rs =
                                ps2.executeQuery();

                        System.out.println("\nEmployee Details:");

                        while (rs.next()) {

                            System.out.println(
                                    "ID: " + rs.getInt("employee_id"));

                            System.out.println(
                                    "Name: " + rs.getString("employee_name"));

                            System.out.println(
                                    "Designation: " + rs.getString("designation"));

                            System.out.println(
                                    "Salary: " + rs.getDouble("salary"));

                            System.out.println(
                                    "Department: " + rs.getString("department"));

                            System.out.println("--------------------------");
                        }

                        rs.close();
                        ps2.close();
                        break;

                    case 3:
                        // Search employee using ID

                        System.out.print("Enter Employee ID to search: ");
                        int searchId = sc.nextInt();

                        String searchQuery =
                                "SELECT employee_name, designation, salary "
                                + "FROM employees WHERE employee_id = ?";

                        PreparedStatement ps3 =
                                con.prepareStatement(searchQuery);

                        ps3.setInt(1, searchId);

                        ResultSet rs2 =
                                ps3.executeQuery();

                        if (rs2.next()) {

                            System.out.println("\nEmployee Found!");

                            System.out.println(
                                    "Employee Name: "
                                    + rs2.getString("employee_name"));

                            System.out.println(
                                    "Designation: "
                                    + rs2.getString("designation"));

                            System.out.println(
                                    "Salary: "
                                    + rs2.getDouble("salary"));

                        } else {

                            System.out.println(
                                    "Employee ID does not exist!");
                        }

                        rs2.close();
                        ps3.close();
                        break;

                    case 4:
                        System.out.println("Exiting program...");
                        con.close();
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}