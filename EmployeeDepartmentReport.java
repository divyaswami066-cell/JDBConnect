
import java.sql.*;
import java.util.Scanner;

public class EmployeeDepartmentReport {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee_db";
        String user = "root";
        String password = "MySQL123";

        try (
            Connection con = DriverManager.getConnection(url, user, password);
            Scanner sc = new Scanner(System.in)
        ) {
            int choice;

            do {
                System.out.println("\n===== EMPLOYEE DEPARTMENT REPORT =====");
                System.out.println("1. Display employees by department");
                System.out.println("2. Count employees in each department");
                System.out.println("3. Calculate average salary");
                System.out.println("4. Employees earning above department average");
                System.out.println("5. Display all employees");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter department name: ");
                        String dept = sc.nextLine();

                        String sql1 =
                            "SELECT * FROM employees WHERE department = ?";

                        try (PreparedStatement ps =
                                 con.prepareStatement(sql1)) {

                            ps.setString(1, dept);

                            try (ResultSet rs = ps.executeQuery()) {
                                boolean found = false;

                                while (rs.next()) {
                                    System.out.println(
                                        rs.getInt("employee_id") + " | " +
                                        rs.getString("employee_name") + " | " +
                                        rs.getString("department") + " | Rs. " +
                                        rs.getDouble("salary")
                                    );
                                    found = true;
                                }

                                if (!found) {
                                    System.out.println(
                                        "No employees found in this department."
                                    );
                                }
                            }
                        }
                        break;

                    case 2:
                        String sql2 =
                            "SELECT department, COUNT(*) AS total_employees " +
                            "FROM employees GROUP BY department";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql2)) {

                            System.out.println("\nDepartment-wise Employee Count:");

                            while (rs.next()) {
                                System.out.println(
                                    rs.getString("department") + " : " +
                                    rs.getInt("total_employees")
                                );
                            }
                        }
                        break;

                    case 3:
                        String sql3 =
                            "SELECT AVG(salary) AS average_salary FROM employees";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql3)) {

                            if (rs.next()) {
                                System.out.printf(
                                    "Average salary of all employees: Rs. %.2f%n",
                                    rs.getDouble("average_salary")
                                );
                            }
                        }
                        break;

                    case 4:
                        String sql4 =
                            "SELECT employee_id, employee_name, department, salary " +
                            "FROM employees e " +
                            "WHERE salary > (" +
                            "SELECT AVG(salary) FROM employees " +
                            "WHERE department = e.department)";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql4)) {

                            System.out.println(
                                "\nEmployees earning above their department average:"
                            );

                            boolean found = false;

                            while (rs.next()) {
                                System.out.println(
                                    rs.getInt("employee_id") + " | " +
                                    rs.getString("employee_name") + " | " +
                                    rs.getString("department") + " | Rs. " +
                                    rs.getDouble("salary")
                                );
                                found = true;
                            }

                            if (!found) {
                                System.out.println("No employees found.");
                            }
                        }
                        break;

                    case 5:
                        String sql5 = "SELECT * FROM employees";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql5)) {

                            System.out.println("\nAll Employees:");

                            while (rs.next()) {
                                System.out.println(
                                    rs.getInt("employee_id") + " | " +
                                    rs.getString("employee_name") + " | " +
                                    rs.getString("department") + " | Rs. " +
                                    rs.getDouble("salary")
                                );
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Program closed.");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } while (choice != 0);

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
