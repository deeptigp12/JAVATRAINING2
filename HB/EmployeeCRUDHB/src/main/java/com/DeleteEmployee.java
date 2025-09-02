package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

public class DeleteEmployee {
	
    public static void main(String[] args) {
    	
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
        sc.close();
    }
}
