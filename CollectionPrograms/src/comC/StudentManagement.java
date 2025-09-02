//store search and update student data
package comC;

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int id;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }
}

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<Student>();

        while (true) {
            System.out.println("\n======== STUDENT MANAGEMENT SYSTEM =======");
            System.out.println("\t1. ADD STUDENT");
            System.out.println("\t2. SEARCH STUDENT BY ID");
            System.out.println("\t3. UPDATE STUDENT BY ID");
            System.out.println("\t4. EXIT");
            System.out.print("\tEnter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                System.out.print("Enter Name: ");
                String name = sc.next();
                System.out.print("Enter Marks: ");
                int marks = sc.nextInt();

                students.add(new Student(id, name, marks));
                System.out.println("✅ Student added successfully!");
            }

            else if (choice == 2) {
                System.out.print("Enter ID to search: ");
                int searchId = sc.nextInt();
                boolean found = false;

                for (Student s : students) {
                    if (s.id == searchId) {
                        System.out.println("🔎 Student Found: " + s);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("❌ Student not found.");
                }
            }

            else if (choice == 3) {
                System.out.print("Enter ID to update: ");
                int updateId = sc.nextInt();
                boolean updated = false;

                for (Student s : students) {
                    if (s.id == updateId) {
                        System.out.print("Enter new name: ");
                        String newName = sc.next();
                        System.out.print("Enter new marks: ");
                        int newMarks = sc.nextInt();

                        s.name = newName;
                        s.marks = newMarks;

                        System.out.println("✅ Student updated: " + s);
                        updated = true;
                        break;
                    }
                }

                if (!updated) {
                    System.out.println("❌ Student not found.");
                }
            }

            else if (choice == 4) {
                System.out.println("👋 Exiting... Goodbye!");
                break;
            }

            else {
                System.out.println("⚠️ Invalid choice! Please try again.");
            }
        }
    }
}
