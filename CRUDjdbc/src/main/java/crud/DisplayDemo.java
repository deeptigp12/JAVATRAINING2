package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.*;

public class DisplayDemo {
	public static void main(String[] args) {
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded....!");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root", "root");
			System.out.println("Connection Established....!");
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("Select * from Employee");
			
			while(rs.next()) {
				System.out.println(rs.getInt(1) + " :" + rs.getString(2)+ ":" + rs.getInt("salary"));
			}
			stmt.close();
			con.close();
			System.out.println("Data displayed successfully");				
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
	
}
