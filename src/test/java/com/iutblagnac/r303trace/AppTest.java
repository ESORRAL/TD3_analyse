package com.iutblagnac.r303trace;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe App.
 */
public class AppTest {
    
    @Test
    void testMain() {
        // Test que l'application ne plante pas
        assertDoesNotThrow(() -> {
            App.main(new String[]{});
        });
    }
    
    @Test
    void testHelloMessage() {
        App app = new App();
        String message = app.getHelloMessage();
        assertEquals("Hello World!", message);
    }
}