import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUIApp {
    private JFrame frame;
    private JLabel label;
    private JTextArea textArea;
    private JCheckBox pizza, burger, beverage;
    private JRadioButton option1, option2;
    private JButton button1, button2;

    public GUIApp() {
        // Frame setup
        frame = new JFrame("Beginner-Friendly GUI App");
        frame.setLayout(new FlowLayout());
        frame.getContentPane().setBackground(new Color(230, 240, 255)); // Light blue background
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null); // Center the frame on the screen

        // Label setup
        label = new JLabel("Interact with the components below:");
        label.setFont(new Font("Verdana", Font.BOLD, 16));
        label.setForeground(Color.DARK_GRAY); // Label color
        frame.add(label);

        // TextArea setup
        textArea = new JTextArea(10, 30);
        textArea.setFont(new Font("Verdana", Font.PLAIN, 14));
        textArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        textArea.setEditable(false);
        frame.add(new JScrollPane(textArea));

        // Buttons setup
        button1 = new JButton("Generate Bill");
        button2 = new JButton("Clear Bill");
        button1.setFont(new Font("Verdana", Font.BOLD, 14));
        button2.setFont(new Font("Verdana", Font.BOLD, 14));
        button1.setBackground(Color.GREEN);
        button2.setBackground(Color.RED);
        button1.setForeground(Color.WHITE);
        button2.setForeground(Color.WHITE);
        frame.add(button1);
        frame.add(button2);

        // Checkboxes setup
        pizza = new JCheckBox("Pizza - $10");
        burger = new JCheckBox("Burger - $5");
        beverage = new JCheckBox("Beverage - $3");
        pizza.setFont(new Font("Verdana", Font.BOLD, 14));
        burger.setFont(new Font("Verdana", Font.BOLD, 14));
        beverage.setFont(new Font("Verdana", Font.BOLD, 14));
        pizza.setBackground(new Color(230, 240, 255)); // Match background
        burger.setBackground(new Color(230, 240, 255));
        beverage.setBackground(new Color(230, 240, 255));
        frame.add(pizza);
        frame.add(burger);
        frame.add(beverage);

        // RadioButtons setup
        option1 = new JRadioButton("Option 1 - $15");
        option2 = new JRadioButton("Option 2 - $12");
        ButtonGroup group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        option1.setFont(new Font("Verdana", Font.BOLD, 14));
        option2.setFont(new Font("Verdana", Font.BOLD, 14));
        option1.setBackground(new Color(230, 240, 255));
        option2.setBackground(new Color(230, 240, 255));
        frame.add(option1);
        frame.add(option2);

        // Button actions
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generateBill();
            }
        });

        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.setText(""); // Clear the bill
            }
        });

        // Frame setup
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // Method to generate the bill
    private void generateBill() {
        StringBuilder bill = new StringBuilder("----------- BILL -----------\n");
        int total = 0;

        // Add selected items to the bill
        if (pizza.isSelected()) {
            bill.append("Pizza: $10\n");
            total += 10;
        }
        if (burger.isSelected()) {
            bill.append("Burger: $5\n");
            total += 5;
        }
        if (beverage.isSelected()) {
            bill.append("Beverage: $3\n");
            total += 3;
        }

        // Add selected radio button to the bill
        if (option1.isSelected()) {
            bill.append("Option 1: $15\n");
            total += 15;
        } else if (option2.isSelected()) {
            bill.append("Option 2: $12\n");
            total += 12;
        }

        bill.append("----------------------------\n");
        bill.append("Total: $").append(total).append("\n");

        // Display the bill in the text area
        textArea.setText(bill.toString());
    }

    public static void main(String[] args) {
        new GUIApp();
    }
}
