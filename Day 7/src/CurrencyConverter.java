import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CurrencyConverter extends JFrame implements ActionListener {

    private JComboBox<String> fromCurrency, toCurrency;
    private JTextField amountField;
    private JLabel resultLabel;
    private JButton convertButton;

    // Fixed exchange rates (you can adjust these)
    private final double USD_TO_INR = 83.0;
    private final double EUR_TO_INR = 90.0;
    private final double GBP_TO_INR = 104.0;

    public CurrencyConverter() {
        setTitle("💰 Currency Converter");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Currency Converter", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        String[] currencies = {"INR", "USD", "EUR", "GBP"};
        fromCurrency = new JComboBox<>(currencies);
        toCurrency = new JComboBox<>(currencies);

        amountField = new JTextField();
        convertButton = new JButton("Convert");
        convertButton.setBackground(new Color(46, 204, 113));
        convertButton.setForeground(Color.WHITE);
        convertButton.setFont(new Font("Arial", Font.BOLD, 14));
        convertButton.addActionListener(this);

        resultLabel = new JLabel("Result: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        add(title);
        add(new JLabel("Enter amount:", SwingConstants.CENTER));
        add(amountField);
        add(new JLabel("From → To:", SwingConstants.CENTER));

        JPanel currencyPanel = new JPanel();
        currencyPanel.add(fromCurrency);
        currencyPanel.add(new JLabel("→"));
        currencyPanel.add(toCurrency);
        add(currencyPanel);

        add(convertButton);
        add(resultLabel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String from = (String) fromCurrency.getSelectedItem();
            String to = (String) toCurrency.getSelectedItem();

            double inrAmount = convertToINR(amount, from);
            double convertedAmount = convertFromINR(inrAmount, to);

            resultLabel.setText(String.format("Result: %.2f %s", convertedAmount, to));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private double convertToINR(double amount, String from) {
        switch (from) {
            case "USD": return amount * USD_TO_INR;
            case "EUR": return amount * EUR_TO_INR;
            case "GBP": return amount * GBP_TO_INR;
            default: return amount; // INR
        }
    }

    private double convertFromINR(double amount, String to) {
        switch (to) {
            case "USD": return amount / USD_TO_INR;
            case "EUR": return amount / EUR_TO_INR;
            case "GBP": return amount / GBP_TO_INR;
            default: return amount; // INR
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CurrencyConverter().setVisible(true);
        });
    }
}
