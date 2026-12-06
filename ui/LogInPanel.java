package ui;

import javax.swing.*;

import controller.EateryController;

import java.awt.*;
import java.awt.event.*;

public class LogInPanel extends JPanel implements ActionListener {
    private EateryMainFrame mainFrame;
    private EateryController eateryController;

    private JLabel emailLabel;
    private JLabel passwordLabel;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton enterButton;

    private JPanel panel;

    public LogInPanel(EateryMainFrame mainFrame, EateryController eateryController) {
        this.mainFrame = mainFrame;
        this.eateryController = eateryController;
        emailLabel = new JLabel("Enter your email: ");
        passwordLabel = new JLabel("Enter password: ");
        emailField = new JTextField(20);
        passwordField = new JPasswordField(20);
        enterButton = new JButton("Log In");

        enterButton.addActionListener(this);

        emailLabel.setAlignmentX(0.5F);
        emailField.setAlignmentX(0.5F);
        passwordLabel.setAlignmentX(0.5F);
        passwordField.setAlignmentX(0.5F);
        enterButton.setAlignmentX(0.5F);

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(Box.createVerticalStrut(4));
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(Box.createVerticalStrut(8));
        panel.add(enterButton);

        setLayout(new GridBagLayout());
        this.add(panel);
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
