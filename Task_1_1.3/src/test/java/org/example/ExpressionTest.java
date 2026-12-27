package org.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ExpressionTest {

    @Test
    void parseSimple() {
        assertEquals(
            new Add(new Number(1), new Number(2)),
            Expression.parse("(1 + 2)")
        );
    }

    @Test
    void parseNested() {
        assertEquals(
            new Add(new Number(6), new Mul(new Number(7), new Variable("x"))),
            Expression.parse("(6 + (7 * x))")
        );
    }

    @Test
    void parseVariable() {
        assertEquals(
            new Div(new Variable(":"), new Number(0)),
            Expression.parse("(: / 0)")
        );
    }
}