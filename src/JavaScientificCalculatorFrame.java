import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;


public class JavaScientificCalculatorFrame extends JFrame {
    private JPanel panel;
    private JTextField textField;
    private JavaScientificCalculator calculator;
    private StringBuilder input;
    private Random rand;


    public JavaScientificCalculatorFrame() {
        super("Scientific Calculator");
        calculator = new JavaScientificCalculator();
        input = new StringBuilder();
        rand = new Random();
        setLayout(new BorderLayout());


        textField = new JTextField();
        textField.setBackground(new Color(30, 30, 30));
        textField.setFont(new Font("SansSerif", Font.BOLD, 80));
        textField.setForeground(Color.WHITE);
        textField.setHorizontalAlignment(JTextField.RIGHT);
        textField.setEditable(false);
        textField.setPreferredSize(new Dimension(80, 150));
        add(textField, BorderLayout.NORTH);


        panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(45, 45, 45));
        GridBagConstraints GBC = new GridBagConstraints();
        GBC.fill = GridBagConstraints.BOTH;
        GBC.weightx = 1.0;
        GBC.weighty = 1.0;

        String[] buttons = {"(", ")", "mc", "m+", "m-", "mr", "C", "±", "%", "÷",
                "2ⁿᵈ", "x²", "x³", "xʸ", "eˣ", "10ˣ", "7", "8", "9", "*",
                "1/x", "²√x", "³√x", "ʸ√x", "ln", "log10", "4", "5", "6", "-",
                "x!", "sin", "cos", "tan", "e", "EE", "1", "2", "3", "+",
                "Rad", "sinh", "cosh", "tanh", "π", "Rand", "0", ".", "="
        };
        int row = 0, col = 0;
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("SansSerif", Font.BOLD, 20));
            button.setForeground(Color.WHITE);
            button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            button.addActionListener(new ButtonClickListener());

            GBC.gridy = row;
            GBC.gridx = col;
            if (text.equals("0")) {
                GBC.gridwidth = 2;
                col++;
            } else {
                GBC.gridwidth = 1;
            }
            panel.add(button, GBC);
            col++;
            if (col == 10) {
                col = 0;
                row++;
            }

            if (text.matches("[0-9.]")) {
                button.setBackground(Color.gray.darker());
            } else if (text.matches("[+\\-*÷=]")) {
                button.setBackground(new Color(255,140,0));
            } else {
                button.setBackground(new Color(60,60,60));
            }

        }
        add(panel, BorderLayout.CENTER);
    }
    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            switch (command) {
                case "C":
                    input.setLength(0);
                    break;
                case "=":
                    try {
                        double result = calculator.evaluateExpression(input.toString());
                        input.setLength(0);
                        input.append(result);
                    } catch (Exception ex) {
                        input.setLength(0);
                        input.append(ex.getMessage());
                    }
                    break;
                case "±":
                    if (input.length() > 0 && input.charAt(0) == '-') {
                        input.deleteCharAt(0);
                    } else {
                        input.insert(0, '-');
                    }
                    break;
                case "Rand":
                    input.append(rand.nextDouble());
                    break;
                case "eˣ":
                    input.append("eˣ(");
                    break;


                case "sin":
                case "cos":
                case "tan":
                case "sinh":
                case "cosh":
                case "tanh":
                case "ln":
                case "log10":
                case "10ˣ":
                case "1/x" :
                case"²√x" :
                case"³√x" :
                case "x²":
                case "x!":
                case "x³":
                case "xʸ":
                case "ʸ√x" :
                    input.append(command).append("("); // Append function name and open parenthesis
                    break;
                default:
                    input.append(command);
                    break;
            }
            textField.setText(input.toString());
        }
    }}