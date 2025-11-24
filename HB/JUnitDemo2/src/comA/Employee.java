package comA;

// 🔹 Abstract Employee class
abstract class Emp {
    int uid, age;
    String name;
    double salary;
    String desig;

    Emp(int uid, String name, int age, double salary, String desig) {
        this.uid = uid;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.desig = desig;
    }

    public void display() {
        System.out.println("ID :" + uid);
        System.out.println("NAME :" + name);
        System.out.println("Age :" + age);
        System.out.println("Salary :" + salary);
        System.out.println("Designtion :" + desig);
    }

    public void raisesalary(double extrasalary) {
        double oldSalary = salary;
        salary = salary + extrasalary;
        System.out.println("The updated salary is: " + salary);
        double percentage = (extrasalary / oldSalary) * 100;
        System.out.println("Percentage of salary increased: " + percentage + "%");
    }
}

// 🔹 Clerk
class Clerk extends Emp {
    Clerk(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Clerk");
    }
}

// 🔹 Tester
class Tester extends Emp {
    Tester(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Tester");
    }
}

// 🔹 Developer
class Developer extends Emp {
    Developer(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Developer");
    }
}

// 🔹 Manager
class Manager extends Emp {
    Manager(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Manager");
    }
}

// 🔹 Demo Main Class
public class Employee {
    public static void main(String[] args) {
        Clerk c = new Clerk(1, "Alice", 25, 20000);
        Developer d = new Developer(2, "Bob", 30, 50000);
        Tester t = new Tester(3, "Charlie", 28, 30000);
        Manager m = new Manager(4, "David", 40, 70000);

        c.display();
        d.display();
        t.display();
        m.display();

        c.raisesalary(5000);
        d.raisesalary(10000);
    }
}
