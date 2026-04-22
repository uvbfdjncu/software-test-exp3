package com.test;

public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }

    public double power(double base, double exponent) {
        if (base == 0 && exponent < 0) {
            throw new ArithmeticException("Zero cannot be raised to a negative power");
        }
        return Math.pow(base, exponent);
    }

    public double sqrt(double a) {
        if (a < 0) {
            throw new ArithmeticException("Cannot calculate square root of negative number");
        }
        return Math.sqrt(a);
    }

    public double modulus(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Modulus by zero is not allowed");
        }
        return a % b;
    }

    public double absolute(double a) {
        return Math.abs(a);
    }

    public double negate(double a) {
        return -a;
    }

    public boolean isPositive(double a) {
        return a > 0;
    }

    public boolean isNegative(double a) {
        return a < 0;
    }

    public boolean isZero(double a) {
        return a == 0;
    }

    public double max(double a, double b) {
        return Math.max(a, b);
    }

    public double min(double a, double b) {
        return Math.min(a, b);
    }

    public double factorial(int n) {
        if (n < 0) {
            throw new ArithmeticException("Factorial of negative number is not defined");
        }
        if (n > 20) {
            throw new ArithmeticException("Factorial too large, n must be <= 20");
        }
        double result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public double percentage(double value, double percent) {
        return value * (percent / 100);
    }

    public double reciprocal(double a) {
        if (a == 0) {
            throw new ArithmeticException("Reciprocal of zero is not defined");
        }
        return 1.0 / a;
    }

    public double celsiusToFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    public double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}
