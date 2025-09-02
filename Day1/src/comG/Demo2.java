package comG;

interface Bank{
	abstract void roi();
	abstract void atm();
}

class sbi implements Bank{
	@Override
	public void roi() {
		System.out.println("10%");
	}
	
	@Override
	public void atm() {
		System.out.println("debit");
		
	}
}

class axis implements Bank{
	@Override
	public void roi() {
		System.out.println("20%");
	}
	
	@Override
	public void atm() {
		System.out.println("debit, credit");
	}

	
}
public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sbi s = new sbi();
		s.roi();
		axis a = new axis();
		a.roi();

	}

}
