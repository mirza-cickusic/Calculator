
import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Calculator extends JFrame {

    private JTextField ResultTextField;

    private double firstNumber = 0;
    private String operator = "";
    private boolean isNewOperation = true;

    public Calculator() {
        setTitle("Calculator");
        setSize(360, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        setLayout(new BorderLayout(12, 12));
        getContentPane().setBackground(new Color(23, 28, 39));

        ResultTextField = new JTextField("0");
        ResultTextField.setEditable(false);
        ResultTextField.setHorizontalAlignment(JTextField.RIGHT);
        ResultTextField.setFont(new Font("Arial", Font.BOLD, 36));
        ResultTextField.setForeground(Color.WHITE);
        ResultTextField.setBackground(new Color(23, 28, 39));
        ResultTextField.setBorder(BorderFactory.createEmptyBorder(20, 15, 15, 15));

        add(ResultTextField, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBackground(new Color(23, 28, 39));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        String[] buttons = {
                "AC", "±", "%", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ",", "=", " "
        };

        for (String text : buttons) {
            JButton button = new JButton(text);

            button.setFont(new Font("Arial", Font.BOLD, 23));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setOpaque(true);
            button.setForeground(Color.WHITE);
            button.setBackground(new Color(40, 49, 65));
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));

            if (text.equals("AC") || text.equals("±") || text.equals("%")) {
                button.setBackground(new Color(57, 67, 84));
            }

            if (text.matches("[/*+=-]")) {
                button.setBackground(new Color(217, 145, 54));
            }

            if (text.equals(" ")) {
                button.setEnabled(false);
                button.setVisible(false);
            }

            button.addActionListener(e -> handleButton(text));
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
    }

    private void handleButton(String value) {

        if (value.matches("[0-9]")) {
            if (isNewOperation || ResultTextField.getText().equals("0")) {
                ResultTextField.setText(value);
                isNewOperation = false;
            } else {
                ResultTextField.setText(ResultTextField.getText() + value);
            }
        }

        else if (value.equals(",")) {
            if (isNewOperation) {
                ResultTextField.setText("0,");
                isNewOperation = false;
            } else if (!ResultTextField.getText().contains(",")) {
                ResultTextField.setText(ResultTextField.getText() + ",");
            }
        }

        else if (value.equals("AC")) {
            ResultTextField.setText("0");
            firstNumber = 0;
            operator = "";
            isNewOperation = true;
        }

        else if (value.equals("±")) {
            double number = getCurrentNumber();
            ResultTextField.setText(formatNumber(-number));
        }

        else if (value.equals("%")) {
            double number = getCurrentNumber();
            ResultTextField.setText(formatNumber(number / 100));
            isNewOperation = true;
        }

        else if (value.matches("[+\\-*/]")) {
            firstNumber = getCurrentNumber();
            operator = value;
            isNewOperation = true;
        }

        else if (value.equals("=")) {
            calculateResult();
        }
    }

    private double getCurrentNumber() {
        return Double.parseDouble(
                ResultTextField.getText().replace(",", ".")
        );
    }

    private void calculateResult() {
        if (operator.isEmpty()) {
            return;
        }

        double secondNumber = getCurrentNumber();
        double result;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                if (secondNumber == 0) {
                    ResultTextField.setText("Greška");
                    operator = "";
                    isNewOperation = true;
                    return;
                }
                result = firstNumber / secondNumber;
                break;
            default:
                result = 0;
        }

        ResultTextField.setText(formatNumber(result));
        firstNumber = result;
        operator = "";
        isNewOperation = true;
    }

    private String formatNumber(double number) {
        if (Double.isNaN(number) || Double.isInfinite(number)) {
            return "Greška";
        }

        DecimalFormatSymbols symbols =
                new DecimalFormatSymbols(Locale.US);
        symbols.setDecimalSeparator(',');

        DecimalFormat format = new DecimalFormat("0.##########", symbols);
        return format.format(number);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculator calculator = new Calculator();
            calculator.setVisible(true);
        });
    }
}
