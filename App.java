import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;

class App{
    public static void main(String[] args) {
        //url
        String url="jdbc:mysql://localhost:3306/company";
        //username
        String username="root";
        //password
        String password="MySQL123";

        try{
        //establish connection
         Connection con= DriverManager.getConnection(url,username,password);
          System.out.println("Database Connected !!!!!");


          String query="INSERT INTO data VALUES(?,?,?,?)";
          
          PreparedStatement ps = con.prepareStatement(query);
          ps.setInt(1,102);
          ps.setString(2,"divi");
          ps.setString(3,"CSE");
          ps.setInt(4,26);
          ps.executeUpdate();

        }
        catch(Exception e){
            System.out.println("Error !!!!!");
        }
    }
}