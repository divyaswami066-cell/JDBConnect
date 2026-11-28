import java.sql.*;
import java.util.Scanner;

public class BankAccountManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "MySQL123";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            while (true) {
                System.out.println("\n1. Create Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account");
                System.out.println("4. Deposit");
                System.out.println("5. Withdraw");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Enter account ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter account type: ");
                    String type = sc.nextLine();

                    System.out.print("Enter balance: ");
                    double balance = sc.nextDouble();

                    PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)");
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, type);
                    ps.setDouble(4, balance);
                    ps.executeUpdate();

                    System.out.println("Account created!");
                }

                else if (choice == 2) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM bank_accounts");

                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                                " " + rs.getString(3) + " " + rs.getDouble(4));
                }

                else if (choice == 3) {
                    System.out.print("Enter account ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM bank_accounts WHERE account_id=?");
                    ps.setInt(1, id);
                    ResultSet rs = ps.executeQuery();

                    if (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                                " " + rs.getString(3) + " " + rs.getDouble(4));
                    else
                        System.out.println("Account not found.");
                }

                else if (choice == 4 || choice == 5) {
                    System.out.print("Enter account ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT balance FROM bank_accounts WHERE account_id=?");
                    ps.setInt(1, id);
                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        double balance = rs.getDouble(1);

                        if (choice == 4) {
                            balance += amount;
                        } else if (amount > balance) {
                            System.out.println("Insufficient balance.");
                            continue;
                        } else {
                            balance -= amount;
                        }

                        PreparedStatement ps2 = con.prepareStatement(
                                "UPDATE bank_accounts SET balance=? WHERE account_id=?");
                        ps2.setDouble(1, balance);
                        ps2.setInt(2, id);
                        ps2.executeUpdate();

                        System.out.println("Updated balance: " + balance);
                    } else {
                        System.out.println("Account not found.");
                    }
                }

                else if (choice == 6) {
                    System.out.println("Exiting...");
                    con.close();
                    break;
                }

                else {
                    System.out.println("Invalid choice.");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}