package comtest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import com.Cal;

class SearchElement {

	Cal c = new Cal();

	@Test
	@Timeout(value = 2)
	void testElementFound() {
		int[] arr = {10, 20, 30, 40, 50};
		assertTrue(c.search(arr, 30)); 
	}

	@Test
	@Timeout(1) 
	void testElementNotFound() {
		int[] arr = {10, 20, 30, 40, 50};
		assertFalse(c.search(arr, 99)); 
	}
	
}