package com.javatutor;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testOperacion21() {
        assertEquals("Operación 21", App.evaluarCondiciones(true, true, false));
    }

    @Test
    public void testOperacion22() {
        assertEquals("Operación 22", App.evaluarCondiciones(true, false, true));
    }

    @Test
    public void testOperacion31() {
        assertEquals("Operación 31", App.evaluarCondiciones(false, false, true));
    }

    @Test
    public void testSinOperacion() {
        assertEquals("Sin operación", App.evaluarCondiciones(false, false, false));
    }
}
