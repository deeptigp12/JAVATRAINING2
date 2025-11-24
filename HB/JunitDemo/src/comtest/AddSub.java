package comtest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Ignore;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import com.Cal;



class AddSub {

	Cal c = new Cal();
	//Cal2 c2 = new Cal2();
	
	@Test
	void add() {
		assertEquals(300 , c.add(100,200));
	}
	
	@Test
	@Disabled
	void sub() {
		assertEquals(500 , c.sub(300,200));
	}
	
	
}
