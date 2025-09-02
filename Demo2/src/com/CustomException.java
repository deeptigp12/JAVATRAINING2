package com;
import java.util.Scanner;


class A{
	Scanner sc = new Scanner(System.in);
	void display() throws InvalidAgeException {
		System.out.println("Enter Age:");
		int age = sc.nextInt();
		
		if(age < 18 ) {
			throw new InvalidAgeException("Age must be greater than 18");
		}
		
		if(age > 60) {
			throw new InvalidAgeException("Age must be lesser than 60");
			
		}
		
		else {
			System.out.println("Age is okay");
		}
		
	}
}


//
//class MinAgeException extends RuntimeException{
//	MinAgeException(String msg){
//		super(msg);
//	}
//	
//}
//
//class MaxAgeException extends RuntimeException{
//	MaxAgeException(String msg){
//		super(msg);
//	}
//	
//}

class InvalidAgeException extends Exception{
	InvalidAgeException(String msg){
		super(msg);
	}
	
}


public class CustomException {

	public static void main(String[] args) {
		
		A a = new A();
		try {
			a.display();
		}
		catch(InvalidAgeException ae){
			System.out.println(ae.getMessage());
		}

	}

}
