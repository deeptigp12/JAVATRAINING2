package com;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class EmployeeFile {

    private static final String FILE_PATH = "employee.txt"; // file in project folder

    public static void main(String[] args) {
        try {
            // Check if file exists, if not create it
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("File created: " + FILE_PATH);
                System.out.println("File location: " + file.getAbsolutePath());

            }

            try (
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                FileWriter fw = new FileWriter(file, true) // append mode
            ) {
                String choice;

                do {
                    System.out.println("Enter Employee Details:");

                    System.out.print("ID: ");
                    int id = Integer.parseInt(br.readLine());

                    System.out.print("Name: ");
                    String name = br.readLine();

                    System.out.print("Age: ");
                    int age = Integer.parseInt(br.readLine());

                    System.out.print("Salary: ");
                    double salary = Double.parseDouble(br.readLine());

                    System.out.print("Designation: ");
                    String designation = br.readLine();

                    // Write into file
                    fw.write(id + "," + name + "," + age + "," + salary + "," + designation + "\n");
                    fw.flush();

                    System.out.print("Do you want to add another employee? (yes/no): ");
                    choice = br.readLine();

                } while (choice.equalsIgnoreCase("yes"));

                System.out.println("Employee details stored in " + FILE_PATH);
            }

        } catch (IOException e) {
            System.out.println("Error while writing file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter correct numeric values for ID, Age, Salary.");
        }
    }
}
