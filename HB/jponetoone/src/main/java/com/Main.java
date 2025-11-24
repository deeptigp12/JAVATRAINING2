package jpa2;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import jpa2.passport;  // Import from subpackage

public class main\\ {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Eclipselink_JPA");
        EntityManager em = emf.createEntityManager();
        
        em.getTransaction().begin();
        
        // Create Passenger and Passport using Lombok constructors
        passenger passenger = new passenger(null, "John Doe", null);
        passport passport = new passport(null, "ABC123456", passenger);
        
        // Set bidirectional reference
        passenger.setPassport(passport);
        
        // Persist (cascades to Passport)
        em.persist(passenger);
        
        em.getTransaction().commit();
        
        em.close();
        emf.close();
    }
}
