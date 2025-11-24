package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Flight.class)
                .addAnnotatedClass(Passenger.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Scanner sc = new Scanner(System.in);

        try {
            session.beginTransaction();

            // ✅ Input Flight
            System.out.print("Enter Flight Number: ");
            String flightNumber = sc.nextLine();

            System.out.print("Enter Destination: ");
            String destination = sc.nextLine();

            Flight flight = new Flight();
            flight.setFlightNumber(flightNumber);
            flight.setDestination(destination);

            // ✅ Input Passengers
            System.out.print("Enter number of passengers: ");
            int count = sc.nextInt();
            sc.nextLine(); // consume newline

            for (int i = 1; i <= count; i++) {
                System.out.print("Enter Passenger " + i + " Name: ");
                String name = sc.nextLine();

                Passenger p = new Passenger();
                p.setName(name);

                flight.addPassenger(p);
            }

            // ✅ Save Flight (with passengers)
            session.save(flight);

            session.getTransaction().commit();
            System.out.println("\n✅ Flight & Passengers saved successfully!");

            // ✅ Display Flight and Passengers
            session = factory.openSession();
            Flight savedFlight = session.get(Flight.class, flight.getId());

            if (savedFlight != null) {
                System.out.println("\n--- Flight Details ---");
                System.out.println("Flight ID: " + savedFlight.getId());
                System.out.println("Flight Number: " + savedFlight.getFlightNumber());
                System.out.println("Destination: " + savedFlight.getDestination());

                System.out.println("\n--- Passenger List ---");
                for (Passenger p : savedFlight.getPassengers()) {
                    System.out.println("Passenger ID: " + p.getId() + " | Name: " + p.getName());
                }
            }

        } finally {
            session.close();
            factory.close();
            sc.close();
        }
    }
}
