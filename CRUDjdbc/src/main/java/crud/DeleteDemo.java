package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteDemo {
	
	public static void main(String[] args) {
		

		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded....!");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root", "root");
			System.out.println("Connection Established....!");
			PreparedStatement stmt = con.prepareStatement("delete from employee where eid = ?");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter id to delete");
			int id = sc.nextInt();
			System.out.println("Do u want to really delete? (Y/N)");
			String ch = sc.next();
			
			if(ch.equalsIgnoreCase("yes") || ch.equalsIgnoreCase("y")) {
				stmt.setInt(1, id);
				stmt.execute();
				System.out.println("Data deleted successfully");
			}
			
			else {
				System.out.println("Data not deleted!");
			}
					
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
