package comE;

import comD.A1;

abstract class A{
	
	int a1;
	int x = 100;
	int y = 1000;
	A(){}
	abstract void roi();
	void abc() {
		
	}
	
	void xyz() {
		
	}
}

class A1{}

class A2 extends A1,A{}
public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A a = new A();

	}

}
