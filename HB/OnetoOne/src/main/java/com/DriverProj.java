package com;

import java.util.*;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

class DriverOps {

    // ✅ CREATE1
    static void save() {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        Driver d = new Driver();
        License l = new License();

        System.out.print("Enter Driver Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Driver Age: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter License Number: ");
        String licenseNo = sc.nextLine();
        System.out.print("Enter License Issue Date (YYYY-MM-DD): ");
        String issueDate = sc.nextLine();
        System.out.print("Enter License Expiry Date (YYYY-MM-DD): ");
        String expiryDate = sc.nextLine();

        d.setName(name);
        d.setAge(age);

        l.setLicenseNumber(licenseNo);
        l.setIssueDate(issueDate);
        l.setExpiryDate(expiryDate);

        d.setLicense(l);

        session.save(d);
        tx.commit();
        System.out.println("✅ Driver & License inserted successfully!");

        session.close();
        factory.close();
    }

    // ✅ DISPLAY
    static void display() {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        List<Driver> drivers = session.createQuery("from Driver", Driver.class).list();

        if (drivers.isEmpty()) {
            System.out.println("⚠️ No drivers found!");
        } else {
            System.out.println("\n--- ALL DRIVERS ---");
            for (Driver d : drivers) {
                System.out.println("ID: " + d.getId() +
                        ", Name: " + d.getName() +
                        ", Age: " + d.getAge() +
                        ", License#: " + d.getLicense().getLicenseNumber() +
                        ", Expiry: " + d.getLicense().getExpiryDate());
            }
        }

        session.close();
        factory.close();
    }

    // ✅ UPDATE
    static void update() {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Driver ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Driver d = session.get(Driver.class, id);
        if (d != null) {
            System.out.println("Current Name: " + d.getName());
            System.out.print("Enter new Name: ");
            String newName = sc.nextLine();
            d.setName(newName);

            System.out.println("Current Age: " + d.getAge());
            System.out.print("Enter new Age: ");
            int newAge = sc.nextInt();
            d.setAge(newAge);

            session.update(d);
            tx.commit();
            System.out.println("✅ Driver updated!");
        } else {
            System.out.println("❌ Driver not found!");
        }

        session.close();
        factory.close();
    }

    // ✅ DELETE
    static void delete() {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Driver ID to delete: ");
        int id = sc.nextInt();

        Driver d = session.get(Driver.class, id);
        if (d != null) {
            session.delete(d);
            tx.commit();
            System.out.println("✅ Driver & License deleted successfully!");
        } else {
            System.out.println("❌ Driver not found!");
        }

        session.close();
        factory.close();
    }
}

public class DriverProj {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n------ DRIVER - LICENSE MENU -----");
            System.out.println("1. CREATE DRIVER");
            System.out.println("2. DISPLAY DRIVER");
            System.out.println("3. UPDATE DRIVER");
            System.out.println("4. DELETE DRIVER");
            System.out.println("5. EXIT");
            System.out.print("\tEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                DriverOps.save();
            }
            if (choice == 2) {
                DriverOps.display();
            }
            if (choice == 3) {
                DriverOps.update();
            }
            if (choice == 4) {
                DriverOps.delete();
            }
            if (choice == 5) {
                System.out.println("Exiting....!!!");
            }

        } while (choice != 5);

        sc.close();
    }
}
