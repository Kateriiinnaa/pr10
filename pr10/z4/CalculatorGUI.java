package ru.mirea.katerina.pr10.z4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorGUI extends JFrame {
    private JTextField display;
    private String currentInput = "";
    private String operator = "";
    private double result = 0;

    public CalculatorGUI() {
        setTitle("Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(300, 400);
        setLocationRelativeTo(null);

        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        String[] buttons = {
                "C", "±", "%", "÷",
                "7", "8", "9", "×",
                "4", "5", "6", "–",
                "1", "2", "3", "+",
                "0", ".", "="
        };

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));
        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.addActionListener(new ButtonClickListener());
            panel.add(btn);
        }
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String cmd = e.getActionCommand();

            if (cmd.matches("[0-9]")) {
                if (currentInput.equals("0")) {
                    currentInput = cmd;
                } else {
                    currentInput += cmd;
                }
                display.setText(currentInput);
            } else if (cmd.equals(".")) {
                if (!currentInput.contains(".")) {
                    currentInput += ".";
                    display.setText(currentInput);
                }
            } else if (cmd.equals("C")) {
                currentInput = "0";
                operator = "";
                result = 0;
                display.setText("0");
            } else if (cmd.equals("±")) {
                if (!currentInput.equals("0")) {
                    if (currentInput.startsWith("-")) {
                        currentInput = currentInput.substring(1);
                    } else {
                        currentInput = "-" + currentInput;
                    }
                    display.setText(currentInput);
                }
            } else if (cmd.equals("%")) {
                try {
                    double val = Double.parseDouble(currentInput);
                    currentInput = String.valueOf(val / 100);
                    display.setText(currentInput);
                } catch (NumberFormatException ex) {
                    display.setText("Error");
                }
            } else if (cmd.equals("÷") || cmd.equals("×") || cmd.equals("–") || cmd.equals("+")) {
                if (!operator.isEmpty()) {
                    calculate();
                } else {
                    result = Double.parseDouble(currentInput);
                }
                operator = cmd;
                currentInput = "0";
            } else if (cmd.equals("=")) {
                calculate();
                operator = "";
                currentInput = String.valueOf(result);
                display.setText(currentInput);
                result = 0;
            }
        }

        private void calculate() {
            try {
                double current = Double.parseDouble(currentInput);
                switch (operator) {
                    case "+": result += current; break;
                    case "–": result -= current; break;
                    case "×": result *= current; break;
                    case "÷":
                        if (current == 0) {
                            display.setText("Error");
                            currentInput = "0";
                            operator = "";
                            result = 0;
                            return;
                        }
                        result /= current;
                        break;
                }
                // Форматирование: убрать лишние нули
                if (result == (long) result) {
                    currentInput = String.valueOf((long) result);
                } else {
                    currentInput = String.valueOf(result);
                }
                display.setText(currentInput);
            } catch (Exception ex) {
                display.setText("Error");
            }
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}