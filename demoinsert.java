package java2batch;

import java.sql.*;
import java.util.Scanner;

public class demoinsert {
 public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 try {
		 //Database Connection details
		 String url="jdbc:mysql://localhost:3306/sitj2";
		 String username="root";
		 String password="root";
		 //Establish Connection
		 Connection con=DriverManager.getConnection(url,username,password);
		 //take Input from user
		 System.out.print("Enter Employee ID:");
		 int id=sc.nextInt();
		 sc.nextLine();
		 
		 System.out.print("Enter Employee Name:");
		 String name=sc.nextLine();
		 
		 System.out.print("Enter Salary:");
		 double salaryl=sc.nextDouble();
		 
		 //SQL Query
		 String query="INSERT INTO emp(id,name,salaryl) VALUES(?,?,?)";
		 
		 //Create PreparedStatement
		 PreparedStatement ps=con.prepareStatement(query);
		 
		 //set values 
		 ps.setInt(1,  id);
		 ps.setString(2, name);
		 ps.setDouble(3, salaryl);
		 
		 //Execute query
		 int rows=ps.executeUpdate();
		 
		 if(rows>0) {
			 System.out.println("Employeee Inserted Successfully");
		 }else {
			 System.out.println("Insertion Failed");
		 }
		 
		 //close Resources
		 ps.close();
		 con.close();
		 sc.close();
		 
	 }
	 catch (Exception e){
		 System.out.println(e);
		 
	 }
 }
}
