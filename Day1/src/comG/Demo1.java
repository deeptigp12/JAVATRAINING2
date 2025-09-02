package comG;

abstract class Bank{
	abstract void roi();
	abstract void atm();
}

class sbi extends Bank{
	@Override
	void roi() {
		System.out.println("10%");
	}
	
	@Override
	void atm() {
		System.out.println("debit");
	}
}

class axis extends Bank{
	@Override
	void roi() {
		System.out.println("20%");
	}
	
	@Override
	void atm() {
		System.out.println("debit, credit");
	}

	
}
public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sbi s = new sbi();
		s.roi();
		axis a = new axis();
		a.roi();

	}

}
