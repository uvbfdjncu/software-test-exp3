package com.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Unit Tests")
class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Nested
    @DisplayName("Addition Tests")
    class AdditionTests {
        @Test
        @DisplayName("Should add two positive numbers")
        void testAddPositiveNumbers() {
            assertEquals(5, calculator.add(2, 3));
        }

        @Test
        @DisplayName("Should add two negative numbers")
        void testAddNegativeNumbers() {
            assertEquals(-5, calculator.add(-2, -3));
        }

        @Test
        @DisplayName("Should add positive and negative number")
        void testAddMixedNumbers() {
            assertEquals(1, calculator.add(4, -3));
        }

        @Test
        @DisplayName("Should add zero")
        void testAddZero() {
            assertEquals(5, calculator.add(5, 0));
            assertEquals(5, calculator.add(0, 5));
        }

        @ParameterizedTest
        @CsvSource({"1, 2, 3", "10, 20, 30", "-1, -2, -3", "0, 0, 0", "100, 200, 300"})
        @DisplayName("Should add various number pairs correctly")
        void testAddParameterized(double a, double b, double expected) {
            assertEquals(expected, calculator.add(a, b));
        }
    }

    @Nested
    @DisplayName("Subtraction Tests")
    class SubtractionTests {
        @Test
        @DisplayName("Should subtract two positive numbers")
        void testSubtractPositiveNumbers() {
            assertEquals(2, calculator.subtract(5, 3));
        }

        @Test
        @DisplayName("Should subtract resulting in negative")
        void testSubtractResultNegative() {
            assertEquals(-2, calculator.subtract(3, 5));
        }

        @Test
        @DisplayName("Should subtract zero")
        void testSubtractZero() {
            assertEquals(5, calculator.subtract(5, 0));
        }

        @ParameterizedTest
        @CsvSource({"5, 3, 2", "10, 20, -10", "-1, -2, 1", "0, 0, 0"})
        @DisplayName("Should subtract various number pairs correctly")
        void testSubtractParameterized(double a, double b, double expected) {
            assertEquals(expected, calculator.subtract(a, b));
        }
    }

    @Nested
    @DisplayName("Multiplication Tests")
    class MultiplicationTests {
        @Test
        @DisplayName("Should multiply two positive numbers")
        void testMultiplyPositiveNumbers() {
            assertEquals(6, calculator.multiply(2, 3));
        }

        @Test
        @DisplayName("Should multiply by zero")
        void testMultiplyByZero() {
            assertEquals(0, calculator.multiply(5, 0));
            assertEquals(0, calculator.multiply(0, 5));
        }

        @Test
        @DisplayName("Should multiply negative numbers")
        void testMultiplyNegativeNumbers() {
            assertEquals(6, calculator.multiply(-2, -3));
            assertEquals(-6, calculator.multiply(2, -3));
        }

        @ParameterizedTest
        @CsvSource({"2, 3, 6", "0, 100, 0", "-2, -3, 6", "1, 1, 1", "10, 0.5, 5"})
        @DisplayName("Should multiply various number pairs correctly")
        void testMultiplyParameterized(double a, double b, double expected) {
            assertEquals(expected, calculator.multiply(a, b));
        }
    }

    @Nested
    @DisplayName("Division Tests")
    class DivisionTests {
        @Test
        @DisplayName("Should divide two positive numbers")
        void testDividePositiveNumbers() {
            assertEquals(2.5, calculator.divide(5, 2));
        }

        @Test
        @DisplayName("Should divide resulting in negative")
        void testDivideNegativeResult() {
            assertEquals(-2.5, calculator.divide(-5, 2));
        }

        @Test
        @DisplayName("Should throw ArithmeticException when dividing by zero")
        void testDivideByZero() {
            ArithmeticException exception = assertThrows(ArithmeticException.class,
                    () -> calculator.divide(5, 0));
            assertEquals("Division by zero is not allowed", exception.getMessage());
        }

        @Test
        @DisplayName("Should divide zero by number")
        void testDivideZeroByNumber() {
            assertEquals(0, calculator.divide(0, 5));
        }

        @ParameterizedTest
        @CsvSource({"10, 2, 5", "9, 3, 3", "-6, 2, -3", "7, 2, 3.5"})
        @DisplayName("Should divide various number pairs correctly")
        void testDivideParameterized(double a, double b, double expected) {
            assertEquals(expected, calculator.divide(a, b));
        }
    }

    @Nested
    @DisplayName("Power Tests")
    class PowerTests {
        @Test
        @DisplayName("Should calculate power correctly")
        void testPower() {
            assertEquals(8, calculator.power(2, 3));
            assertEquals(1, calculator.power(5, 0));
            assertEquals(0.25, calculator.power(2, -2));
        }

        @Test
        @DisplayName("Should throw exception for zero to negative power")
        void testPowerZeroToNegative() {
            assertThrows(ArithmeticException.class,
                    () -> calculator.power(0, -1));
        }
    }

    @Nested
    @DisplayName("Square Root Tests")
    class SqrtTests {
        @Test
        @DisplayName("Should calculate square root correctly")
        void testSqrt() {
            assertEquals(3, calculator.sqrt(9));
            assertEquals(0, calculator.sqrt(0));
            assertEquals(1.4142135623730951, calculator.sqrt(2), 0.0001);
        }

        @Test
        @DisplayName("Should throw exception for negative input")
        void testSqrtNegative() {
            assertThrows(ArithmeticException.class,
                    () -> calculator.sqrt(-1));
        }
    }

    @Nested
    @DisplayName("Modulus Tests")
    class ModulusTests {
        @Test
        @DisplayName("Should calculate modulus correctly")
        void testModulus() {
            assertEquals(1, calculator.modulus(7, 3));
            assertEquals(0, calculator.modulus(6, 3));
        }

        @Test
        @DisplayName("Should throw exception for modulus by zero")
        void testModulusByZero() {
            assertThrows(ArithmeticException.class,
                    () -> calculator.modulus(5, 0));
        }
    }

    @Nested
    @DisplayName("Absolute Value Tests")
    class AbsoluteTests {
        @Test
        @DisplayName("Should return absolute value")
        void testAbsolute() {
            assertEquals(5, calculator.absolute(-5));
            assertEquals(5, calculator.absolute(5));
            assertEquals(0, calculator.absolute(0));
        }
    }

    @Nested
    @DisplayName("Negate Tests")
    class NegateTests {
        @Test
        @DisplayName("Should negate number")
        void testNegate() {
            assertEquals(-5, calculator.negate(5));
            assertEquals(5, calculator.negate(-5));
            assertEquals(0.0, calculator.negate(0), 0.0001);
        }
    }

    @Nested
    @DisplayName("Sign Check Tests")
    class SignCheckTests {
        @Test
        @DisplayName("Should check if number is positive")
        void testIsPositive() {
            assertTrue(calculator.isPositive(5));
            assertFalse(calculator.isPositive(-5));
            assertFalse(calculator.isPositive(0));
        }

        @Test
        @DisplayName("Should check if number is negative")
        void testIsNegative() {
            assertTrue(calculator.isNegative(-5));
            assertFalse(calculator.isNegative(5));
            assertFalse(calculator.isNegative(0));
        }

        @Test
        @DisplayName("Should check if number is zero")
        void testIsZero() {
            assertTrue(calculator.isZero(0));
            assertFalse(calculator.isZero(5));
            assertFalse(calculator.isZero(-5));
        }
    }

    @Nested
    @DisplayName("Max and Min Tests")
    class MaxMinTests {
        @Test
        @DisplayName("Should return max of two numbers")
        void testMax() {
            assertEquals(5, calculator.max(3, 5));
            assertEquals(5, calculator.max(5, 3));
            assertEquals(-3, calculator.max(-3, -5));
        }

        @Test
        @DisplayName("Should return min of two numbers")
        void testMin() {
            assertEquals(3, calculator.min(3, 5));
            assertEquals(3, calculator.min(5, 3));
            assertEquals(-5, calculator.min(-3, -5));
        }
    }

    @Nested
    @DisplayName("Factorial Tests")
    class FactorialTests {
        @Test
        @DisplayName("Should calculate factorial correctly")
        void testFactorial() {
            assertEquals(1, calculator.factorial(0));
            assertEquals(1, calculator.factorial(1));
            assertEquals(120, calculator.factorial(5));
            assertEquals(3628800, calculator.factorial(10));
        }

        @Test
        @DisplayName("Should throw exception for negative input")
        void testFactorialNegative() {
            assertThrows(ArithmeticException.class,
                    () -> calculator.factorial(-1));
        }

        @Test
        @DisplayName("Should throw exception for input > 20")
        void testFactorialTooLarge() {
            assertThrows(ArithmeticException.class,
                    () -> calculator.factorial(21));
        }
    }

    @Nested
    @DisplayName("Percentage Tests")
    class PercentageTests {
        @Test
        @DisplayName("Should calculate percentage correctly")
        void testPercentage() {
            assertEquals(50, calculator.percentage(200, 25));
            assertEquals(10, calculator.percentage(100, 10));
            assertEquals(0, calculator.percentage(100, 0));
        }
    }

    @Nested
    @DisplayName("Reciprocal Tests")
    class ReciprocalTests {
        @Test
        @DisplayName("Should calculate reciprocal correctly")
        void testReciprocal() {
            assertEquals(0.5, calculator.reciprocal(2));
            assertEquals(0.25, calculator.reciprocal(4));
        }

        @Test
        @DisplayName("Should throw exception for reciprocal of zero")
        void testReciprocalOfZero() {
            assertThrows(ArithmeticException.class,
                    () -> calculator.reciprocal(0));
        }
    }

    @Nested
    @DisplayName("Temperature Conversion Tests")
    class TemperatureTests {
        @Test
        @DisplayName("Should convert Celsius to Fahrenheit correctly")
        void testCelsiusToFahrenheit() {
            assertEquals(32, calculator.celsiusToFahrenheit(0));
            assertEquals(212, calculator.celsiusToFahrenheit(100));
            assertEquals(98.6, calculator.celsiusToFahrenheit(37), 0.01);
        }

        @Test
        @DisplayName("Should convert Fahrenheit to Celsius correctly")
        void testFahrenheitToCelsius() {
            assertEquals(0, calculator.fahrenheitToCelsius(32));
            assertEquals(100, calculator.fahrenheitToCelsius(212));
            assertEquals(37, calculator.fahrenheitToCelsius(98.6), 0.01);
        }

        @Test
        @DisplayName("Should be inverse operations")
        void testTemperatureInverse() {
            double original = 25;
            double converted = calculator.celsiusToFahrenheit(original);
            double back = calculator.fahrenheitToCelsius(converted);
            assertEquals(original, back, 0.0001);
        }
    }
}
