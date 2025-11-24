package com;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.*;

public class MainApp {

    public static void createPerson(SessionFactory factory) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        Scanner sc = new Scanner(System.in);

        Person p = new Person();
        Passport pass = new Passport();

        System.out.print("Enter Person Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Person Age: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Passport Number: ");
        String passportNo = sc.nextLine();
        System.out.print("Enter Nationality: ");
        String nationality = sc.nextLine();

        pass.setPassportNumber(passportNo);
        pass.setNationality(nationality);

        p.setName(name);
        p.setAge(age);
        p.setPassport(pass);

        session.save(p);
        tx.commit();
        session.close();

        System.out.println("✅ Person & Passport saved successfully!");
    }

    public static void displayAll(SessionFactory factory) {
        Session session = factory.openSession();

        List<Person> persons = session.createQuery("from Person", Person.class).list();

        if (persons.isEmpty()) {
            System.out.println("No records found!");
        } else {
            for (Person p : persons) {
                System.out.println("\n--- Person Details ---");
                System.out.println("ID: " + p.getId());
                System.out.println("Name: " + p.getName());
                System.out.println("Age: " + p.getAge());

                Passport pass = p.getPassport();
                System.out.println("--- Passport Details ---");
                System.out.println("Passport No: " + pass.getPassportNumber());
                System.out.println("Nationality: " + pass.getNationality());
            }
        }

        session.close();
       
    }

    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Person.class)
                .addAnnotatedClass(Passport.class)
                .buildSessionFactory();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n------ PERSON - PASSPORT MENU -----");
            System.out.println("1. CREATE PERSON");
            System.out.println("2. DISPLAY ALL");
            System.out.println("3. EXIT");
            System.out.print("\tEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                createPerson(factory);
            }
            if (choice == 2) {
                displayAll(factory);
            }
            if (choice == 3) {
                System.out.println("Exiting....!!!");
            }

        } while (choice != 3);

        sc.close();
        factory.close();
    }
}
