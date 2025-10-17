package com.enigmacamp.spring_unit_testing_lab;

import lombok.RequiredArgsConstructor;

public class CalculatorService {
    public final Calculator calculator;

    public CalculatorService(Calculator calculator) {
        this.calculator = calculator;
    }

    public int performAddition(int a, int b) {
        int result;
        result = calculator.add(a, b);
        return result;
    }
}
