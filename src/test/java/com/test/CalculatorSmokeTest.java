package com.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("smoke")
@DisplayName("Calculator Smoke Tests - CI Verification")
class CalculatorSmokeTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Smoke: Basic addition works")
    void smokeAddition() {
        assertEquals(4, calculator.add(2, 2), "Basic addition should work");
        System.out.println("[SMOKE TEST] Addition test passed: 2 + 2 = 4");
    }

    @Test
    @DisplayName("Smoke: Basic subtraction works")
    void smokeSubtraction() {
        assertEquals(1, calculator.subtract(3, 2), "Basic subtraction should work");
        System.out.println("[SMOKE TEST] Subtraction test passed: 3 - 2 = 1");
    }

    @Test
    @DisplayName("Smoke: Basic multiplication works")
    void smokeMultiplication() {
        assertEquals(6, calculator.multiply(2, 3), "Basic multiplication should work");
        System.out.println("[SMOKE TEST] Multiplication test passed: 2 * 3 = 6");
    }

    @Test
    @DisplayName("Smoke: Basic division works")
    void smokeDivision() {
        assertEquals(2.5, calculator.divide(5, 2), "Basic division should work");
        System.out.println("[SMOKE TEST] Division test passed: 5 / 2 = 2.5");
    }

    @Test
    @DisplayName("Smoke: Division by zero throws exception")
    void smokeDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(1, 0),
                "Division by zero should throw ArithmeticException");
        System.out.println("[SMOKE TEST] Division by zero exception test passed");
    }

    @Test
    @DisplayName("Smoke: Square root works")
    void smokeSqrt() {
        assertEquals(3, calculator.sqrt(9), "Square root should work");
        System.out.println("[SMOKE TEST] Square root test passed: sqrt(9) = 3");
    }

    @Test
    @DisplayName("Smoke: Calculator object can be instantiated")
    void smokeInstantiation() {
        assertNotNull(new Calculator(), "Calculator should be instantiable");
        System.out.println("[SMOKE TEST] Calculator instantiation test passed");
    }
}
