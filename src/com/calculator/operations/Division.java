package com.calculator.operations;

public class Division implements Operation {
    @Override
    public double calculate(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
    
    @Override
    public String getOperationSymbol() {
        return "/";
    }
}