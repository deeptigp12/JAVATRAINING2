package com;

//final class Car
class Car{
	private int model = 2000;
	private String color = "Pink";
	final int speed = 200;
	
	final void gear() {
		System.out.println("5 Gear");
	}
}

class BMW extends Car{
	
	void abc() {
		System.out.println("hi");
	}
	
//	@Override
//	void gear() {
//		System.out.println("Non gear");
//	}
}

class Benz{
	
}


public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c = new Car();
		BMW b = new BMW();
		c.gear();
		b.abc();

	}

}
