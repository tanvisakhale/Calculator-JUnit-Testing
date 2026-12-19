# Calculator Application – JUnit 5 Testing

A simple Java calculator project built with **Maven** and tested with **JUnit 5**. It demonstrates five arithmetic operations, manual test execution, and automated unit testing.

## Features

- Addition
- Subtraction
- Multiplication
- Integer division
- Modulus (remainder)
- Exception handling for division and modulus by zero using Java's `ArithmeticException`

> **Note:** The calculator methods use Java's `int` type. Therefore, division uses integer arithmetic; for example, `7 / 2` returns `3`.

## Technology Stack

- Java
- Eclipse IDE
- Maven
- JUnit Jupiter 5.11.4

## Project Structure

```text
Calculator_Junit_App/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/testing/
│   │           └── Calculator.java
│   └── test/
│       └── java/
│           └── com/testing/
│               ├── CalculatorTest.java
│               └── CalculatorManualCheck.java
├── pom.xml
└── README.md
```

## How to Run in Eclipse

1. Clone or download this repository.
2. In Eclipse, select **File → Import → Maven → Existing Maven Projects**.
3. Choose the project folder and finish the import.
4. Allow Maven to resolve the dependencies in `pom.xml`.
5. To run the automated tests, right-click `CalculatorTest.java` and select **Run As → JUnit Test**.
6. To run the manual checks, right-click `CalculatorManualCheck.java` and select **Run As → Java Application**.

## Run Tests from a Terminal

From the project root (the folder containing `pom.xml`), run:

```bash
mvn clean test
```

## Manual Test Coverage

The manual check program covers 14 scenarios:

| Test cases | Scenarios |
|---|---|
| TC01–TC03 | Addition: normal values, zero, and a negative value |
| TC04–TC06 | Subtraction: normal values, a negative result, and equal values |
| TC07–TC09 | Multiplication: normal values, zero, and a negative value |
| TC10–TC11 | Division: normal division and division by zero |
| TC12–TC14 | Modulus: remainder, exact division, and modulus by zero |

The division-by-zero and modulus-by-zero scenarios expect `ArithmeticException`.

## Automated JUnit Tests

`CalculatorTest.java` contains **13 JUnit 5 test methods** covering the arithmetic operations and zero-divisor exceptions.

**Verified result during development:** 13 tests run, 0 failures, 0 errors.

## Repository

https://github.com/tanvisakhale/Calculator-JUnit-Testing

## Learning Purpose

This project was created for practicing Java methods, Maven project structure, manual test cases, JUnit 5 annotations and assertions, and exception testing.
