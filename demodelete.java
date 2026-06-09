package javabatch;
import java.sql.*;
import java.util.Scanner;

public class demodelete {

	public static void main(String[] args) {

	    Scanner sc = new Scanner(System.in);

	    String url = "jdbc:mysql://localhost:3306/sitj2";
	    String username = "root";
	    String password = "root";

	    try {

	        // Create Connection
	        Connection con = DriverManager.getConnection(
	                url, username, password);

	        // Take Employee ID from User
	        System.out.print("Enter Employee ID to Delete: ");
	        int id = sc.nextInt();
	        
	     // SQL Query
	        String query = "DELETE FROM emp WHERE id=?";

	        // Create PreparedStatement
	        PreparedStatement ps =
	                con.prepareStatement(query);

	        ps.setInt(1, id);

	        // Execute Delete Query
	        int rows = ps.executeUpdate();
	        if (rows > 0) {
                System.out.println("Employee Record Deleted Successfully.");
            } else {
                System.out.println("Employee ID Not Found.");
            }

            // Close Resources
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
	}        
}
