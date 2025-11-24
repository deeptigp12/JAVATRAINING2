package comA;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class EmpTest {

    private Clerk clerk;
    private Developer developer;
    private Tester tester;
    private Manager manager;

    @BeforeAll
    static void beforeAll() {
        System.out.println("🏢 Employee Tests Starting...");
    }

    @BeforeEach
    void setUp() {
        clerk = new Clerk(1, "Alice", 25, 20000);
        developer = new Developer(2, "Bob", 30, 50000);
        tester = new Tester(3, "Charlie", 28, 30000);
        manager = new Manager(4, "David", 40, 70000);
    }

    @Test
    void testClerkCreation() {
        assertEquals("Clerk", clerk.desig);
        assertEquals("Alice", clerk.name);
        assertEquals(20000, clerk.salary);
    }

    @Test
    void testDeveloperRaiseSalary() {
        developer.raisesalary(5000);
        assertEquals(55000, developer.salary);
    }

    @Test
    void testTesterRaiseSalaryPercentage() {
        double oldSalary = tester.salary;
        tester.raisesalary(6000);
        double increasePercent = ((tester.salary - oldSalary) / oldSalary) * 100;
        assertEquals(20.0, increasePercent);
    }

    @Test
    void testManagerDetails() {
        assertEquals("Manager", manager.desig);
        assertEquals("David", manager.name);
        assertEquals(70000, manager.salary);
    }

    @Test
    void testMultipleRaises() {
        clerk.raisesalary(2000);
        clerk.raisesalary(3000);
        assertEquals(25000, clerk.salary);
    }

    @AfterEach
    void tearDown() {
        System.out.println("🔻 Test finished.");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("✅ All Employee Tests Completed.");
    }
}
