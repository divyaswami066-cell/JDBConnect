import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;

class App2{
    public static void main(String[] args) {

        // Database URL
        String url = "jdbc:mysql://localhost:3306/college";

        // Username
        String username = "root";

        // Password
        String password = "MySQL123";

        try {
            // Establish connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected !!!!!");

            // SQL query
            String query = "INSERT INTO students VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            // First student: Shahida
            ps.setInt(1, 110);
            ps.setString(2, "divya");
            ps.setInt(3, 21);
            ps.setString(4, "CSD");
            ps.setString(5, "divya@example.com");

            ps.executeUpdate();

            System.out.println("Shahida Registered Successfully!");

            // Second student: Divya
            ps.setInt(1, 103);
            ps.setString(2, "Divya");
            ps.setString(3, "CSE Data Science");
            ps.setInt(4, 20);

            ps.executeUpdate();

            System.out.println("Divya Registered Successfully!");

            // Close connection
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
