import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KeyEventDemo {
    private String msg = "";
    private String state = "";

    public KeyEventDemo() {
        // Creating a JFrame (no need to extend Frame)
        JFrame frame = new JFrame("Key Event Demo");
        frame.setSize(600, 400);
        frame.setFont(new Font("Dialog", Font.BOLD, 24));

        // Adding KeyListener using an anonymous class
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent ke) {
                state = "Key Down";
                frame.repaint();  // Trigger repaint to update the GUI
            }

            @Override
            public void keyReleased(KeyEvent ke) {
                state = "Key Up";
                frame.repaint();  // Trigger repaint to update the GUI
            }

            @Override
            public void keyTyped(KeyEvent ke) {
                msg += ke.getKeyChar();
                frame.repaint();  // Trigger repaint to update the GUI
            }
        });

        // Adding WindowListener using an anonymous class
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        // Setting the layout and making the frame visible
        frame.setLayout(null);  // Use null layout to place components freely
        frame.setVisible(true);

        // Set the frame focusable so that key events are captured
        frame.setFocusable(true);
        frame.requestFocus();
    }

    // Overriding paint method for custom drawing
    public void paint(Graphics g) {
        // Draw the message and the state of the key press
        g.drawString(msg, 20, 100);
        g.drawString(state, 20, 50);
    }

    public static void main(String[] args) {
        // Start the application
        new KeyEventDemo();
    }
}
