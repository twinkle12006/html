import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UnifiedGUIApp {

    private JFrame frame;
    private JLabel label;
    private JButton b1, b2;
    private JCheckBox c1, c2, c3, c4;
    private JRadioButton r1, r2, r3, r4;
    private JComboBox<String> comboBox;
    private JList<String> list;
    private JTextField textField;
    private JTextArea textArea;
    private String message = " ";

    public UnifiedGUIApp() {
        frame = new JFrame("Unified GUI Example");

        // Fullscreen setup
        Toolkit tk = frame.getToolkit();
        Dimension dim = tk.getScreenSize();
        int width = (int) dim.getWidth();
        int height = (int) dim.getHeight();
        frame.setSize(width, height);

        // FlowLayout for simplicity
        frame.setLayout(new FlowLayout());

        // Label Component
        label = new JLabel("A Butterfly");
       
    
        label.setFont(new Font("Verdana", Font.BOLD, 18));
        label.setBackground(Color.YELLOW);
        frame.add(label);
label.setLocation(700,90);
        // Button Components
        b1 = new JButton("The First Button");
        b1.setFont(new Font("Verdana", Font.BOLD, 18));
		b1.setLocation(775,300);
        frame.add(b1);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                label.setText(b1.getText() + " is pressed!");
            }
        });

        b2 = new JButton("The Second Button");
        b2.setFont(new Font("Verdana", Font.BOLD, 18));
		b2.setLocation(700,300);
        frame.add(b2);

        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                label.setText(b2.getText() + " is pressed!");
            }
        });

        // CheckBox Components
        c1 = new JCheckBox("Pizza");
        c1.addItemListener(this::itemStateChanged);
        c1.setFont(new Font("Verdana", Font.BOLD, 18));
        frame.add(c1);

        c2 = new JCheckBox("Burger");
        c2.addItemListener(this::itemStateChanged);
        c2.setFont(new Font("Verdana", Font.BOLD, 18));
        frame.add(c2);

        c3 = new JCheckBox("Rolls");
        c3.addItemListener(this::itemStateChanged);
        c3.setFont(new Font("Verdana", Font.BOLD, 18));
        frame.add(c3);

        c4 = new JCheckBox("Beverage");
        c4.addItemListener(this::itemStateChanged);
        c4.setFont(new Font("Verdana", Font.BOLD, 18));
        frame.add(c4);

        // RadioButton Components
        r1 = new JRadioButton("Pizza");
        r1.addActionListener(this::actionPerformed);
        r1.setFont(new Font("Verdana", Font.BOLD, 18));
        frame.add(r1);

        r2 = new JRadioButton("Burger");
        r2.addActionListener(this::actionPerformed);
        r2.setFont(new Font("Verdana", Font.BOLD, 18));
        frame.add(r2);

        r3 = new JRadioButton("Rolls");
        r3.addActionListener(this::actionPerformed);
        r3.setFont(new Font("Verdana", Font.BOLD, 18));
        frame.add(r3);

        r4 = new JRadioButton("Beverage");
        r4.addActionListener(this::actionPerformed);
        r4.setFont(new Font("Verdana", Font.BOLD, 18));
        frame.add(r4);

        // Group radio buttons
        ButtonGroup radioGroup = new ButtonGroup();
        radioGroup.add(r1);
        radioGroup.add(r2);
        radioGroup.add(r3);
        radioGroup.add(r4);

        // ComboBox Component
        comboBox = new JComboBox<>();
        comboBox.addItem("Banana");
        comboBox.addItem("Apple");
        comboBox.addItem("Orange");
        comboBox.addItem("Grape");
        comboBox.addItem("Mango");
        comboBox.addItem("Pineapple");
        comboBox.addActionListener(this::comboBoxAction);
        frame.add(comboBox);

        // List Component
        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August",
                "September", "October", "November", "December"};
        list = new JList<>(months);
        list.addListSelectionListener(e -> listSelectionChanged());
        frame.add(list);

        // TextField and TextArea Components
        textField = new JTextField(25);
        textField.setFont(new Font("Verdana", Font.BOLD, 18));
        frame.add(textField);

        textArea = new JTextArea(20, 15);
        textArea.setFont(new Font("Verdana", Font.BOLD, 18));
        frame.add(textArea);

        // Display Button
        JButton displayButton = new JButton("Display Text");
        displayButton.addActionListener(this::displayText);
        frame.add(displayButton);

        // Label for text display
        JLabel outputLabel = new JLabel("Output will be displayed here.");
        outputLabel.setFont(new Font("Verdana", Font.BOLD, 18));
        outputLabel.setForeground(Color.RED);
        frame.add(outputLabel);

        // Set up frame
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private void itemStateChanged(ItemEvent e) {
        message = "Selected items: ";
        if (c1.isSelected()) message += c1.getText() + " ";
        if (c2.isSelected()) message += c2.getText() + " ";
        if (c3.isSelected()) message += c3.getText() + " ";
        if (c4.isSelected()) message += c4.getText() + " ";
        label.setText(message);
    }

    private void actionPerformed(ActionEvent e) {
        label.setText(e.getActionCommand());
    }

    private void comboBoxAction(ActionEvent e) {
        label.setText((String) comboBox.getSelectedItem());
    }

    private void listSelectionChanged() {
        String selectedMonth = list.getSelectedValue();
        label.setText("Selected Month: " + selectedMonth);
    }

    private void displayText(ActionEvent e) {
        String text = "TextField: " + textField.getText() + "\n" + "TextArea: " + textArea.getText();
        label.setText(text);
    }

    public static void main(String[] args) {
        new UnifiedGUIApp();
    }
}