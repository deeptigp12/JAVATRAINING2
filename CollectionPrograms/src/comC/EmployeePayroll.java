//Employee Payroll – Highest & Lowest Salary

package comC;

import java.util.ArrayList;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Salary: " + salary;
    }
}

public class EmployeePayroll {

    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<Employee>();

        // Add sample employees
        employees.add(new Employee(101, "Arun", 45000));
        employees.add(new Employee(102, "Meena", 55000));
        employees.add(new Employee(103, "Ravi", 38000));
        employees.add(new Employee(104, "Priya", 60000));

        System.out.println("==== Employee Payroll ====");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // Assume first employee as both highest & lowest initially
        Employee highest = employees.get(0);
        Employee lowest = employees.get(0);

        // Traverse the list
        for (Employee e : employees) {
            if (e.salary > highest.salary) {
                highest = e;
            }
            if (e.salary < lowest.salary) {
                lowest = e;
            }
        }

        System.out.println("\n💰 Highest Salary: " + highest);
        System.out.println("💰 Lowest Salary: " + lowest);
    }
}
