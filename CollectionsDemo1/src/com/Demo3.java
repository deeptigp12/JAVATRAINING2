package com;
import java.util.*;

class Employee {
    int id;
    String name;
    int age;
    String designation;
    double salary;

    public Employee(int id, String name, int age, double salary, String designation) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.designation = designation;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " - " + name + " (" + designation + "), Salary: " + salary;
    }
}

public class Demo3 {
    public static void main(String[] args) {
        
        HashMap<Integer, Employee> empMap = new HashMap<>();

        empMap.put(101, new Employee(101, "Abi", 25, 45000, "Developer"));
        empMap.put(102, new Employee(102, "Ramesh", 28, 55000, "Tester"));
        empMap.put(103, new Employee(103, "Suresh", 30, 60000, "Manager"));
        
        System.out.println("EMPLOYEE WITH ID 102: "+ empMap.get(102));
        
        System.out.println("\nALL EMPLOYEES BEFORE REMOVING:");
        for (Integer empId : empMap.keySet()) {
            System.out.println(empMap.get(empId));
        }
        //empMap.remove(101);

        System.out.println("\nEmployee IDs: " + empMap.keySet());
        System.out.println("\nEmployee Details: " + empMap.values());
        
        empMap.remove(101);
        
        System.out.println("\nALL EMPLOYEES AFTER REMOVING:");
        for (Integer empId : empMap.keySet()) {
            System.out.println(empMap.get(empId));
        }
    }
}
