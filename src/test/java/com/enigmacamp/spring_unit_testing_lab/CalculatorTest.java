package com.enigmacamp.spring_unit_testing_lab;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    // Principle for doing unit testing
     /** Principle Pattern:
      * AAA ( Arrange - Act - Assert ) -> [Developer] -> Technical focus
      * GWT ( Given - When - Then ) -> [General] -> Business Logic (dev, stakeholder, qa, etc)
      *
      */
    private Calculator calculator;

    @BeforeEach
    void setUp(){
        calculator = new Calculator();
    }

//    @Test
//    @DisplayName("Discount Tol")
//    void testDiscount10Percent (){
//        // Arrange
//        // Given
//        double price = 50000;
//        double discount = 10;
//
//        // Act
//        // When
//        double finalPrice = calculator.finalPrice(price, discount);
//
//        // Checking
//        // Expectation === Actual | 45000 == 45000 (match)
//        // Assertion
//        // Then
//        assertEquals(45000, finalPrice);
//    }
    // Needed 2 Cases -> Positive and Negative
    // 100 -> (+) 50 | 50 (-)

    // Parent -> Child (methodTest1, methodTest2)

    @Nested
    @DisplayName("DivisionTests")
    class DivisionTests {
        @Nested
        @DisplayName("Positive Test")
        class PositiveTests {
            @Test
            @DisplayName("Should return 5 when dividing 15 by 3")
            void shouldReturn5WhenDividing15By3(){
                //Arrange
                int dividend = 15;
                int divisor = 3;
                int expected = 5;

                //Act
                int actual = calculator.div(dividend, divisor);
                assertEquals(expected, actual);
            }
        }
        @Nested
        @DisplayName("Negative Test")
        class NegativeTests {

            @Test
            @DisplayName("Should Throw Arithmatic Exception When Division By Zero")
            void shouldThrowArithmaticExceptionWhenDivisionByZero(){
                int dividend = 5;
                int divisor = 0;

                assertThrows(ArithmeticException.class, () -> calculator.div(dividend, divisor));
            }
        }
    }
}