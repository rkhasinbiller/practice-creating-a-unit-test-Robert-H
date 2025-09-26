package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;
class CalculatorTest {

    @Test
    @DisplayName("divide returns correct quotient for typical inputs")
    void divide_returnsQuotient_typical() {
        assertEquals(2, Calculator.divide(6, 3));
        assertEquals(-3, Calculator.divide(-9, 3));
        assertEquals(0, Calculator.divide(0, 5));
    }

    @Test
    @DisplayName("divide throws when divisor is zero")
    void divide_throws_onZeroDivisor() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.divide(10, 0));
    }
}

