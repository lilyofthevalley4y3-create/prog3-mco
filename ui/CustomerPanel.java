package ui;

import controller.OrderController;
import model.Customer;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CustomerPanel extends JPanel implements ActionListener {
    private CustomerMainFrame mainFrame;
    private OrderController orderController;
    private JLabel nameLabel;
    private JTextField nameField;
    private JButton enterButton;

    public CustomerPanel(CustomerMainFrame mainFrame, OrderController orderController) {
        this.mainFrame = mainFrame;
        this.orderController = orderController;
        this.nameLabel = new JLabel("<html>Enter your name<br></html>");
        this.nameLabel.setAlignmentX(0.5F);
        this.nameField = new JTextField(15);
        this.nameField.setAlignmentX(0.5F);
        this.enterButton = new JButton("Enter");
        this.enterButton.setAlignmentX(0.5F);
        this.enterButton.addActionListener(this);
        this.add(this.nameLabel);
        this.add(this.nameField);
        this.add(this.enterButton);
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
