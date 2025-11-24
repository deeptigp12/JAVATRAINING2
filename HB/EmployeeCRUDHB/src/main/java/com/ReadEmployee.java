package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

public class ReadEmployee {
    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee e = session.get(Employee.class, id);
//        
//        Employee e = session.load(Employee.class, id);
//        System.out.println("Proxy object class: " + e.getClass().getName());
        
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
        sc.close();
    }
}
