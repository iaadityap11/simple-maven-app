package com.example;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {

    @Test
    public void testAdd() {
        // Now 'App' can be instantiated directly
        App app = new App();
        
        // Asserting that 2 + 3 equals 5
        assertEquals(5, app.add(2, 3));
    }
}