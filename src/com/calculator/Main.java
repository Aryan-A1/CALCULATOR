package com.calculator;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Choose between console or GUI version
        if (args.length > 0 && args[0].equalsIgnoreCase("console")) {
            runConsoleCalculator();
        } else {
            runGuiCalculator();
        }
    }
    
    private static void runGuiCalculator() {
        SwingUtilities.invokeLater(() -> {
            CalculatorUI calculator = new CalculatorUI();
            calculator.setVisible(true);
        });
    }
    
    private static void runConsoleCalculator() {
        // Simple console version (you can expand this)
        System.out.println("Console calculator mode");
        Calculator calc = new Calculator();
        System.out.println("5 + 3 = " + calc.calculate(5, 3, "+"));
        System.out.println("10 * 2 = " + calc.calculate(10, 2, "*"));
    }
}