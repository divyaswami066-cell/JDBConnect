
import java.sql.*;
import java.util.Scanner;

public class StudentMarksManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root", password = "MySQL123";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Database connected!");

            while (true) {
                System.out.println("\n1.Insert 2.Display 3.Search ID");
                System.out.println("4.Above 80 5.Failed 6.Update 7.Highest 8.Exit");
                System.out.print("Choice: ");
                int ch = sc.nextInt();

                if (ch == 8) {
                    con.close();
                    sc.close();
                    break;
                }

                PreparedStatement ps = null;

                if (ch == 1) {
                    System.out.print("Mark ID: ");
                    int mid = sc.nextInt();
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Subject: ");
                    String sub = sc.nextLine();
                    System.out.print("Marks: ");
                    int marks = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Result: ");
                    String result = sc.nextLine();

                    ps = con.prepareStatement(
                        "INSERT INTO students_marks VALUES(?,?,?,?,?)");
                    ps.setInt(1, mid);
                    ps.setInt(2, sid);
                    ps.setString(3, sub);
                    ps.setInt(4, marks);
                    ps.setString(5, result);
                    ps.executeUpdate();
                    System.out.println("Marks inserted!");
                } else if (ch == 2) {
                    ps = con.prepareStatement("SELECT * FROM students_marks");
                } else if (ch == 3) {
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    ps = con.prepareStatement(
                        "SELECT * FROM student_marks WHERE student_id=?");
                    ps.setInt(1, sid);
                } else if (ch == 4) {
                    ps = con.prepareStatement(
                        "SELECT * FROM student_marks WHERE marks>80");
                } else if (ch == 5) {
                    ps = con.prepareStatement(
                        "SELECT * FROM student_marks WHERE marks<35");
                } else if (ch == 6) {
                    System.out.print("Mark ID: ");
                    int mid = sc.nextInt();
                    System.out.print("New marks: ");
                    int marks = sc.nextInt();
                    ps = con.prepareStatement(
                        "UPDATE student_marks SET marks=? WHERE mark_id=?");
                    ps.setInt(1, marks);
                    ps.setInt(2, mid);
                    int rows = ps.executeUpdate();
                    System.out.println(rows > 0 ? "Updated!" : "Record not found!");
                } else if (ch == 7) {
                    ps = con.prepareStatement(
                        "SELECT MAX(marks) FROM student_marks");
                } else {
                    System.out.println("Invalid choice!");
                    continue;
                }

                if (ch != 1 && ch != 6) {
                    ResultSet rs = ps.executeQuery();
                    boolean found = false;
                    while (rs.next()) {
                        found = true;
                        if (ch == 7)
                            System.out.println("Highest marks: " + rs.getInt(1));
                        else
                            System.out.println(rs.getInt(1) + " " +
                                rs.getInt(2) + " " + rs.getString(3) + " " +
                                rs.getInt(4) + " " + rs.getString(5));
                    }
                    if (!found) System.out.println("No records found!");
                    rs.close();
                }
                ps.close();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}