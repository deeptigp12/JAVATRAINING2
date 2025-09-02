package com;

import java.io.FileReader;
import java.io.IOException;

public class FileDemo1 {

    public static void main(String[] args) {
        FileReader fr = null;
        try {
            // Open the file "input.txt" (make sure it's in the project folder)
            fr = new FileReader("input.txt");

            int ch;
            System.out.println("Contents of input.txt:\n");

            // Read character by character
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }

        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        } finally {
            try {
                if (fr != null) {
                    fr.close(); // close FileReader
                }
            } catch (IOException e) {
                System.out.println("Error while closing file: " + e.getMessage());
            }
        }
    }
}
