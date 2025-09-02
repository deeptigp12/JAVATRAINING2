package crudproject;
import java.util.*;
import java.sql.*;
 
abstract class Emp {
    Scanner sc = new Scanner(System.in);
    int uid, age;
    String name;
    double salary;
    String desig;
 

    Emp(int uid, String name, int age) {
        	this.uid = uid;
        	this.name = name;
        	this.age = age;
    }
 
    void display() {
        	System.out.println(uid + " | " + name + " | " + age + " | " + salary + " | " + desig);
    }
    
//    abstract void raiseSalary();
//    abstract void Bonus();
}
 
class Clerk extends Emp {
	
	Clerk(int uid, String name, int age) {
			super(uid, name, age);
			salary = 25000;
			desig = "Clerk";
    }
//    void raiseSalary() { salary = salary + 5000; }
//    void Bonus() { salary = salary + bonus; }
}
 
class Tester extends Emp {
	
    Tester(int uid, String name, int age) {
    		super(uid, name, age);
    		salary = 40000;
        	desig = "Tester";
    }
//    void raiseSalary() { salary = salary + 5000; }
//    void Bonus() { salary = salary + bonus; }
}
 
class Developer extends Emp {
	
	   Developer(int uid, String name, int age) {
	    	super(uid, name, age);
	    	salary = 70000;
	    	desig = "Developer";
    }
//    void raiseSalary() { salary = salary + 5000; }
//    void Bonus() { salary = salary + bonus; }
//
}
 
class Manager extends Emp {
	
	   Manager(int uid, String name, int age) {
	    	super(uid, name, age);
	    	salary = 90000;
	    	desig = "Manager";
    }
//    void raiseSalary() { salary = salary + 5000; }
//    void Bonus() { salary = salary + bonus; }
}
 
public class crudapp {
    public static void main(String[] args) {
    	
    	 try (Scanner sc = new Scanner(System.in)) {
			Connection con = null;
			
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			   	System.out.println("Driver loaded....!");
			    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root", "root");
			    System.out.println("Connection Established....!");
			    int ch1;
    

				while(true) {
				
			    		System.out.println("\n=====CRUD MENU=====\n");
			    		System.out.println("1) Create Employee ");
			    		System.out.println("2) Display Employee ");
			    		System.out.println("3) Update Employee");
			    		System.out.println("4) Delete Employee ");
			    		System.out.println("5) Display Highest Paid Employee ");
			    		System.out.println("6) Exit ");
			        	System.out.print("Enter your choice: ");
			        	ch1 = sc.nextInt();
			        	
			        	if (ch1 == 1) {
			        		
			        			
			        			 System.out.print("Enter ID: ");
			                     int id = sc.nextInt();
			                     System.out.print("Enter Name: ");
			                     String name = sc.next();
			                     System.out.print("Enter Age: ");
			                     int age = sc.nextInt();
			                     System.out.println("Select Role: 1-Clerk  2-Developer  3-Tester  4-Manager");
			                     int role = sc.nextInt();
			                     Emp emp = null;
			                     
			                     switch(role) {
			                     
			                             case 1: emp = new Clerk(id,name,age); break;
			                         	 case 2: emp = new Developer(id,name,age); break;
			                         	 case 3: emp = new Tester(id,name,age); break;
			                         	 case 4: emp = new Manager(id,name,age); break;
			                         	 default : System.out.println("Invalid role"); continue;
			                
			                     }
			                     
			                    PreparedStatement insertStmt = con.prepareStatement("INSERT INTO Employee VALUES (?, ?, ?, ?, ?)");
			                    insertStmt.setInt(1, emp.uid);
			                    insertStmt.setString(2, emp.name);
			                    insertStmt.setInt(3, emp.age);
			                    insertStmt.setDouble(4, emp.salary);
			                    insertStmt.setString(5, emp.desig);
			                    
			                    
			                    int rows = insertStmt.executeUpdate();
			                    if (rows > 0) {
			                        System.out.println("Employee added successfully!");
			                    } else {
			                        System.out.println("Failed to add employee.");
			                    }	
			        	}
			        	
			        	else if (ch1 == 2) { 
			        		
			                Statement stmt = con.createStatement();
			                ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");
			                System.out.println("\nID | Name | Age | Designation | Salary");
			                System.out.println("---------------------------------------");
			                while (rs.next()) {
			                    System.out.println(rs.getInt(1) + " | " +
			                            rs.getString(2) + " | " +
			                            rs.getInt(3) + " | " +
			                            rs.getDouble(4) + " | " +
			                            rs.getString(5));
			                }
			            }
			        	
			        	else if (ch1 == 3) { 
			        		
			        		 	PreparedStatement updateStmt = con.prepareStatement("UPDATE Employee SET salary = ? WHERE eid = ?");
		                        System.out.print("Enter Employee ID to update salary: ");
		                        int updateId = sc.nextInt();
		                        System.out.print("Enter new salary: ");
		                        double newSalary = sc.nextDouble();

		                        updateStmt.setDouble(1, newSalary);
		                        updateStmt.setInt(2, updateId);

		                        int updatedRows = updateStmt.executeUpdate();
		                        if (updatedRows > 0) {
		                            System.out.println("Salary updated successfully!");
		                        } else {
		                            System.out.println("No employee found with that ID.");
		                        }
		                        updateStmt.close();
			            }
			        	
			        	else if(ch1 == 4) {
			        		
			        		PreparedStatement deleteStmt = con.prepareStatement("DELETE FROM Employee WHERE eid = ?");
	                        System.out.print("Enter Employee ID to delete: ");
	                        int deleteId = sc.nextInt();
	                        System.out.print("Do you really want to delete? (Y/N): ");
	                        String confirm = sc.next();

	                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("YES")) {
	                            deleteStmt.setInt(1, deleteId);
	                            int deletedRows = deleteStmt.executeUpdate();
	                            if (deletedRows > 0) {
	                                System.out.println("Data deleted successfully!");
	                            } else {
	                                System.out.println("No employee found with that ID.");
	                            }
	                        } else {
	                            System.out.println("Delete cancelled.");
	                        }
	                        deleteStmt.close();
			        	}
			        	
			        	else if(ch1 == 5) {
			        		
			        		PreparedStatement stmt = con.prepareStatement("SELECT * FROM Employee  WHERE salary = (SELECT MAX(salary) FROM Employee)");
	                        ResultSet rs = stmt.executeQuery();

	                        if (rs.next()) {
	                            System.out.println("\nEmployee with highest salary:\n");
	                            System.out.println("ID: " + rs.getInt("eid"));
	                            System.out.println("Name: " + rs.getString("name"));
	                            System.out.println("Age: " + rs.getInt("age"));
	                            System.out.println("Salary: " + rs.getDouble("salary"));
	                            System.out.println("Designation: " + rs.getString("designation"));
	                        } else {
	                            System.out.println("No employees found.");
	                        }
			        	}
			         
			        	if (ch1 == 6) {
			                System.out.println("Thank you.....!");
			                System.exit(0);
			            }
			       
				    }
 
			}
			catch(Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		 }
    }
	}

 

