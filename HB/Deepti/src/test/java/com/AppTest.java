package com;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class AppTest {

    String input1 = "noon";       //String input
    App app = new App();
    boolean expected=true;

    @Test
    public void isPalindromeTest() {
        assertTrue(app.isPalindrome(input1));         //assertTrue test method
    
    }
}