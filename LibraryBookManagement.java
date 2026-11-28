import java.sql.*;
import java.util.Scanner;

public class LibraryBookManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, "root", "MySQL123");

            while (true) {
                System.out.println("\n1.Add 2.Display 3.Search ID 4.Author 5.Category 6.Update 7.Unavailable 8.Exit");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Copies: ");
                    int copies = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement("INSERT INTO books VALUES(?,?,?,?,?)");
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, author);
                    ps.setString(4, cat);
                    ps.setInt(5, copies);
                    ps.executeUpdate();
                    System.out.println("Book added.");
                }

                else if (ch == 2 || ch == 7) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(ch == 2 ? "SELECT * FROM books" :
                            "SELECT * FROM books WHERE available_copies=0");
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getString(3) + " " + rs.getString(4) + " " + rs.getInt(5));
                }

                else if (ch == 3 || ch == 4 || ch == 5) {
                    String q = ch == 3 ? "SELECT * FROM books WHERE book_id=?" :
                            ch == 4 ? "SELECT * FROM books WHERE author=?" :
                            "SELECT * FROM books WHERE category=?";

                    System.out.print("Enter search value: ");
                    String value = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setString(1, value);
                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        do {
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                    rs.getString(3) + " " + rs.getString(4) + " " + rs.getInt(5));
                        } while (rs.next());
                    } else System.out.println("Book not found.");
                }

                else if (ch == 6) {
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    System.out.print("New copies: ");
                    int copies = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                            "UPDATE books SET available_copies=? WHERE book_id=?");
                    ps.setInt(1, copies);
                    ps.setInt(2, id);

                    if (ps.executeUpdate() > 0) System.out.println("Updated.");
                    else System.out.println("Book not found.");
                }

                else if (ch == 8) {
                    con.close();
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}