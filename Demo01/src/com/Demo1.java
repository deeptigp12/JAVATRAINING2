//package com;
//
//import java.util.InputMismatchException;
//import java.util.Scanner;
//
//class Emp {
//	Scanner sc = new Scanner(System.in);
//	int uid, age;
//	String uname;
//
//	Emp() {
//		uid = readInt("ENTER ID: ");
//		uname = readString("ENTER NAME: ");
//		age = readValidatedAge("ENTER AGE (18-65): ");
//	}
//
//	int readInt(String message) {
//		int value = -1;
//		while (true) {
//			try {
//				System.out.print(message);
//				value = sc.nextInt();
//				break;
//			} catch (InputMismatchException e) {
//				System.out.println("Invalid input. Please enter a number.");
//				sc.next(); // Clear the invalid input
//			}
//		}
//		return value;
//	}
//
//	int readValidatedAge(String message) {
//		int a;
//		while (true) {
//			a = readInt(message);
//			if (a >= 18 && a <= 65)
//				break;
//			else
//				System.out.println("Age must be between 18 and 65.");
//		}
//		return a;
//	}
//
//	String readString(String message) {
//		String str = "";
//		while (true) {
//			System.out.print(message);
//			str = sc.next();
//			if (!str.trim().isEmpty() && str.matches("[a-zA-Z]+")) {
//				break;
//			} else {
//				System.out.println("Invalid name. Please enter alphabetic characters only.");
//			}
//		}
//		return str;
//	}
//}
//
//class Clerk extends Emp {
//	String desig = "Clerk";
//	double salary = 20000;
//
//	void display() {
//		printDetails();
//	}
//
//	void raiseSalary() {
//		salary += 5000;
//		System.out.println("Salary raised for Clerk.");
//	}
//
//	void printDetails() {
//		System.out.println(uid + " : " + uname + " : " + age + " : " + salary + " : " + desig);
//	}
//}
//
//class Developer extends Emp {
//	String desig = "Developer";
//	double salary = 60000;
//
//	void display() {
//		printDetails();
//	}
//
//	void raiseSalary() {
//		salary += 15000;
//		System.out.println("Salary raised for Developer.");
//	}
//
//	void printDetails() {
//		System.out.println(uid + " : " + uname + " : " + age + " : " + salary + " : " + desig);
//	}
//}
//
//class Tester extends Emp {
//	String desig = "Tester";
//	double salary = 40000;
//
//	void display() {
//		printDetails();
//	}
//
//	void raiseSalary() {
//		salary += 15000;
//		System.out.println("Salary raised for Tester.");
//	}
//
//	void printDetails() {
//		System.out.println(uid + " : " + uname + " : " + age + " : " + salary + " : " + desig);
//	}
//}
//
//class Manager extends Emp {
//	String desig = "Manager";
//	double salary = 900000;
//
//	void display() {
//		printDetails();
//	}
//
//	void raiseSalary() {
//		salary += 45000;
//		System.out.println("Salary raised for Manager.");
//	}
//
//	void printDetails() {
//		System.out.println(uid + " : " + uname + " : " + age + " : " + salary + " : " + desig);
//	}
//}
//
//public class Demo1 {
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//
//		Clerk c = null;
//		Developer d = null;
//		Tester t = null;
//		Manager m = null;
//
//		int choice;
//
//		do {
//			System.out.println("\n======= MENU =======");
//			System.out.println("1. Create Employee");
//			System.out.println("2. Display Employee");
//			System.out.println("3. Raise Salary");
//			System.out.println("4. Exit");
//			System.out.println("====================");
//			System.out.print("Enter your choice: ");
//			choice = safeReadInt(sc);
//
//			switch (choice) {
//			case 1:
//				int type;
//				do {
//					System.out.println("\n--- Create ---");
//					System.out.println("1. Clerk\n2. Developer\n3. Tester\n4. Manager\n5. Back");
//					System.out.print("Enter employee type: ");
//					type = safeReadInt(sc);
//					switch (type) {
//					case 1:
//						c = new Clerk();
//						break;
//					case 2:
//						d = new Developer();
//						break;
//					case 3:
//						t = new Tester();
//						break;
//					case 4:
//						m = new Manager();
//						break;
//					}
//				} while (type != 5);
//				break;
//
//			case 2:
//				int showType;
//				do {
//					System.out.println("\n--- Display ---");
//					System.out.println("1. Clerk\n2. Developer\n3. Tester\n4. Manager\n5. Back");
//					System.out.print("Enter employee type: ");
//					showType = safeReadInt(sc);
//					switch (showType) {
//					case 1:
//						if (c != null)
//							c.display();
//						else
//							System.out.println("Clerk not created yet.");
//						break;
//					case 2:
//						if (d != null)
//							d.display();
//						else
//							System.out.println("Developer not created yet.");
//						break;
//					case 3:
//						if (t != null)
//							t.display();
//						else
//							System.out.println("Tester not created yet.");
//						break;
//					case 4:
//						if (m != null)
//							m.display();
//						else
//							System.out.println("Manager not created yet.");
//						break;
//					}
//				} while (showType != 5);
//				break;
//
//			case 3:
//				int raiseType;
//				do {
//					System.out.println("\n--- Raise Salary ---");
//					System.out.println("1. Clerk\n2. Developer\n3. Tester\n4. Manager\n5. Back");
//					System.out.print("Enter employee type: ");
//					raiseType = safeReadInt(sc);
//					switch (raiseType) {
//					case 1:
//						if (c != null)
//							c.raiseSalary();
//						else
//							System.out.println("Clerk not created yet.");
//						break;
//					case 2:
//						if (d != null)
//							d.raiseSalary();
//						else
//							System.out.println("Developer not created yet.");
//						break;
//					case 3:
//						if (t != null)
//							t.raiseSalary();
//						else
//							System.out.println("Tester not created yet.");
//						break;
//					case 4:
//						if (m != null)
//							m.raiseSalary();
//						else
//							System.out.println("Manager not created yet.");
//						break;
//					}
//				} while (raiseType != 5);
//				break;
//
//			case 4:
//				System.out.println("Thank you. Exiting...");
//				break;
//
//			default:
//				System.out.println("Invalid choice. Try again.");
//
//			}
//
//		} while (choice != 4);
//
//		sc.close();
//	}
//
//	static int safeReadInt(Scanner sc) {
//		while (true) {
//			try {
//				return sc.nextInt();
//			} catch (InputMismatchException e) {
//				System.out.print("Invalid input. Please enter a number: ");
//				sc.next(); // Clear invalid
//			}
//		}
//	}
//}
