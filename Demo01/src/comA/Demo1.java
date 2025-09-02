package comA;

class A{
	
	A(){
		System.out.println("A()");
	}
	
	A(int a){
		System.out.println("A(int a)");
	}
	
	
	void draw() {
	System.out.println("Drawing...!");
	}
	
	public void draw(int r) {
		System.out.println("Drawing....!" + (2.1 * r * r));
		
	}
	
	void draw(int l, int b) {
		System.out.println("Drawing....!" + (l * b));
		
	}
	
}

class B extends A{
	
	@Override
	public void draw(int r) {
		System.out.println("Drawing....!" + (2.1 * r * r));
		
	}
	
}


public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("===============Constructor Overloading==========");
		A a = new A();
		A a1 = new A(100);
		B b = new B();
		System.out.println("===========Method Overloading==========");
		a.draw();
		a.draw(10);
		a.draw(20, 30);
		System.out.println("===========Overrided Method=========");
		b.draw(10);

	}

}
