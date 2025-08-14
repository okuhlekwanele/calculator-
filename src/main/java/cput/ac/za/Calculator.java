package cput.ac.za;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {
    private JTextField display;
    private double num1 = 0, num2 = 0;
    private char operator = ' ';
    private boolean isOperatorClicked = false;

    public Calculator() {
        setTitle("Java Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // Display Field
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(new Color(210, 255, 210)); // light green
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(display, BorderLayout.NORTH);

        // Buttons Panel
        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));
        panel.setBackground(Color.decode("#f0f0f0"));
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "C"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setFocusPainted(false);

            // Style based on type
            if (text.matches("[0-9\\.]")) { // Numbers
                button.setBackground(new Color(240, 240, 240));
            } else if (text.equals("C")) { // Clear
                button.setBackground(new Color(255, 102, 102)); // red
                button.setForeground(Color.WHITE);
            } else if (text.equals("=")) { // Equals
                button.setBackground(new Color(102, 178, 255)); // blue
                button.setForeground(Color.WHITE);
            } else { // Operators
                button.setBackground(new Color(153, 204, 255)); // lighter blue
            }

            button.addActionListener(this);
            panel.add(button);
        }

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(panel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if ((command.charAt(0) >= '0' && command.charAt(0) <= '9') || command.equals(".")) {
            if (isOperatorClicked) {
                display.setText("");
                isOperatorClicked = false;
            }
            display.setText(display.getText() + command);
        } else if (command.equals("C")) {
            display.setText("");
            num1 = num2 = 0;
            operator = ' ';
        } else if (command.equals("=")) {
            try {
                num2 = Double.parseDouble(display.getText());
                double result = 0;
                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/':
                        if (num2 == 0) {
                            display.setText("Error: Divide by 0");
                            return;
                        } else {
                            result = num1 / num2;
                        }
                        break;
                }
                display.setText(String.valueOf(result));
            } catch (Exception ex) {
                display.setText("Invalid Input");
            }
        } else {
            try {
                num1 = Double.parseDouble(display.getText());
                operator = command.charAt(0);
                isOperatorClicked = true;
            } catch (Exception ex) {
                display.setText("Invalid Input");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculator calc = new Calculator();
            calc.getContentPane().setBackground(Color.WHITE);
            calc.setVisible(true);
        });
    }
}
