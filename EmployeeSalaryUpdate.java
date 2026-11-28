import java.sql.*;
import java.util.Scanner;

public class EmployeeSalaryUpdate {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "MySQL123";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM employees");

            while (rs.next())
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                        rs.getString(3) + " " + rs.getDouble(4) + " " + rs.getString(5));

            System.out.print("Enter employee ID: ");
            int id = sc.nextInt();
            System.out.print("Enter new salary: ");
            double salary = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE employees SET salary=? WHERE employee_id=?");
            ps.setDouble(1, salary);
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Salary updated!");

                PreparedStatement ps2 = con.prepareStatement(
                        "SELECT * FROM employees WHERE employee_id=?");
                ps2.setInt(1, id);
                ResultSet rs2 = ps2.executeQuery();

                if (rs2.next())
                    System.out.println(rs2.getInt(1) + " " + rs2.getString(2) + " " +
                            rs2.getString(3) + " " + rs2.getDouble(4) + " " + rs2.getString(5));
            } else {
                System.out.println("Employee ID not found.");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}