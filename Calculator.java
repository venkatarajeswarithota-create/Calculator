
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField display;
    double num1, num2;
    String operator = "";

    Calculator() {
        setTitle("My Calculator");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 8, 8));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 22));
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String value = e.getActionCommand();

        if (value.matches("[0-9]")) {
            display.setText(display.getText() + value);
        }
        else if (value.equals("C")) {
            display.setText("");
            num1 = 0;
            num2 = 0;
            operator = "";
        }
        else if (value.equals("=")) {
            try {
                num2 = Double.parseDouble(display.getText());

                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/":
                        if (num2 == 0) {
                            display.setText("Cannot divide by zero");
                            operator = "";
                            return;
                        }
                        result = num1 / num2;
                        break;
                }

                display.setText(String.valueOf(result));
                operator = "";

            } catch (Exception ex) {
                display.setText("Invalid Input");
            }
        }
        else {
            try {
                num1 = Double.parseDouble(display.getText());
                operator = value;
                display.setText("");
            } catch (Exception ex) {
                display.setText("");
            }
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
