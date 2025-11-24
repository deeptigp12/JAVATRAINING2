package com;

import lombok.Data;
import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "myemp")
@Data
class Employee11 {
    @Id
    private int id;
    private String name;
    private int age;
    private int salary;
    private String desig;
}

public class JPQLQueryDemo {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();

        System.out.println("------ JPQL QUERIES ------");

        // 1. Select all employees
        List<Employee11> all = em.createQuery("SELECT e FROM Employee11 e", Employee11.class).getResultList();
        System.out.println("All Employees:");
        all.forEach(e -> System.out.println(e.getId() + " - " + e.getName()));

        // 2. Select employee by ID
        List<Employee11> result = em.createQuery("SELECT e FROM Employee11 e WHERE e.id = :id", Employee11.class)
        	    .setParameter("id", 100).getResultList();

        	if (!result.isEmpty()) {
        	    Employee11 byId = result.get(0);
        	    System.out.println("Employee with ID 101: " + byId.getName());
        	} else {
        	    System.out.println("No employee found with ID 101.");
        	}


        // 3. Select employees by designation
        List<Employee11> devs = em.createQuery("SELECT e FROM Employee11 e WHERE e.desig = :d", Employee11.class)
                .setParameter("d", "dev").getResultList();
        System.out.println("Developers:");
        devs.forEach(e -> System.out.println(e.getName()));

        // 4. Employees with salary > 50000
        List<Employee11> highSalary = em.createQuery("SELECT e FROM Employee11 e WHERE e.salary > :s", Employee11.class)
                .setParameter("s", 50000).getResultList();
        System.out.println("Salary > 50000:");
        highSalary.forEach(e -> System.out.println(e.getName() + " - " + e.getSalary()));

        // 5. Employees between age 25 and 35
        List<Employee11> ageRange = em.createQuery("SELECT e FROM Employee11 e WHERE e.age BETWEEN :min AND :max", Employee11.class)
                .setParameter("min", 25).setParameter("max", 35).getResultList();
        System.out.println("Age between 25 and 35:");
        ageRange.forEach(e -> System.out.println(e.getName() + " - " + e.getAge()));

        // 6. Sort employees by salary descending
        List<Employee11> sorted = em.createQuery("SELECT e FROM Employee11 e ORDER BY e.salary DESC", Employee11.class).getResultList();
        System.out.println("Employees sorted by salary:");
        sorted.forEach(e -> System.out.println(e.getName() + " - " + e.getSalary()));

        // 7. Count total employees
        Long count = em.createQuery("SELECT COUNT(e) FROM Employee11 e", Long.class).getSingleResult();
        System.out.println("Total Employees: " + count);

        // 8. Select only employee names
        List<String> names = em.createQuery("SELECT e.name FROM Employee11 e", String.class).getResultList();
        System.out.println("Employee Names:");
        names.forEach(System.out::println);

        // 9. Update salary of employee with ID 101
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        int updated = em.createQuery("UPDATE Employee11 e SET e.salary = :s WHERE e.id = :id")
                .setParameter("s", 75000)
                .setParameter("id", 100)
                .executeUpdate();
        tx.commit();
        System.out.println("Updated salary for ID 100: " + updated + " row(s)");

        // 10. Delete employee with ID 105
        tx.begin();
        int deleted = em.createQuery("DELETE FROM Employee11 e WHERE e.id = :id")
                .setParameter("id", 105)
                .executeUpdate();
        tx.commit();
        System.out.println("Deleted employee with ID 105: " + deleted + " row(s)");

        em.close();
        emf.close();
    }
}
