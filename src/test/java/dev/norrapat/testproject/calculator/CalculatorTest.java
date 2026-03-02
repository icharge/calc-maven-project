package dev.norrapat.testproject.calculator;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test Math operation in Calculator class")
class CalculatorTest {

    private Calculator calculator;

    @BeforeAll
    static void setup() {
        System.out.println("Before all");
    }

    @AfterAll
    static void cleanup() {
        System.out.println("After all");
    }

    private static Stream<Arguments> integerSubtraction() {
        return Stream.of(
                Arguments.of(33, 1, 32),
                Arguments.of(24, 1, 23),
                Arguments.of(9, 4, 5)
        );
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // --- Addition ---

    @DisplayName("Test 2+3 = 5")
    @Test
    void integerAddition_WhenTwoAndThreeAreAdded_ShouldReturnFive() {
        int result = calculator.integerAddition(2, 3);
        assertEquals(5, result, "2+3 did not produce 5");
    }

    @DisplayName("Test addition with negative numbers")
    @ParameterizedTest
    @CsvSource({"0,0,0", "-1,1,0", "-5,-3,-8", "100,200,300"})
    void integerAddition(int a, int b, int expectedResult) {
        int result = calculator.integerAddition(a, b);
        assertEquals(expectedResult, result, () -> a + "+" + b + " did not produce " + expectedResult);
    }

    // --- Subtraction ---

    @DisplayName("Test integer subtraction [minuend, subtrahend, expectedResult]")
    @ParameterizedTest
    @CsvFileSource(resources = "/integerSubtraction.csv")
    void integerSubtraction(int minuend, int subtrahend, int expectedResult) {
        Calculator calculator = new Calculator();
        int result = calculator.integerSubtraction(minuend, subtrahend);
        assertEquals(expectedResult, result, () -> minuend + "-" + subtrahend + " did not produce " + expectedResult);
    }

    // --- Multiplication ---

    @DisplayName("Test 3*4 = 12")
    @Test
    void integerMultiplication_WhenThreeAndFourAreMultiplied_ShouldReturnTwelve() {
        int result = calculator.integerMultiplication(3, 4);
        assertEquals(12, result, "3*4 did not produce 12");
    }

    @DisplayName("Test multiplication with edge cases")
    @ParameterizedTest
    @CsvSource({"0,5,0", "1,1,1", "-2,3,-6", "-4,-5,20"})
    void integerMultiplication(int a, int b, int expectedResult) {
        int result = calculator.integerMultiplication(a, b);
        assertEquals(expectedResult, result, () -> a + "*" + b + " did not produce " + expectedResult);
    }

    // --- Division ---

    @DisplayName("Test 4/2 = 2")
    @Test
    void integerDivision_WhenFourIsDividedByTwo_ShouldReturnTwo() {
        int result = calculator.integerDivision(4, 2);
        assertEquals(2, result, "4/2 did not produce 2");
    }

    @DisplayName("Division by zero")
    @Test
    void testIntegerDivision_WhenDividendIsDividedByZero_ShouldThrowArithmeticException() {
        System.out.println("Running Division by zero");
        int dividend = 4;
        int divisor = 0;

        assertThrows(ArithmeticException.class, () -> {
            calculator.integerDivision(dividend, divisor);
        }, "Division by zero should have thrown an Arithmetic exception.");
    }

    // --- Misc ---

    @ParameterizedTest
    @ValueSource(strings = {"John", "Kate", "Alice"})
    void valueSourceDemonstration(String firstName) {
        System.out.println(firstName);
        assertNotNull(firstName);
    }
}
