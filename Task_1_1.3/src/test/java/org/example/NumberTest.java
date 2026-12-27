package org.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class NumberTest {

    @Test
    void eval() {
        assertEquals(67, new Number(67).eval("bologna"));
    }

    @Test
    void derivative() {
        assertEquals(new Number(0), new Number(67).derivative("bologna"));
    }

    @Test
    void equalsWorks() {
        assertEquals(new Number(67), new Number(67));
    }

    @Test
    void toStringWorks() {
        assertEquals(Integer.toString(67), new Number(67).toString());
    }
}