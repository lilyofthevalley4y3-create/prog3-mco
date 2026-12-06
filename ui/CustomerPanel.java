package ui;

import controller.OrderController;
import model.Customer;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class CustomerPanel extends JPanel implements ActionListener {
    private CustomerMainFrame mainFrame;
    private OrderController orderController;
    private JLabel nameLabel;
    private JTextField nameField;
    private JButton enterButton;
    private JPanel panel;

    public CustomerPanel(CustomerMainFrame mainFrame, OrderController orderController) {
        this.mainFrame = mainFrame;
        this.orderController = orderController;
        nameLabel = new JLabel("Enter your name");
        nameField = new JTextField(15);
        enterButton = new JButton("Enter");

        nameLabel.setAlignmentX(0.5F);
        nameField.setAlignmentX(0.5F);
        enterButton.setAlignmentX(0.5F);

        enterButton.addActionListener(this);

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(nameLabel);
        panel.add(Box.createVerticalStrut(4));
        panel.add(nameField);
        panel.add(Box.createVerticalStrut(8));
        panel.add(enterButton);

        setLayout(new GridBagLayout());
        this.add(panel);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.enterButton) {
            Customer customer = orderController.createCustomer(nameField.getText());
            if (customer != null) {
                mainFrame.setCurrentCustomer(customer);
                nameField.setText("");
                mainFrame.showScreen("ORDER DASHBOARD");
            } else {
                JOptionPane.showMessageDialog(this, "Please enter your name.", "Missing Name", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
