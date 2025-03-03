import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class UIComponentsDemo {
    private JFrame frame;
    private JButton btn1, btn2, btn3;
    private JCheckBox chk1, chk2;
    private JRadioButton rbtn1, rbtn2;
    private ButtonGroup radioGroup;
    private JLabel label;
    private JTextField textField;

    public UIComponentsDemo() {
        frame = new JFrame("UI Components Demo");
        frame.setLayout(new FlowLayout());
        frame.setSize(500, 400);

        // Text Field
        textField = new JTextField(20);
        textField.setFont(new Font("Verdana", Font.PLAIN, 16));
        frame.add(textField);

        // Buttons
        btn1 = new JButton("Button 1");
        btn2 = new JButton("Button 2");
        btn3 = new JButton("Button 3");

        frame.add(btn1);
        frame.add(btn2);
        frame.add(btn3);

        // Checkboxes
        chk1 = new JCheckBox("Option 1");
        chk2 = new JCheckBox("Option 2");

        frame.add(chk1);
        frame.add(chk2);

        // Radio Buttons
        rbtn1 = new JRadioButton("Choice A");
        rbtn2 = new JRadioButton("Choice B");
        radioGroup = new ButtonGroup();
        radioGroup.add(rbtn1);
        radioGroup.add(rbtn2);

        frame.add(rbtn1);
        frame.add(rbtn2);

        // Label
        label = new JLabel("Perform actions and see results here!");
        label.setFont(new Font("Verdana", Font.BOLD, 14));
        label.setForeground(Color.BLUE);
        frame.add(label);

        // Adding action listeners using anonymous classes
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Button 1 Clicked!");
            }
        });

        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Button 2 Clicked!");
            }
        });

        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Button 3 Clicked!");
            }
        });

        chk1.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                label.setText(chk1.isSelected() ? "Option 1 Selected" : "Option 1 Deselected");
            }
        });

        chk2.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                label.setText(chk2.isSelected() ? "Option 2 Selected" : "Option 2 Deselected");
            }
        });

        rbtn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Choice A Selected");
            }
        });

        rbtn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Choice B Selected");
            }
        });

        textField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Text Entered: " + textField.getText());
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new UIComponentsDemo();
    }
}