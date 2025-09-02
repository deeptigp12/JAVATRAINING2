package com;
import java.util.*;

public class Exception {

	public static void main(String[] args) {
		A();
	}
	
	static void A() {
		B();
		System.out.println("hi A");
	}
	
	static void B() {
		C();
		System.out.println("hi B");
	}
	
	static void C() {
		System.out.println("hi C");
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a value:");
			int a = sc.nextInt();
			System.out.println("Enter b value:");
			int b = sc.nextInt();
			int c = a / b;
			System.out.println("Result: " + c);
		}
		catch(InputMismatchException ie) {
			System.out.println("Please enter valid input - number");
		}
		
//		catch(ArithmeticException e) {
//			System.out.println("Cannot divide by 0");
//		}
//		
		finally {
			System.out.println("I will always execute!");
		}
	}
}
