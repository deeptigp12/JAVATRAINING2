package com;

public class Cal2 {
	
	public int mul(int a, int b) {
		return a * b;
	}
	

	public int div(int a, int b) {
		return a / b;
	}
	
	public static void main(String[] args) {
		
		Cal2 c = new Cal2();
		System.out.println(c.mul(100, 200));
		System.out.println(c.div(400, 200));
		
	}

}
