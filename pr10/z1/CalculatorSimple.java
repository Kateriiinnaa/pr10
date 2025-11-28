package ru.mirea.katerina.pr10.z1;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorSimple extends JFrame {
    private JTextField textField1, textField2;
    private JLabel resultLabel;

    public CalculatorSimple() {
        setTitle("Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 5, 5));
        setSize(300, 250);
        setLocationRelativeTo(null);

        add(new JLabel("Число 1:"));
        textField1 = new JTextField();
        add(textField1);

        add(new JLabel("Число 2:"));
        textField2 = new JTextField();
        add(textField2);

        resultLabel = new JLabel("Результат: ");
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(resultLabel);
        add(new JLabel()); // пустая ячейка

        JButton addButton = new JButton("Сложить (+)");
        JButton subButton = new JButton("Вычесть (–)");
        JButton mulButton = new JButton("Умножить (×)");
        JButton divButton = new JButton("Разделить (÷)");

        add(addButton);
        add(subButton);
        add(mulButton);
        add(divButton);

        // Обработка сложения
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculate('+');
            }
        });

        // Обработка вычитания
        subButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculate('-');
            }
        });

        // Обработка умножения
        mulButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculate('*');
            }
        });

        // Обработка деления
        divButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculate('/');
            }
        });

        setVisible(true);
    }

    private void calculate(char op) {
        try {
            double a = Double.parseDouble(textField1.getText().trim());
            double b = Double.parseDouble(textField2.getText().trim());
            double res = 0;

            switch (op) {
                case '+': res = a + b; break;
                case '-': res = a - b; break;
                case '*': res = a * b; break;
                case '/':
                    if (b == 0) {
                        JOptionPane.showMessageDialog(this, "Деление на ноль невозможно!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    res = a / b;
                    break;
            }
            resultLabel.setText("Результат: " + res);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Введите корректные числа!", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new CalculatorSimple();
    }
}