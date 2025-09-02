package comF;

interface I{
{

	public final static int a = 10000;
	I(){}
	int x = 100;
	private static int y = 1000;
	abstract void roi();
	abstract void abc() {
		
	}
	default void aa() {}
	
	static void xyz() {
		
	}
}

interface J{}

interface K extends J, I{}
public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		I i = new I();

	}

}
