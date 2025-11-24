package com;

import javax.persistence.*;
import java.util.*;

class Emp1 {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");

    static void save() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        Employee e = new Employee();
        System.out.print("Enter Employee ID: ");
        e.setId(sc.nextInt());
        System.out.print("Enter Employee Name: ");
        e.setName(sc.next());
        System.out.print("Enter Employee Age: ");
        e.setAge(sc.nextInt());
        System.out.print("Enter Employee Salary: ");
        e.setSalary(sc.nextInt());
        System.out.print("Enter Employee Designation: ");
        e.setDesig(sc.next());

        tx.begin();
        em.persist(e); // INSERT operation
        tx.commit();
        System.out.println("Data inserted successfully!");
        em.close();
    }

    static void display() {
        EntityManager em = emf.createEntityManager();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        String jpql = "SELECT e FROM Employee e WHERE e.id = :id";
        TypedQuery<Employee> query = em.createQuery(jpql, Employee.class);
        query.setParameter("id", id);

        try {
            Employee e = query.getSingleResult();
            System.out.println("Employee Details:");
            System.out.println("ID: " + e.getId());
            System.out.println("Name: " + e.getName());
            System.out.println("Designation: " + e.getDesig());
        } catch (NoResultException ex) {
            System.out.println("Employee not found!");
        }

        em.close();
    }

    

    static void displayAll() {
        EntityManager em = emf.createEntityManager();

        String jpql = "SELECT e FROM Employee e";
        TypedQuery<Employee> query = em.createQuery(jpql, Employee.class);
        List<Employee> employees = query.getResultList();

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            System.out.println("All Employee Records:");
            for (Employee e : employees) {
                System.out.println("----------------------------");
                System.out.println("ID: " + e.getId());
                System.out.println("Name: " + e.getName());
                System.out.println("Age: " + e.getAge());
                System.out.println("Salary: " + e.getSalary());
                System.out.println("Designation: " + e.getDesig());
            }
        }

        em.close();
    }
    

    static void update() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new Salary: ");
        int newSalary = sc.nextInt();

        tx.begin();
        String jpql = "UPDATE Employee e SET e.salary = :salary WHERE e.id = :id";
        Query query = em.createQuery(jpql);
        query.setParameter("salary", newSalary);
        query.setParameter("id", id);
        int rows = query.executeUpdate();
        tx.commit();

        if (rows > 0) {
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Employee not found!");
        }

        em.close();
    }

    static void delete() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();

        tx.begin();
        String jpql = "DELETE FROM Employee e WHERE e.id = :id";
        Query query = em.createQuery(jpql);
        query.setParameter("id", id);
        int rows = query.executeUpdate();
        tx.commit();

        if (rows > 0) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }

        em.close();
    }

    static void closeEntityManagerFactory() {
        if (emf.isOpen()) {
            emf.close();
        }
    }
}


public class jpqldemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("------ MENU -----");
            System.out.println("1. CREATE EMPLOYEE");
            System.out.println("2. DISPLAY EMPLOYEE");
            System.out.println("3. DISPLAY ALL EMPLOYEES");
            System.out.println("4. UPDATE EMPLOYEE");
            System.out.println("5. DELETE EMPLOYEE");
            System.out.println("6. EXIT");
            System.out.print("\tEnter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                Emp1.save();
            } else if (choice == 2) {
                Emp1.display();
            } else if (choice == 3) {
                Emp1.displayAll();
            }else if (choice == 4) {
                Emp1.update();
            } else if (choice == 5) {
                Emp1.delete();
            } else if (choice == 6) {
                System.out.println("Exiting....!!!");
            } else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
        Emp.closeEntityManagerFactory();
    }
}

