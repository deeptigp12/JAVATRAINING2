package com;

import java.util.*;
import java.util.stream.Collectors;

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
        System.out.println("Designation :" + desig);
        System.out.println("---------------------------");
    }

    abstract void leavesleft();
    abstract void raisesalary();
}

class Clerk extends Emp {
    Clerk(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Clerk");
    }

    void raisesalary() {
        salary += 2000; // fixed increment
        System.out.println("Clerk Salary Updated: " + salary);
    }

    void leavesleft() {
        System.out.println("Leaves left: 4");
    }
}

class Tester extends Emp {
    Tester(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Tester");
    }

    void raisesalary() {
        salary += 3000;
        System.out.println("Tester Salary Updated: " + salary);
    }

    void leavesleft() {
        System.out.println("Leaves left: 4");
    }
}

class Developer extends Emp {
    Developer(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Developer");
    }

    void raisesalary() {
        salary += 5000;
        System.out.println("Developer Salary Updated: " + salary);
    }

    void leavesleft() {
        System.out.println("Leaves left: 4");
    }
}

class Manager extends Emp {
    Manager(int uid, String name, int age, double salary) {
        super(uid, name, age, salary, "Manager");
    }

    void raisesalary() {
        salary += 8000;
        System.out.println("Manager Salary Updated: " + salary);
    }

    void leavesleft() {
        System.out.println("Leaves left: 4");
    }
}

public class Project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Emp> al = new ArrayList<>();
        al.add(new Clerk(1, "Arun", 25, 25000));
        al.add(new Developer(2, "Bhavya", 30, 55000));
        al.add(new Tester(3, "Chitra", 28, 40000));
        al.add(new Manager(4, "Deepak", 35, 75000));
        al.add(new Developer(5, "Anil", 26, 60000));
        al.add(new Clerk(6, "Divya", 24, 24000));
        al.add(new Clerk(7, "Kiran", 29, 26000));
        al.add(new Tester(9, "Meena", 27, 39000));
        al.add(new Developer(10, "Rahul", 32, 58000));
        al.add(new Developer(12, "Vikram", 34, 61000));
        al.add(new Manager(13, "Priya", 40, 80000));
        al.add(new Manager(14, "Suresh", 38, 77000));

        int ch1;
        do {
            System.out.println("\n1 ) Display ");
            System.out.println("2 ) Raise Salary ");
            System.out.println("3 ) Leaves left ");
            System.out.println("4 ) Delete");
            System.out.println("5 ) Java 8 Features");
            System.out.println("6 ) Exit ");
            ch1 = sc.nextInt();

            if (ch1 == 1) {
                al.forEach(Emp::display);
            }
            else if (ch1 == 2) {
                al.forEach(Emp::raisesalary);
            }
            else if (ch1 == 3) {
                al.forEach(Emp::leavesleft);
            }
            else if (ch1 == 4) {
                System.out.println("Enter ID to delete:");
                int id = sc.nextInt();
                al.removeIf(e -> e.uid == id);
                System.out.println("Employee removed if ID matched.");
            }
            
            else if (ch1 == 5) {
                int ch3;
                do {
                    System.out.println("   1 ) Sort by Name");
                    System.out.println("   2 ) Sort by Designation");
                    System.out.println("   3 ) Highest Salary (Overall)");
                    System.out.println("   4 ) Highest Salary in Each Department");
                    System.out.println("   5 ) Youngest Employee");
                    System.out.println("   6 ) Group by Designation");
                    System.out.println("   7 ) Exit");
                    ch3 = sc.nextInt();

                    if (ch3 == 1) {
                        al.stream()
                          .sorted(Comparator.comparing(e -> e.name))
                          .forEach(Emp::display);
                    } 
                    else if (ch3 == 2) {
                        al.stream()
                          .sorted(Comparator.comparing(e -> e.desig))
                          .forEach(Emp::display);
                    } 
                    else if (ch3 == 3) {
                        al.stream()
                          .max(Comparator.comparingDouble(e -> e.salary))
                          .ifPresent(e -> { 
                              System.out.println("Highest Paid Employee:"); 
                              e.display(); 
                          });
                    } 
                    else if (ch3 == 4) {
                        al.stream()
                          .collect(Collectors.groupingBy(e -> e.desig,
                                   Collectors.collectingAndThen(
                                       Collectors.maxBy(Comparator.comparingDouble(e -> e.salary)),
                                       Optional::get)))
                          .forEach((desig, emp) ->
                              System.out.println("Highest in " + desig + ": " + emp.name + " - " + emp.salary));
                    } 
                    else if (ch3 == 5) {
                        al.stream()
                          .min(Comparator.comparingInt(e -> e.age))
                          .ifPresent(e -> { 
                              System.out.println("Youngest Employee:"); 
                              e.display(); 
                          });
                    } 
                    else if (ch3 == 6) {
                        al.stream()
                          .collect(Collectors.groupingBy(e -> e.desig))
                          .forEach((desig, list) -> { 
                              System.out.println("Employees in " + desig + ":");
                              list.forEach(emp ->
                                  System.out.println(emp.name + " (Age: " + emp.age + ", Salary: " + emp.salary + ")"));
                          });
                    }

                } while (ch3 != 7);
            }

            else if (ch1 == 6) {
                System.out.println("Thank you.....!");
                System.exit(0);
            }

        } while (ch1 != 6);
    }
}
