package com;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.*;

public class MainApp {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = null;

        while (true) {
            System.out.println("\n------ PERSON - PASSPORT MENU (Bidirectional) -----");
            System.out.println("1. CREATE PERSON");
            System.out.println("2. DISPLAY ALL");
            System.out.println("3. EXIT");
            System.out.print("\tEnter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    createPerson(session);
                    break;
                case 2:
                    displayAll(session);
                    break;
                case 3:
                    session.close();
                    factory.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void createPerson(Session session) {
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Person Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Person Age: ");
        int age = sc.nextInt(); sc.nextLine();

        System.out.print("Enter Passport Number: ");
        String passportNum = sc.nextLine();
        System.out.print("Enter Nationality: ");
        String nationality = sc.nextLine();

        Passport pass = new Passport();
        pass.setPassportNumber(passportNum);
        pass.setNationality(nationality);

        Person p = new Person();
        p.setName(name);
        p.setAge(age);
        p.setPassport(pass);

        pass.setPerson(p); // maintain bidirectional link

        session.save(p); // cascade will save passport automatically

        tx.commit();
        System.out.println("✅ Person and Passport saved successfully!");
    }

    private static void displayAll(Session session) {
        List<Person> persons = session.createQuery("from Person", Person.class).list();
        System.out.println("\n--- All Persons with Passport ---");
        for (Person p : persons) {
            System.out.println("Person ID: " + p.getId() +
                    ", Name: " + p.getName() +
                    ", Age: " + p.getAge() +
                    ", PassportID: " + (p.getPassport() != null ? p.getPassport().getId() : "N/A") +
                    ", PassportNo: " + (p.getPassport() != null ? p.getPassport().getPassportNumber() : "N/A") +
                    ", Nationality: " + (p.getPassport() != null ? p.getPassport().getNationality() : "N/A"));
        }
    }
}
