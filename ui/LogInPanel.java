package ui;

import javax.swing.*;
import java.awt.event.*;

public class LogInPanel extends JPanel implements ActionListener {
    private EateryMainFrame mainFrame;
    private JLabel emailLabel;
    private JLabel passwordLabel;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton enterButton;

    public LogInPanel(EateryMainFrame mainFrame) {
        this.mainFrame = mainFrame;

        emailLabel = new JLabel("Enter your email: ");
        passwordLabel = new JLabel("Enter password: ");
        emailField = new JTextField(20);
        passwordField = new JPasswordField(20);
        enterButton = new JButton("Log In");

        enterButton.addActionListener(this);

        add(emailLabel);
        add(emailField);
        add(passwordLabel);
        add(passwordField);
        add(enterButton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == enterButton) {
            mainFrame.showScreen("DASHBOARD");
            System.out.println("Login clicked");
        }
    }
}
