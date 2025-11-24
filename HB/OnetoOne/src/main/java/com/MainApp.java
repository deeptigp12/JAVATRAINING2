package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Driver.class)
                .addAnnotatedClass(License.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Scanner sc = new Scanner(System.in);

        try {
            session.beginTransaction();

            System.out.print("Enter Driver Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Driver Age: ");
            int age = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter License Number: ");
            String licenseNumber = sc.nextLine();

            System.out.print("Enter License Issue Date (YYYY-MM-DD): ");
            String issueDate = sc.nextLine();

            System.out.print("Enter License Expiry Date (YYYY-MM-DD): ");
            String expiryDate = sc.nextLine();

            // Create License
            License license = new License();
            license.setLicenseNumber(licenseNumber);
            license.setIssueDate(issueDate);
            license.setExpiryDate(expiryDate);

            // Create Driver
            Driver driver = new Driver();
            driver.setName(name);
            driver.setAge(age);
            driver.setLicense(license);

            // Save
            session.save(driver);

            session.getTransaction().commit();
            System.out.println("✅ Driver & License saved successfully!");
        } finally {
            session.close();
            factory.close();
            sc.close();
        }
    }
}
