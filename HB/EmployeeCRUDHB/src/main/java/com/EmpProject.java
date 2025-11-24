package com;

import java.util.*;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

class Emp{
	
	static void save() {
		
		Configuration cfg= new Configuration(); cfg.configure("hibernate.cfg.xml");
		SessionFactory factory= cfg.buildSessionFactory();
		Session session = factory.openSession();
		Transaction tx= session.beginTransaction();
		Employee e= new Employee();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Employee ID: ");
	    int id = sc.nextInt();
	    System.out.print("Enter Employee Name: ");
	    String name = sc.next();
	    System.out.print("Enter Employee Age: ");
	    int age = sc.nextInt();
	    System.out.print("Enter Employee Salary: ");
	    int salary = sc.nextInt();
	    System.out.print("Enter Employee Designation: ");
	    String desig = sc.next();

	    e.setId(id);
	    e.setName(name);
	    e.setAge(age);
	    e.setSalary(salary);
	    e.setDesig(desig);

		session.save(e);
		tx.commit();
		System.out.println("Data inserted ....!");
	}
	
	static void delete() {
		
		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();

        Employee e = session.get(Employee.class, id);
        if (e != null) {
            session.delete(e);
            tx.commit();
            System.out.println("Employee deleted successfully!");
        } 
        else {
            System.out.println("Employee not found!");
        }

        session.close();
        factory.close();
        //sc.close();
	}
	
	static void update() {
		
		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();
    
        Employee e = session.get(Employee.class, id);
        if (e != null) {
        
            System.out.println("Current Salary: " + e.getSalary());
            System.out.print("Enter new Salary: ");
            int newSalary = sc.nextInt();
            e.setSalary(newSalary);

            session.update(e);
            tx.commit();
            
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Employee not found!");
        }

        session.close();
        factory.close();
        //sc.close();
		
	}
	
	static void display() {
		
		 Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
	        SessionFactory factory = cfg.buildSessionFactory();
	        Session session = factory.openSession();

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter Employee ID: ");
	        int id = sc.nextInt();

	        Employee e = session.get(Employee.class, id);
	        
	        if (e != null) {
	            System.out.println("Employee Details:");
	            System.out.println("ID: " + e.getId());
	            System.out.println("Name: " + e.getName());
	            System.out.println("Age: " + e.getAge());
	            System.out.println("Salary: " + e.getSalary());
	            System.out.println("Designation: " + e.getDesig());
	        } 
	        else {
	            System.out.println("Employee not found!");
	        }

	        session.close();
	        factory.close();
	        //sc.close();
		
	}
	
}

public class EmpProject {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int choice;
		
		do {
			System.out.println("------ MENU -----");
			System.out.println("1. CREATE EMPLOYEE");
			System.out.println("2. DISPLAY EMPLOYEES");
			System.out.println("3. UPDATE EMPLOYEE");
			System.out.println("4. DELETE EMPLOYEE");
			System.out.println("5. EXIT");
			System.out.print("\tEnter your choice: ");
			choice = sc.nextInt();
			
			if(choice == 1) {
				Emp.save();
			}
			
			if(choice == 2) {
				Emp.display();
			}
			
			if(choice == 3) {
				Emp.update();
			}

			if(choice == 4) {
				Emp.delete();
			}
			
			if(choice == 5) {
				System.out.println("Exiting....!!!");
			}

			
		}while(choice != 5);
			
		
		sc.close();
	}

}
