
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FoodOrderingSystem implements ActionListener {
    private JFrame frame;
    private JLabel headerLabel, selectedItemsLabel, totalLabel;
    private JCheckBox pizzaCheckBox, burgerCheckBox, rollsCheckBox, beverageCheckBox;
    private JRadioButton dineInRadio, takeAwayRadio, deliveryRadio;
    private JButton orderButton, resetButton;
    private ButtonGroup orderTypeGroup;
    private double total = 0;

    public FoodOrderingSystem() {
        // Frame setup
        frame = new JFrame("Food Ordering System");
        frame.setSize(600, 400);
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Header label
        headerLabel = new JLabel("Welcome to the Food Ordering System");
        headerLabel.setFont(new Font("Verdana", Font.BOLD, 16));
        frame.add(headerLabel);

        // Checkboxes for menu items
        pizzaCheckBox = new JCheckBox("Pizza - $8.99");
        burgerCheckBox = new JCheckBox("Burger - $5.99");
        rollsCheckBox = new JCheckBox("Rolls - $6.49");
        beverageCheckBox = new JCheckBox("Beverage - $2.99");
        for (JCheckBox item : new JCheckBox[]{pizzaCheckBox, burgerCheckBox, rollsCheckBox, beverageCheckBox}) {
            item.setFont(new Font("Verdana", Font.PLAIN, 14));
            frame.add(item);
        }

        // Radio buttons for order type
        dineInRadio = new JRadioButton("Dine-In");
        takeAwayRadio = new JRadioButton("Take-Away");
        deliveryRadio = new JRadioButton("Delivery");
        dineInRadio.setFont(new Font("Verdana", Font.PLAIN, 14));
        takeAwayRadio.setFont(new Font("Verdana", Font.PLAIN, 14));
        deliveryRadio.setFont(new Font("Verdana", Font.PLAIN, 14));
        orderTypeGroup = new ButtonGroup();
        orderTypeGroup.add(dineInRadio);
        orderTypeGroup.add(takeAwayRadio);
        orderTypeGroup.add(deliveryRadio);
        for (JRadioButton option : new JRadioButton[]{dineInRadio, takeAwayRadio, deliveryRadio}) {
            frame.add(option);
        }

        // Buttons
        orderButton = new JButton("Place Order");
        resetButton = new JButton("Reset");
        orderButton.setFont(new Font("Verdana", Font.BOLD, 14));
        resetButton.setFont(new Font("Verdana", Font.BOLD, 14));
        frame.add(orderButton);
        frame.add(resetButton);

        // Labels for output
        selectedItemsLabel = new JLabel("Selected Items: None");
        selectedItemsLabel.setFont(new Font("Verdana", Font.PLAIN, 14));
        totalLabel = new JLabel("Total: $0.00");
        totalLabel.setFont(new Font("Verdana", Font.PLAIN, 14));
        frame.add(selectedItemsLabel);
        frame.add(totalLabel);

        // Button actions
        orderButton.addActionListener(this);
        resetButton.addActionListener(e -> resetOrder());

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        StringBuilder selectedItems = new StringBuilder("Selected Items: ");
        total = 0;

        if (pizzaCheckBox.isSelected()) {
            selectedItems.append("Pizza, ");
            total += 8.99;
        }
        if (burgerCheckBox.isSelected()) {
            selectedItems.append("Burger, ");
            total += 5.99;
        }
        if (rollsCheckBox.isSelected()) {
            selectedItems.append("Rolls, ");
            total += 6.49;
        }
        if (beverageCheckBox.isSelected()) {
            selectedItems.append("Beverage, ");
            total += 2.99;
        }

        String orderType = "";
        if (dineInRadio.isSelected()) orderType = "Dine-In";
        if (takeAwayRadio.isSelected()) orderType = "Take-Away";
        if (deliveryRadio.isSelected()) orderType = "Delivery";

        if (selectedItems.toString().equals("Selected Items: ")) {
            selectedItems.append("None");
        } else {
            selectedItems = new StringBuilder(selectedItems.substring(0, selectedItems.length() - 2));
        }

        selectedItemsLabel.setText(selectedItems.toString());
        totalLabel.setText("Total: $" + String.format("%.2f", total) + (orderType.isEmpty() ? "" : " (" + orderType + ")"));
    }

    private void resetOrder() {
        pizzaCheckBox.setSelected(false);
        burgerCheckBox.setSelected(false);
        rollsCheckBox.setSelected(false);
        beverageCheckBox.setSelected(false);
        orderTypeGroup.clearSelection();
        selectedItemsLabel.setText("Selected Items: None");
        totalLabel.setText("Total: $0.00");
    }

    public static void main(String[] args) {
        new FoodOrderingSystem();
    }
}
