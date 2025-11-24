package com;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Arrays;

public class MainApp {

    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Department.class)
                .addAnnotatedClass(Employee1.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // -------- Department 1 --------
        Department dept1 = new Department();
        dept1.setDeptName("Finance Department");

//        Employee1 e1 = new Employee1(0, "Gowtham", 70000);
//        Employee1 e2 = new Employee1(0, "Deepti", 80000);
//        Employee1 e3 = new Employee1(0, "Karthik", 75000);
        
        Employee1 e1 = new Employee1(0, "Gowtham", 70000, dept1);
        Employee1 e2 = new Employee1(0, "Deepti", 80000, dept1);
        Employee1 e3 = new Employee1(0, "Karthik", 75000, dept1);

        dept1.setEmployees(Arrays.asList(e1, e2, e3));


        dept1.setEmployees(Arrays.asList(e1, e2, e3));

        // -------- Department 2 --------
        Department dept2 = new Department();
        dept2.setDeptName("IT Department");
//
//        Employee1 e4 = new Employee1(0, "Arun", 90000);
//        Employee1 e5 = new Employee1(0, "Bhavya", 85000);
        

        Employee1 e4 = new Employee1(0, "Arun", 90000,dept2);
        Employee1 e5 = new Employee1(0, "Bhavya", 85000,dept2);


        dept2.setEmployees(Arrays.asList(e4, e5));

        // -------- Department 3 --------
        Department dept3 = new Department();
        dept3.setDeptName("HR Department");
//
//        Employee1 e6 = new Employee1(0, "Chitra", 60000);
//        Employee1 e7 = new Employee1(0, "Deepak", 62000);
        

        Employee1 e6 = new Employee1(0, "Chitra", 60000,dept3);
        Employee1 e7 = new Employee1(0, "Deepak", 62000,dept3);

        dept3.setEmployees(Arrays.asList(e6, e7));

        // Save all departments (employees cascade)
        session.save(dept1);
        session.save(dept2);
        session.save(dept3);

        tx.commit();
        session.close();
        factory.close();

        System.out.println("✅ Multiple Departments and Employees inserted successfully!");
    }
}
