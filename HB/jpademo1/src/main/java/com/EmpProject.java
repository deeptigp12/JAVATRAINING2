package com;

import javax.persistence.*;
import java.util.Scanner;

class Emp {
    // Create EntityManagerFactory once to be used in all methods
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");

    static void save() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction(); // Start transaction management
        Employee e = new Employee();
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

        tx.begin(); // Start transaction
        em.persist(e); // Persist entity (like session.save)
        tx.commit(); // Commit transaction
        System.out.println("Data inserted ....!");

        em.close();
    }

    static void delete() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();

        Employee e = em.find(Employee.class, id);
        if (e != null) {
            tx.begin();
            em.remove(e); // Remove entity (like session.delete)
            tx.commit();
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }
        em.close();
    }

    static void update() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();

        Employee e = em.find(Employee.class, id);
        if (e != null) {
            System.out.println("Current Salary: " + e.getSalary());
            System.out.print("Enter new Salary: ");
            int newSalary = sc.nextInt();

            tx.begin();
            e.setSalary(newSalary); // Update entity field
            em.merge(e); // Merge changes into persistence context
            tx.commit();

            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Employee not found!");
        }
        em.close();
    }

    static void display() {
        EntityManager em = emf.createEntityManager();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee e = em.find(Employee.class, id);
        if (e != null) {
            System.out.println("Employee Details:");
            System.out.println("ID: " + e.getId());
            System.out.println("Name: " + e.getName());
            System.out.println("Age: " + e.getAge());
            System.out.println("Salary: " + e.getSalary());
            System.out.println("Designation: " + e.getDesig());
        } else {
            System.out.println("Employee not found!");
        }
        em.close();
    }

    // Optional: close the factory when app is shutting down
    static void closeEntityManagerFactory() {
        if (emf.isOpen()) {
            emf.close();
        }
    }
}

public class EmpProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("------ MENU -----");
            System.out.println("1. CREATE EMPLOYEE");
            System.out.println("2. DISPLAY EMPLOYEE");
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

        } while (choice != 5);

        sc.close();
        Emp.closeEntityManagerFactory();
    }
}
