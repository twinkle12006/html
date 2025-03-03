import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SwingDemo {
    private JFrame frame;
    private JLabel label;

    public SwingDemo() {
        frame = new JFrame("Swing Components Demo");

        // Fullscreen setup
        Toolkit tk = frame.getToolkit();
        Dimension dim = tk.getScreenSize();
        frame.setSize(dim.width, dim.height);
        frame.setLayout(new FlowLayout());

        // Label with icon
        ImageIcon icon = new ImageIcon("Animated_butterfly.gif");
        label = new JLabel("Welcome!", icon, JLabel.CENTER);
        label.setFont(new Font("Verdana", Font.BOLD, 18));
        label.setForeground(Color.BLUE);
        frame.add(label);

        // Buttons
        JButton b1 = new JButton("Button 1");
        b1.setFont(new Font("Verdana", Font.BOLD, 18));
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Button 1 clicked!");
            }
        });
        frame.add(b1);

        JButton b2 = new JButton("Button 2");
        b2.setFont(new Font("Verdana", Font.BOLD, 18));
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Button 2 clicked!");
            }
        });
        frame.add(b2);

        // Checkboxes
        JCheckBox cb1 = new JCheckBox("Pizza");
        JCheckBox cb2 = new JCheckBox("Burger");
        JCheckBox cb3 = new JCheckBox("Rolls");
        JCheckBox cb4 = new JCheckBox("Beverage");

        cb1.setFont(new Font("Verdana", Font.BOLD, 18));
        cb2.setFont(new Font("Verdana", Font.BOLD, 18));
        cb3.setFont(new Font("Verdana", Font.BOLD, 18));
        cb4.setFont(new Font("Verdana", Font.BOLD, 18));

        frame.add(cb1);
        frame.add(cb2);
        frame.add(cb3);
        frame.add(cb4);

        ItemListener checkboxListener = new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                String message = "Selected: ";
                if (cb1.isSelected()) message += "Pizza ";
                if (cb2.isSelected()) message += "Burger ";
                if (cb3.isSelected()) message += "Rolls ";
                if (cb4.isSelected()) message += "Beverage ";
                label.setText(message.trim());
            }
        };

        cb1.addItemListener(checkboxListener);
        cb2.addItemListener(checkboxListener);
        cb3.addItemListener(checkboxListener);
        cb4.addItemListener(checkboxListener);

        // Radio buttons
        JRadioButton rb1 = new JRadioButton("Pizza");
        JRadioButton rb2 = new JRadioButton("Burger");
        JRadioButton rb3 = new JRadioButton("Rolls");
        JRadioButton rb4 = new JRadioButton("Beverage");

        rb1.setFont(new Font("Verdana", Font.BOLD, 18));
        rb2.setFont(new Font("Verdana", Font.BOLD, 18));
        rb3.setFont(new Font("Verdana", Font.BOLD, 18));
        rb4.setFont(new Font("Verdana", Font.BOLD, 18));

        ButtonGroup group = new ButtonGroup();
        group.add(rb1);
        group.add(rb2);
        group.add(rb3);
        group.add(rb4);

        frame.add(rb1);
        frame.add(rb2);
        frame.add(rb3);
        frame.add(rb4);

        ActionListener radioButtonListener = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Selected: " + e.getActionCommand());
            }
        };

        rb1.addActionListener(radioButtonListener);
        rb2.addActionListener(radioButtonListener);
        rb3.addActionListener(radioButtonListener);
        rb4.addActionListener(radioButtonListener);

        // Frame settings
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new SwingDemo();
    }
}