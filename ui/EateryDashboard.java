package ui;

import controller.EateryController;
import controller.OrderController;
import javax.swing.*;
import java.awt.event.*;

public class EateryDashboard extends JPanel implements ActionListener {
    private EateryMainFrame mainFrame;
    private EateryController eateryController;
    private OrderController orderController;

    private JLabel mainLabel;
    private JButton manageMenuButton;
    private JButton logoutButton;

    public EateryDashboard(EateryMainFrame mainFrame, EateryController eateryController, OrderController orderController) {
        this.mainFrame = mainFrame;
        this.eateryController = eateryController;
        this.orderController = orderController;
        mainLabel = new JLabel("DASHBOARD");
        manageMenuButton = new JButton("Manage Menu");

        manageMenuButton.addActionListener(this);

        add(mainLabel);
        add(manageMenuButton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == manageMenuButton){
            mainFrame.showScreen("MANAGE MENU");
        } else if(e.getSource() == logoutButton){
            mainFrame.showScreen("LOGIN");
        }
    }
}
