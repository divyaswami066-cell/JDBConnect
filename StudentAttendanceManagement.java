
import java.sql.*;
import java.util.Scanner;

public class StudentAttendanceManagement {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/attendance_db";
        String user = "root";
        String password = "MySQL123";

        try (
            Connection con = DriverManager.getConnection(url, user, password);
            Scanner sc = new Scanner(System.in)
        ) {
            int choice;

            do {
                System.out.println("\n===== STUDENT ATTENDANCE MANAGEMENT =====");
                System.out.println("1. Insert attendance details");
                System.out.println("2. Display all attendance records");
                System.out.println("3. Search attendance by student ID");
                System.out.println("4. Calculate attendance percentage");
                System.out.println("5. Update attendance after a new class");
                System.out.println("6. Display students below 75%");
                System.out.println("7. Display students above 90%");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1: {
                        System.out.print("Enter attendance ID: ");
                        int attendanceId = sc.nextInt();

                        System.out.print("Enter student ID: ");
                        int studentId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter student name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter total classes: ");
                        int total = sc.nextInt();

                        System.out.print("Enter attended classes: ");
                        int attended = sc.nextInt();

                        if (total <= 0 || attended < 0 || attended > total) {
                            System.out.println("Invalid class details.");
                            break;
                        }

                        double percentage = attended * 100.0 / total;

                        String sql = "INSERT INTO attendance " +
                            "(attendance_id, student_id, student_name, " +
                            "total_classes, attended_classes, attendance_percentage) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";

                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setInt(1, attendanceId);
                            ps.setInt(2, studentId);
                            ps.setString(3, name);
                            ps.setInt(4, total);
                            ps.setInt(5, attended);
                            ps.setDouble(6, percentage);

                            ps.executeUpdate();
                            System.out.printf(
                                "Attendance inserted successfully. Percentage: %.2f%%%n",
                                percentage
                            );
                        }
                        break;
                    }

                    case 2: {
                        String sql = "SELECT * FROM attendance ORDER BY student_id";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {

                            System.out.println("\nID | Student ID | Name | Total | Attended | Percentage");

                            while (rs.next()) {
                                System.out.printf(
                                    "%d | %d | %s | %d | %d | %.2f%%%n",
                                    rs.getInt("attendance_id"),
                                    rs.getInt("student_id"),
                                    rs.getString("student_name"),
                                    rs.getInt("total_classes"),
                                    rs.getInt("attended_classes"),
                                    rs.getDouble("attendance_percentage")
                                );
                            }
                        }
                        break;
                    }

                    case 3: {
                        System.out.print("Enter student ID to search: ");
                        int id = sc.nextInt();

                        String sql = "SELECT * FROM attendance WHERE student_id = ?";

                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setInt(1, id);

                            try (ResultSet rs = ps.executeQuery()) {
                                if (rs.next()) {
                                    System.out.println("Student ID: " +
                                        rs.getInt("student_id"));
                                    System.out.println("Name: " +
                                        rs.getString("student_name"));
                                    System.out.println("Total classes: " +
                                        rs.getInt("total_classes"));
                                    System.out.println("Attended classes: " +
                                        rs.getInt("attended_classes"));
                                    System.out.printf("Attendance: %.2f%%%n",
                                        rs.getDouble("attendance_percentage"));
                                } else {
                                    System.out.println("Student not found.");
                                }
                            }
                        }
                        break;
                    }

                    case 4: {
                        String selectSql =
                            "SELECT student_id, total_classes, attended_classes " +
                            "FROM attendance";

                        String updateSql =
                            "UPDATE attendance SET attendance_percentage = ? " +
                            "WHERE student_id = ?";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(selectSql);
                             PreparedStatement ps = con.prepareStatement(updateSql)) {

                            while (rs.next()) {
                                int id = rs.getInt("student_id");
                                int total = rs.getInt("total_classes");
                                int attended = rs.getInt("attended_classes");

                                double percentage = total > 0
                                    ? attended * 100.0 / total : 0.0;

                                ps.setDouble(1, percentage);
                                ps.setInt(2, id);
                                ps.addBatch();
                            }

                            ps.executeBatch();
                            System.out.println("Attendance percentages calculated successfully.");
                        }
                        break;
                    }

                    case 5: {
                        System.out.print("Enter student ID: ");
                        int id = sc.nextInt();

                        System.out.print("Was the student present? (yes=1, no=0): ");
                        int present = sc.nextInt();

                        if (present != 0 && present != 1) {
                            System.out.println("Enter 1 for present or 0 for absent.");
                            break;
                        }

                        String sql = "UPDATE attendance SET " +
                            "total_classes = total_classes + 1, " +
                            "attended_classes = attended_classes + ?, " +
                            "attendance_percentage = " +
                            "(attended_classes + ?) * 100.0 / " +
                            "(total_classes + 1) " +
                            "WHERE student_id = ?";

                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setInt(1, present);
                            ps.setInt(2, present);
                            ps.setInt(3, id);

                            int rows = ps.executeUpdate();

                            if (rows > 0) {
                                System.out.println("Attendance updated successfully.");
                            } else {
                                System.out.println("Student not found.");
                            }
                        }
                        break;
                    }

                    case 6: {
                        String sql =
                            "SELECT student_id, student_name, attendance_percentage " +
                            "FROM attendance WHERE attendance_percentage < 75";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {

                            System.out.println("\nStudents below 75% attendance:");

                            boolean found = false;
                            while (rs.next()) {
                                System.out.printf("%d | %s | %.2f%%%n",
                                    rs.getInt("student_id"),
                                    rs.getString("student_name"),
                                    rs.getDouble("attendance_percentage"));
                                found = true;
                            }

                            if (!found) {
                                System.out.println("No students found.");
                            }
                        }
                        break;
                    }

                    case 7: {
                        String sql =
                            "SELECT student_id, student_name, attendance_percentage " +
                            "FROM attendance WHERE attendance_percentage > 90";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {

                            System.out.println("\nStudents above 90% attendance:");

                            boolean found = false;
                            while (rs.next()) {
                                System.out.printf("%d | %s | %.2f%%%n",
                                    rs.getInt("student_id"),
                                    rs.getString("student_name"),
                                    rs.getDouble("attendance_percentage"));
                                found = true;
                            }

                            if (!found) {
                                System.out.println("No students found.");
                            }
                        }
                        break;
                    }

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
