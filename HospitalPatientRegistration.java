import java.sql.*;
import java.util.Scanner;

public class HospitalPatientRegistration {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String username = "root";
        String password = "MySQL123";

        try (
            Connection con = DriverManager.getConnection(url, username, password);
            Scanner sc = new Scanner(System.in)
        ) {

            System.out.println("Database Connected Successfully!");

            while (true) {

                System.out.println("\n===== HOSPITAL PATIENT REGISTRATION =====");
                System.out.println("1. Register New Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient By ID");
                System.out.println("4. Search Patient By Disease");
                System.out.println("5. Update Assigned Doctor");
                System.out.println("6. Delete Patient Record");
                System.out.println("7. Display Patients By Doctor");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Patient Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Disease: ");
                        String disease = sc.nextLine();

                        System.out.print("Enter Doctor Name: ");
                        String doctor = sc.nextLine();

                        String insert = "INSERT INTO patients VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(insert);

                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setInt(3, age);
                        ps.setString(4, disease);
                        ps.setString(5, doctor);

                        ps.executeUpdate();

                        System.out.println("Patient Registered Successfully!");

                        ps.close();
                        break;

                    case 2:
                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery("SELECT * FROM patients");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("patient_id") + " | " +
                                rs.getString("patient_name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("disease") + " | " +
                                rs.getString("doctor_name")
                            );
                        }

                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter Patient ID: ");
                        int searchId = sc.nextInt();

                        PreparedStatement search = con.prepareStatement(
                            "SELECT * FROM patients WHERE patient_id = ?"
                        );

                        search.setInt(1, searchId);

                        ResultSet result = search.executeQuery();

                        if (result.next()) {
                            System.out.println("Patient ID: " + result.getInt("patient_id"));
                            System.out.println("Patient Name: " + result.getString("patient_name"));
                            System.out.println("Age: " + result.getInt("age"));
                            System.out.println("Disease: " + result.getString("disease"));
                            System.out.println("Doctor: " + result.getString("doctor_name"));
                        } else {
                            System.out.println("Patient Not Found!");
                        }

                        result.close();
                        search.close();
                        break;

                    case 4:
                        System.out.print("Enter Disease Name: ");
                        String searchDisease = sc.nextLine();

                        PreparedStatement diseaseSearch = con.prepareStatement(
                            "SELECT * FROM patients WHERE disease = ?"
                        );

                        diseaseSearch.setString(1, searchDisease);

                        ResultSet diseaseResult = diseaseSearch.executeQuery();

                        while (diseaseResult.next()) {
                            System.out.println(
                                diseaseResult.getInt("patient_id") + " | " +
                                diseaseResult.getString("patient_name") + " | " +
                                diseaseResult.getInt("age") + " | " +
                                diseaseResult.getString("disease") + " | " +
                                diseaseResult.getString("doctor_name")
                            );
                        }

                        diseaseResult.close();
                        diseaseSearch.close();
                        break;

                    case 5:
                        System.out.print("Enter Patient ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Doctor Name: ");
                        String newDoctor = sc.nextLine();

                        PreparedStatement update = con.prepareStatement(
                            "UPDATE patients SET doctor_name = ? WHERE patient_id = ?"
                        );

                        update.setString(1, newDoctor);
                        update.setInt(2, updateId);

                        int updated = update.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Doctor Updated Successfully!");
                        } else {
                            System.out.println("Patient Not Found!");
                        }

                        update.close();
                        break;

                    case 6:
                        System.out.print("Enter Patient ID to Delete: ");
                        int deleteId = sc.nextInt();

                        PreparedStatement delete = con.prepareStatement(
                            "DELETE FROM patients WHERE patient_id = ?"
                        );

                        delete.setInt(1, deleteId);

                        int deleted = delete.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Patient Record Deleted Successfully!");
                        } else {
                            System.out.println("Patient Not Found!");
                        }

                        delete.close();
                        break;

                    case 7:
                        System.out.print("Enter Doctor Name: ");
                        String doctorName = sc.nextLine();

                        PreparedStatement doctorSearch = con.prepareStatement(
                            "SELECT * FROM patients WHERE doctor_name = ?"
                        );

                        doctorSearch.setString(1, doctorName);

                        ResultSet doctorResult = doctorSearch.executeQuery();

                        while (doctorResult.next()) {
                            System.out.println(
                                doctorResult.getInt("patient_id") + " | " +
                                doctorResult.getString("patient_name") + " | " +
                                doctorResult.getInt("age") + " | " +
                                doctorResult.getString("disease")
                            );
                        }

                        doctorResult.close();
                        doctorSearch.close();
                        break;

                    case 8:
                        System.out.println("Thank You!");
                        return;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}