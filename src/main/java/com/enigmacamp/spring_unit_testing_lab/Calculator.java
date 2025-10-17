package com.enigmacamp.spring_unit_testing_lab;

public class Calculator {
    public Calculator() {
    }
    public double finalPrice(double price, double discount) {
//        return price - (price * (discount / 100));
        // First Refractor
        return price * (1 - (discount / 100));
    }

    public int add(int a, int b) {
        return a + b;
    }
    public int sub(int a, int b) {
        return a - b;
    }
    public int mul(int a, int b) {
        return a * b;
    }
    public int div(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }
}
