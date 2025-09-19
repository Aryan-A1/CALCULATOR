package com.calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorUI extends JFrame {
    private Calculator calculator;
    private JTextField display;
    private double firstNumber;
    private String currentOperation;
    private boolean newInput;
    
    public CalculatorUI() {
        calculator = new Calculator();
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Java Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Create display
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setText("0");
        
        // Create buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 5, 5));
        
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C", "CE", "±", "√"
        };
        
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.addActionListener(new ButtonClickListener());
            buttonPanel.add(button);
        }
        
        // Add components to frame
        setLayout(new BorderLayout(5, 5));
        add(display, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        
        newInput = true;
        currentOperation = "";
    }
    
    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            
            if (command.charAt(0) >= '0' && command.charAt(0) <= '9') {
                // Number button
                if (newInput) {
                    display.setText(command);
                    newInput = false;
                } else {
                    display.setText(display.getText() + command);
                }
            } else if (command.equals(".")) {
                // Decimal point
                if (newInput) {
                    display.setText("0.");
                    newInput = false;
                } else if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
            } else if (command.equals("C")) {
                // Clear all
                calculator.clear();
                display.setText("0");
                newInput = true;
                currentOperation = "";
            } else if (command.equals("CE")) {
                // Clear entry
                display.setText("0");
                newInput = true;
            } else if (command.equals("±")) {
                // Change sign
                double value = Double.parseDouble(display.getText());
                display.setText(String.valueOf(-value));
            } else if (command.equals("√")) {
                // Square root
                double value = Double.parseDouble(display.getText());
                if (value >= 0) {
                    display.setText(String.valueOf(Math.sqrt(value)));
                } else {
                    display.setText("Error");
                }
                newInput = true;
            } else if (command.equals("=")) {
                // Equals
                if (!currentOperation.isEmpty()) {
                    double secondNumber = Double.parseDouble(display.getText());
                    try {
                        double result = calculator.calculate(firstNumber, secondNumber, currentOperation);
                        display.setText(String.valueOf(result));
                    } catch (Exception ex) {
                        display.setText("Error");
                    }
                    currentOperation = "";
                    newInput = true;
                }
            } else {
                // Operation buttons: +, -, *, /
                if (calculator.isValidOperation(command)) {
                    if (!currentOperation.isEmpty()) {
                        // If there's a pending operation, calculate it first
                        double secondNumber = Double.parseDouble(display.getText());
                        try {
                            double result = calculator.calculate(firstNumber, secondNumber, currentOperation);
                            display.setText(String.valueOf(result));
                            firstNumber = result;
                        } catch (Exception ex) {
                            display.setText("Error");
                            newInput = true;
                            currentOperation = "";
                            return;
                        }
                    } else {
                        firstNumber = Double.parseDouble(display.getText());
                    }
                    currentOperation = command;
                    newInput = true;
                }
            }
        }
    }
}