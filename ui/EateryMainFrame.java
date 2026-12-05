package ui;

import javax.swing.JFrame; 
import javax.swing.JPanel; 
import javax.swing.JLabel; 
import javax.swing.JTextField; 
import javax.swing.JButton; 

import java.awt.BorderLayout;

public class EateryMainFrame extends JFrame {
    private JFrame frame;
    private JPanel panel;
    private JLabel label;
    private JTextField textfield;
    private JButton button;

    public EateryMainFrame(){
        initialize();
    }
    
    public void initialize(){
        frame = new JFrame();
        frame.setTitle("Software for Stationary Eatery Kiosk");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setSize(420, 420);
        
        panel = new JPanel();
        label = new JLabel("Enter your name");
        textfield = new JTextField(20);
        button = new JButton("Save");

        panel.add(label);
        panel.add(textfield);
        panel.add(button);

        frame.add(panel, BorderLayout.CENTER);
    }

    public void render(){
        this.frame.setVisible(true);
    }
}


