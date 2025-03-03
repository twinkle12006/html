import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FrameDemo1 {
    private JFrame frame;
    private JLabel label;
    private JButton button;
    private JCheckBox checkBox;
    private JRadioButton radioButton;
    private ButtonGroup radioGroup;

    public FrameDemo1() {
        frame = new JFrame("A JFrame Demo");

        // Get the screen size
        Toolkit tk = frame.getToolkit();
        Dimension dim = tk.getScreenSize();
        int width = (int) dim.getWidth();
        int height = (int) dim.getHeight();

        // Set the default close operation
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the frame size to the screen size
        frame.setSize(width, height);

        // Make the frame visible
        frame.setVisible(true);

        // Set the background color of the frame
        frame.getContentPane().setBackground(Color.YELLOW);
        frame.setLayout(null);

        // Create the label and set properties
        label = new JLabel("Hi");
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        label.setForeground(Color.BLACK);
        label.setBounds(100, 250, 100, 30); // Corrected size
        label.setOpaque(true);
        label.setBackground(Color.GREEN);

        // Create the button and set properties
        button = new JButton("Change label color");
        button.setBounds(150, 150, 200, 50);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setBackground(Color.BLUE);
                label.setForeground(Color.WHITE);
            }
        });

        // Create a checkbox
        checkBox = new JCheckBox("Accept Terms and Conditions");
        checkBox.setBounds(150, 300, 250, 30);

        // Create radio buttons and add them to a group
        radioButton = new JRadioButton("Option 1");
        JRadioButton radioButton2 = new JRadioButton("Option 2");
        radioGroup = new ButtonGroup();
        radioGroup.add(radioButton);
        radioGroup.add(radioButton2);

        radioButton.setBounds(150, 350, 100, 30);
        radioButton2.setBounds(150, 400, 100, 30);

        // Add components to the frame
        frame.add(label);
        frame.add(button);
        frame.add(checkBox);
        frame.add(radioButton);
        frame.add(radioButton2);
    }

    // Main method to launch the frame
    public static void main(String[] args) {
        new FrameDemo1();  // Create an instance of the FrameDemo1 class to display the frame
    }
}
