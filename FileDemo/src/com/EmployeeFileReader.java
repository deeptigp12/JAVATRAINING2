package com;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class EmployeeFileReader {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Ask user for filename
            System.out.print("Enter the employee file name (with extension): ");
            String fileName = sc.nextLine();

            File file = new File(fileName);

            if (!file.exists()) {
                System.out.println("No employee records found! File does not exist: " + file.getAbsolutePath());
                return;
            }

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;

                System.out.println("---- Employee Records ----");
                System.out.printf("%-5s %-15s %-5s %-10s %-15s%n", "ID", "Name", "Age", "Salary", "Designation");
                System.out.println("-------------------------------------------------------------");

                while ((line = br.readLine()) != null) {
                    // Each line is: id,name,age,salary,designation
                    String[] parts = line.split(",");
                    if (parts.length == 5) {
                        System.out.printf("%-5s %-15s %-5s %-10s %-15s%n",
                                parts[0], parts[1], parts[2], parts[3], parts[4]);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
