import javax.swing.*;
import java.awt.*;

public class CalculatorGui {

    public static void main(String[] args) {

        CalculatorLogic cl = new CalculatorLogic();

        // Main window
        JFrame frame = new JFrame("My Calculator");

        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(5, 2, 10, 10));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Input fields
        JLabel firstLabel = new JLabel("First Number:");
        JTextField firstField = new JTextField();

        JLabel secondLabel = new JLabel("Second Number:");
        JTextField secondField = new JTextField();

        // Operation selection
        JLabel operationLabel = new JLabel("Operation:");

        String[] operations = {"+", "-", "*", "/", "%"};

        JComboBox<String> operationBox =
                new JComboBox<>(operations);

        // Buttons
        JButton calculateButton = new JButton("Calculate");
        JButton clearButton = new JButton("Clear");

        // Result
        JLabel resultLabel = new JLabel("Result:");
        JLabel resultValue = new JLabel("");

        // Add components
        frame.add(firstLabel);
        frame.add(firstField);

        frame.add(secondLabel);
        frame.add(secondField);

        frame.add(operationLabel);
        frame.add(operationBox);

        frame.add(calculateButton);
        frame.add(clearButton);

        frame.add(resultLabel);
        frame.add(resultValue);

        // Calculate button
        calculateButton.addActionListener(e -> {

            try {
                double a = Double.parseDouble(firstField.getText());

                String choice = (String) operationBox.getSelectedItem();

                double result = 0;

                if (choice.equals("%")) {

                    result = cl.percentage(a);

                } else {

                    double b = Double.parseDouble(secondField.getText());

                    if (choice.equals("+")) {
                        result = cl.add(a, b);
                    }
                    else if (choice.equals("-")) {
                        result = cl.substract(a, b);
                    }
                    else if (choice.equals("*")) {
                        result = cl.multiply(a, b);
                    }
                    else if (choice.equals("/")) {

                        if (b == 0) {
                            JOptionPane.showMessageDialog(frame,
                                    "Cannot divide by zero!");
                            return;
                        }

                        result = cl.division(a, b);
                    }
                }

                resultValue.setText(String.valueOf(result));

            }
            catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(frame,
                        "Please enter valid numbers!");

            }
        });

        // Clear button
        clearButton.addActionListener(e -> {

            firstField.setText("");
            secondField.setText("");
            resultValue.setText("");

        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}