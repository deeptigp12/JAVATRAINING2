package crud;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class InsertDemo {

	public static void main(String[] args) {
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded....!");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root", "root");
			System.out.println("Connection Established....!");
//			PreparedStatement stmt = con.prepareStatement("insert into Employee values(12,'Deepu',22, 2200000,'Dev')");
//			
		    Statement  stmt = con.createStatement();	
		    stmt.addBatch("insert into Employee values(12,'Deepu',22, 2200000,'Dev')");
		    stmt.addBatch("insert into Employee values(13,'Deepu',22, 2200000,'Dev')");
		    stmt.addBatch("insert into Employee values(14,'Deepu',22, 2200000,'Dev')");
		    stmt.addBatch("insert into Employee values(15,'Deepu',22, 2200000,'Dev')");
		    stmt.executeBatch();
			stmt.close();
			con.close();
			
			System.out.println("Data inserted successfully");				
		}
		catch(Exception e){
			System.out.println(e);
		}
	

	}

}
