
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TemperatureConverter extends JFrame implements ActionListener {

    JTextField inputField;
    JLabel resultLabel;
    JButton cToFButton, fToCButton, clearButton;

    public TemperatureConverter() {

        setTitle("Temperature Converter");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(5, 1, 10, 10));

        JLabel titleLabel = new JLabel(
                "Temperature Converter", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        inputField = new JTextField();
        inputField.setHorizontalAlignment(JTextField.CENTER);

        JPanel buttonPanel = new JPanel();

        cToFButton = new JButton("C to F");
        fToCButton = new JButton("F to C");
        clearButton = new JButton("Clear");

        buttonPanel.add(cToFButton);
        buttonPanel.add(fToCButton);
        buttonPanel.add(clearButton);

        resultLabel = new JLabel("Result will appear here",
                JLabel.CENTER);

        add(titleLabel);
        add(new JLabel("Enter Temperature:", JLabel.CENTER));
        add(inputField);
        add(buttonPanel);
        add(resultLabel);

        cToFButton.addActionListener(this);
        fToCButton.addActionListener(this);
        clearButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == clearButton) {
            inputField.setText("");
            resultLabel.setText("Result will appear here");
            return;
        }

        String input = inputField.getText().trim();

        if (input.isEmpty()) {
            resultLabel.setText("Please enter a temperature.");
            return;
        }

        try {
            double temperature = Double.parseDouble(input);
            double result;

            if (e.getSource() == cToFButton) {
                result = (temperature * 9 / 5) + 32;
                resultLabel.setText(
                        String.format("%.2f °F", result));

            } else if (e.getSource() == fToCButton) {
                result = (temperature - 32) * 5 / 9;
                resultLabel.setText(
                        String.format("%.2f °C", result));
            }

        } catch (NumberFormatException ex) {
            resultLabel.setText("Invalid input! Enter a numeric value.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TemperatureConverter::new);
    }
}
