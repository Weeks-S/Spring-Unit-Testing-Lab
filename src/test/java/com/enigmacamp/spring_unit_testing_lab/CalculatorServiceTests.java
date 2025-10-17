package com.enigmacamp.spring_unit_testing_lab;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith( MockitoExtension.class)
public class CalculatorServiceTests {
    // TODO
    // 1. Inject Calculator
    // 2. Define Service for under test
    // 3. Create the test (pos and neg)

    @Mock
    private Calculator calculator;

    @InjectMocks
    private CalculatorService calculatorService;

    @Test
    @DisplayName("Positive Case: Should return 8 when adding 5 and 3")
    void positiveCaseShouldReturn8WhenAdding5And3() {
        int a = 5;
        int b = 3;
        int expected = 8;

        when(calculator.add(a, b)).thenReturn(expected);

        int actual = calculatorService.performAddition(a, b);

        assertEquals(expected, actual);

        verify(calculator, times(1)).add(a, b);
    }

//    @Test
//    @DisplayName("Negative Case: Throw IllegalArgumentException if not an integer")
//    void negativeCaseShouldThrowIllegalArgumentExceptionIfNotAnInteger() {
//        assertThrows(IllegalArgumentException.class, () -> calculatorService.performAddition(1, 2.5));
//    }
}
