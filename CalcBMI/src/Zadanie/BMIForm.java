package Zadanie;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.*;
import java.awt.*;

public class BMIForm extends JFrame {
    private JPanel panel1;
    private JTextField weightField;
    private JTextField heightField;
    private JButton calculateButton;
    private JLabel resultLabel;

    BMIForm() {
        setContentPane(panel1);
        setTitle("Kalkulator BMI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        styleComponents();

        setVisible(true);
        weightField.requestFocus();

        calculateButton.addActionListener(e -> calculateBMI());
    }

    private void styleComponents() {
        panel1.setBackground(new Color(30, 34, 45));

        weightField.putClientProperty("JComponent.roundRect", true);
        heightField.putClientProperty("JComponent.roundRect", true);

        weightField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        heightField.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        calculateButton.setText("Oblicz BMI");
        calculateButton.setBackground(new Color(25, 118, 210));
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setFocusPainted(false);
        calculateButton.setFont(new Font("Segoe UI", Font.BOLD, 14));

        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        resultLabel.setForeground(Color.WHITE);
    }

    private void calculateBMI() {
        try {
            double weight = Double.parseDouble(weightField.getText().replace(",", "."));
            double heightCm = Double.parseDouble(heightField.getText().replace(",", "."));

            if (weight <= 0 || heightCm <= 0) {
                resultLabel.setForeground(Color.RED);
                resultLabel.setText("Błąd: wartości muszą być > 0");
                return;
            }

            double heightM = heightCm / 100.0;
            double bmi = weight / (heightM * heightM);

            String status;
            Color color;

            if (bmi < 18.5) {
                status = "Niedowaga";
                color = new Color(255, 193, 7);
            }
            else if (bmi < 25) {
                status = "Waga prawidłowa";
                color = new Color(76, 175, 80);
            }
            else if (bmi < 30) {
                status = "Nadwaga";
                color = new Color(255, 152, 0);
            }
            else {
                status = "Otyłość";
                color = new Color(244, 67, 54);
            }

            resultLabel.setForeground(color);
            resultLabel.setText(String.format("BMI: %.2f (%s)", bmi, status));

        } catch (NumberFormatException ex) {
            resultLabel.setForeground(Color.RED);
            resultLabel.setText("Błąd: wpisz poprawne liczby!");
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new BMIForm());
    }
}