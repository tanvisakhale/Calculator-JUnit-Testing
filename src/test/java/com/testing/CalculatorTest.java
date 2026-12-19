
package com.testing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    Calculator calc = new Calculator();

    // Addition Test
    @Test
    public void testAddition() {

        int expectedResult = 15;

        int actualResult = calc.add(10, 5);

        assertEquals(expectedResult, actualResult);
    }

    // Subtraction Test
    @Test
    public void testSubtraction() {

        int expectedResult = 5;

        int actualResult = calc.sub(10, 5);

        assertEquals(expectedResult, actualResult);
    }
    

    // Addition with different numbers
    @Test
    public void testAdditionWithDifferentNumbers() {
        int expectedResult = 30;
        int actualResult = calc.add(20, 10);

        assertEquals(expectedResult, actualResult);
    }

    // Subtraction with a negative result
    @Test
    public void testSubtractionWithNegativeResult() {
        int expectedResult = -10;
        int actualResult = calc.sub(10, 20);

        assertEquals(expectedResult, actualResult);
    }

    // Addition with zero
    @Test
    public void testAdditionWithZero() {
        int expectedResult = 10;
        int actualResult = calc.add(10, 0);

        assertEquals(expectedResult, actualResult);
    }
    

    // Multiplication test
    @Test
    public void testMultiplication() {
        assertEquals(20, calc.mul(5, 4));
    }

    // Multiplication with zero
    @Test
    public void testMultiplicationWithZero() {
        assertEquals(0, calc.mul(5, 0));
    }

    // Negative multiplication
    @Test
    public void testNegativeMultiplication() {
        assertEquals(-20, calc.mul(-5, 4));
    }

    // Division test
    @Test
    public void testDivision() {
        assertEquals(4, calc.div(20, 5));
    }

    // Division by zero
    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> calc.div(10, 0));
    }

    // Modulus test
    @Test
    public void testModulus() {
        assertEquals(2, calc.mod(17, 5));
    }

    // Modulus exact division
    @Test
    public void testModulusExactDivision() {
        assertEquals(0, calc.mod(10, 2));
    }

    // Modulus by zero
    @Test
    public void testModulusByZero() {
        assertThrows(ArithmeticException.class,
                () -> calc.mod(10, 0));
    }


}
