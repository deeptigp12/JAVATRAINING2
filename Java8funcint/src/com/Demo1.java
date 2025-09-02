package com;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    private int id;
    private String name;
    private int age;
    private double salary;
    private String designation;

    // Constructor
    public Employee(int id, String name, int age, double salary, String designation) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.designation = designation;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getSalary() { return salary; }
    public String getDesignation() { return designation; }

    // toString for display
    @Override
    public String toString() {
        return id + " - " + name + " - " + age + " - " + salary + " - " + designation;
    }
}
public class Demo1 {

	public static void main(String[] args) {
		
		List<Employee> employees = Arrays.asList(
	            new Employee(101, "Ravi", 28, 50000, "Developer"),
	            new Employee(102, "Meena", 32, 65000, "Manager"),
	            new Employee(103, "Arun", 25, 40000, "Tester"),
	            new Employee(104, "Priya", 29, 55000, "Developer"),
	            new Employee(105, "Kiran", 35, 70000, "Architect")
	        );

	        System.out.println("---- All Employees ----");
	        employees.stream().forEach(System.out::println);
	        
	        
	        System.out.println("\n---- Average Age ----");
	        double avgAge = employees.stream()
	                                 .mapToInt(Employee::getAge)
	                                 .average()
	                                 .orElse(0.0);
	        System.out.println(avgAge);
	        
	        System.out.println("\n---- Top 3 Highest Paid Employees ----");
	        employees.stream()
	                 .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
	                 .limit(3)
	                 .forEach(System.out::println);

	        System.out.println("\n---- Count of Employees by Designation ----");
	        Map<String, Long> countByDesignation = employees.stream()
	                .collect(Collectors.groupingBy(Employee::getDesignation, Collectors.counting()));
	        System.out.println(countByDesignation);

	        System.out.println("\n---- Partition Employees by Salary > 55,000 ----");
	        Map<Boolean, List<Employee>> partitioned = employees.stream()
	                .collect(Collectors.partitioningBy(emp -> emp.getSalary() > 55000));
	        System.out.println(partitioned);

	        System.out.println("\n---- Total Salary using reduce ----");
	        double totalSalary = employees.stream()
	                .map(Employee::getSalary)
	                .reduce(0.0, (a, b) -> a + b);
	        System.out.println(totalSalary);
//	    
//	}
//
	}
}
