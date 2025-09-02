package com;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

class B{
	
	void display() throws InvalidException, IOException,ClassNotFoundException, SQLException
	{
		for(int i=0;i<=20;i++) {
			System.out.println("I :"+i);
			if(i==19) throw new InvalidException("Invalid age ");		// raise exp manully
			if(i==17) throw new NullPointerException();
			if(i==12) throw new SQLException();
			if(i==15) throw new IOException();
			if(i==14) throw new ClassNotFoundException();
		}
	}
}
public class Demo3 {
	public static void main(String[] args) {
		try {																// to ad dthe risky code
			B b = new B();
			b.display();
		}
		catch (NullPointerException e) {									// to handle to give alternate msg
			System.out.println("NullPointerException");
		}
		catch (InvalidException e) {
			System.out.println(e.getMessage());
		}
		
		catch (IOException e) {
			System.out.println("IOException");
		}
		catch (SQLException e) {
			System.out.println("SQLException");
		}
//		catch (Exception e) {
//			System.out.println(e.getMessage());
//		}
		
		finally {															// finally will execute alsways
			System.out.println("Thank you");
		}
	}
}
class InvalidException extends RuntimeException{
	InvalidException(String msg){
		super(msg);
	}
}
