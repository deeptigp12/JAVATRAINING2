package com;
 
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.*;
 
public class MainApp {
 
	public static void main(String[] args) {
	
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
 
}
 