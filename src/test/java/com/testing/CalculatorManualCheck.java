
package com.testing;

public class CalculatorManualCheck {

    public static void main(String[] args) {

        Calculator calc = new Calculator();
        
        System.out.println("Addition: " + calc.add(10, 5));
        System.out.println("Addition with zero: " + calc.add(10, 0));
        System.out.println("Negative addition: " + calc.add(-5, 4));

        System.out.println("Subtraction: " + calc.sub(10, 5));
        System.out.println("Subtraction with negative result: " + calc.sub(5, 10));
        System.out.println("Subtraction of same numbers: " + calc.sub(10, 10));

        System.out.println("Multiplication: " + calc.mul(5, 4));
        System.out.println("Multiplication with zero: " + calc.mul(5, 0));
        System.out.println("Negative multiplication: " + calc.mul(-5, 4));

        System.out.println("Division: " + calc.div(20, 5));

        try {
            System.out.println("Division by zero: " + calc.div(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Division by zero: ArithmeticException occurred");
        }

        System.out.println("Modulus: " + calc.mod(17, 5));
        System.out.println("Modulus exact division: " + calc.mod(10, 2));

        try {
            System.out.println("Modulus by zero: " + calc.mod(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Modulus by zero: ArithmeticException occurred");
        }
    }
}
