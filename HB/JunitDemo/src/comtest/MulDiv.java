package comtest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Ignore;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import com.Cal;

class MulDiv {

	Cal c = new Cal();
	
	@Test
	void mul() {
		assertEquals(20000 , c.mul(100,200));
	}
	
	
	@Test
	void div() {
		assertEquals(2 , c.div(400,200));
	}

}
