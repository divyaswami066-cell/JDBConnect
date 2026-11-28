
import java.sql.*;
import java.util.Scanner;

public class DeleteStudent {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college_db";
        String user = "root";
        String password = "MySQL123";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in);
             Statement st = con.createStatement()) {

            st.executeUpdate("CREATE TABLE IF NOT EXISTS students (" +
                    "id INT PRIMARY KEY, name VARCHAR(50), status VARCHAR(20))");

            st.executeUpdate("INSERT IGNORE INTO students VALUES " +
                    "(1,'Asha','Active'),(2,'Ravi','Inactive')," +
                    "(3,'Priya','Active'),(4,'Arun','Inactive')," +
                    "(5,'Neha','Active'),(6,'Kiran','Active')," +
                    "(7,'Divya','Inactive'),(8,'Rahul','Active')," +
                    "(9,'Sneha','Active'),(10,'Manoj','Inactive')");

            System.out.println("All students:");
            show(st);

            System.out.print("Enter student ID to delete: ");
            int id = sc.nextInt();

            try (PreparedStatement ps =
                    con.prepareStatement("DELETE FROM students WHERE id = ?")) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();

                System.out.println(rows > 0
                        ? "Student deleted successfully."
                        : "No record was deleted. ID not found.");
            }

            System.out.println("Remaining students:");
            show(st);

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void show(Statement st) throws SQLException {
        try (ResultSet rs = st.executeQuery("SELECT * FROM students")) {
            while (rs.next())
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("status"));
        }
    }
}