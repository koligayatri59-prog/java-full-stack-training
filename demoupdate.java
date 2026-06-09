package javabatch;

import java.sql.*;
import java.util.Scanner;

	public class demoupdate {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        String url = "jdbc:mysql://localhost:3306/sitj2";
	        String username = "root";
	        String password = "root";

	        try {

	            // Create Connection
	            Connection con = DriverManager.getConnection(
	                    url, username, password);
	            
	            // User Input
	            System.out.print("Enter Employee ID : ");
	            int id = sc.nextInt();

	            System.out.print("Enter New Salary : ");
	            double salaryl = sc.nextDouble();

	            // SQL Query
	            String query =
	                "UPDATE emp SET salaryl=? WHERE id=?";
	            
	         // Create PreparedStatement
	            PreparedStatement ps =
	                con.prepareStatement(query);

	            ps.setDouble(1, salaryl);
	            ps.setInt(2, id);

	            // Execute Update
	            int rows = ps.executeUpdate();

	            if (rows > 0) {
	                System.out.println("Employee salary Updated Successfully");

	        }
	            else {
	            	System.out.println("Employee ID not found");
	            }
	            ps.close();
	            con.close();
	            sc.close();
	    }catch(Exception e) {
	    	System.out.println(e);
	    }
	}
	}