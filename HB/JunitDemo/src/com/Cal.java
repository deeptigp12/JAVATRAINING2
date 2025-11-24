package com;

public class Cal {
	
	public int add(int a, int b) {
		return a + b;
	}
	

	public int sub(int a, int b) {
		return a - b;
	}
	

	public int mul(int a, int b) {
		return a * b;
	}
	

	public int div(int a, int b) {
		return a / b;
	}
	
	
	public boolean search(int[] arr, int key) {
		try {
			
			Thread.sleep(3000);  
		}
		catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == key) {
				return true;   // key found
			}
		}
		return false;  // key not found
	}
	
	public static void main(String[] args) {
		
		Cal c = new Cal();
		System.out.println(c.add(100, 200));
		System.out.println(c.sub(300, 200));
		System.out.println(c.mul(100, 200));
		System.out.println(c.div(400, 200));
		int[] data = {10, 20, 30, 40, 50};
		System.out.println(c.search(data, 30)); // true
		System.out.println(c.search(data, 99)); // false
	}

}
