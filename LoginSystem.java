import java.sql.*;
import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/login_db";
        String user = "root";
        String password = "MySQL123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    url, user, password);

            Scanner sc = new Scanner(System.in);

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                // User registration
                System.out.print("Enter username: ");
                String username = sc.nextLine();

                System.out.print("Enter password: ");
                String pass = sc.nextLine();

                System.out.print("Enter email: ");
                String email = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users (username, password, email) " +
                    "VALUES (?, ?, ?)");

                ps.setString(1, username);
                ps.setString(2, pass);
                ps.setString(3, email);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Registration successful.");
                }

            } else if (choice == 2) {
                // User login
                System.out.print("Enter username: ");
                String username = sc.nextLine();

                System.out.print("Enter password: ");
                String pass = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM users " +
                    "WHERE username = ? AND password = ?");

                ps.setString(1, username);
                ps.setString(2, pass);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    System.out.println("Login successful!");
                } else {
                    System.out.println("Invalid credentials.");
                }

            } else {
                System.out.println("Invalid choice.");
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}