package ui;

import javax.swing.*;

import controller.EateryController;
import java.awt.BorderLayout;

import java.awt.event.*;

public class LogInPanel extends JPanel implements ActionListener {
    private EateryMainFrame mainFrame;
    private EateryController eateryController;

    private JLabel emailLabel;
    private JLabel passwordLabel;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton enterButton;

    public LogInPanel(EateryMainFrame mainFrame, EateryController eateryController) {
        this.mainFrame = mainFrame;
        this.eateryController = eateryController;
        emailLabel = new JLabel("Enter your email: ");
        passwordLabel = new JLabel("Enter password: ");
        emailField = new JTextField(20);
        passwordField = new JPasswordField(20);
        enterButton = new JButton("Log In");

        enterButton.addActionListener(this);

        add(emailLabel, BorderLayout.WEST);
        add(emailField);
        add(passwordLabel, BorderLayout.WEST);
        add(passwordField);
        add(enterButton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == enterButton) {
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (eateryController.logIn(email, password)) {
                mainFrame.showScreen("DASHBOARD");
                System.out.println("Login clicked");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid email or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
            }
        }

    }
}
