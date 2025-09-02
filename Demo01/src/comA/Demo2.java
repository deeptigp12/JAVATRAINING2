package comA;


class Bank{
	void roi() {
		System.out.println("10%");
	}
}

class Sbi extends Bank{
	
}

class Axis extends Bank{
	
	@Override
	void roi() {
		System.out.println("30%"); // SAME SIGN , DIFF IMPLEMENTATION IN CHILD CLASS
	}
	
	
}

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sbi s = new Sbi();
		s.roi();
		Axis a = new Axis();
		a.roi();

	}

}
