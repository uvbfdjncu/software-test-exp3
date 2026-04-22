package com.test;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Calculator Application ===");
        System.out.println("Supported operations: add, subtract, multiply, divide, power, sqrt, modulus, factorial, percentage, reciprocal, celsiusToFahrenheit, fahrenheitToCelsius");
        System.out.println("Type 'exit' to quit");
        System.out.println();

        while (true) {
            System.out.print("Enter operation: ");
            String operation = scanner.nextLine().trim();

            if ("exit".equalsIgnoreCase(operation)) {
                System.out.println("Goodbye!");
                break;
            }

            try {
                double result;
                switch (operation.toLowerCase()) {
                    case "add":
                        result = calculator.add(readDouble(scanner, "Enter first number: "),
                                readDouble(scanner, "Enter second number: "));
                        System.out.println("Result: " + result);
                        break;
                    case "subtract":
                        result = calculator.subtract(readDouble(scanner, "Enter first number: "),
                                readDouble(scanner, "Enter second number: "));
                        System.out.println("Result: " + result);
                        break;
                    case "multiply":
                        result = calculator.multiply(readDouble(scanner, "Enter first number: "),
                                readDouble(scanner, "Enter second number: "));
                        System.out.println("Result: " + result);
                        break;
                    case "divide":
                        result = calculator.divide(readDouble(scanner, "Enter dividend: "),
                                readDouble(scanner, "Enter divisor: "));
                        System.out.println("Result: " + result);
                        break;
                    case "power":
                        result = calculator.power(readDouble(scanner, "Enter base: "),
                                readDouble(scanner, "Enter exponent: "));
                        System.out.println("Result: " + result);
                        break;
                    case "sqrt":
                        result = calculator.sqrt(readDouble(scanner, "Enter number: "));
                        System.out.println("Result: " + result);
                        break;
                    case "modulus":
                        result = calculator.modulus(readDouble(scanner, "Enter dividend: "),
                                readDouble(scanner, "Enter divisor: "));
                        System.out.println("Result: " + result);
                        break;
                    case "factorial":
                        result = calculator.factorial(readInt(scanner, "Enter non-negative integer: "));
                        System.out.println("Result: " + result);
                        break;
                    case "percentage":
                        result = calculator.percentage(readDouble(scanner, "Enter value: "),
                                readDouble(scanner, "Enter percent: "));
                        System.out.println("Result: " + result);
                        break;
                    case "reciprocal":
                        result = calculator.reciprocal(readDouble(scanner, "Enter number: "));
                        System.out.println("Result: " + result);
                        break;
                    case "celsiustofahrenheit":
                        result = calculator.celsiusToFahrenheit(readDouble(scanner, "Enter Celsius: "));
                        System.out.println("Result: " + result + " F");
                        break;
                    case "fahrenheittocelsius":
                        result = calculator.fahrenheitToCelsius(readDouble(scanner, "Enter Fahrenheit: "));
                        System.out.println("Result: " + result + " C");
                        break;
                    default:
                        System.out.println("Unknown operation: " + operation);
                }
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Invalid input: " + e.getMessage());
            }
            System.out.println();
        }
        scanner.close();
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }
}
