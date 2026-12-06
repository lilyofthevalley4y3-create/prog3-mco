package ui;

import controller.EateryController;
import controller.MenuController;
import controller.OrderController;
import model.Customer;

import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Container;
import javax.swing.JFrame;

public class CustomerMainFrame extends JFrame {
    private CardLayout customerView = new CardLayout();
    private Container container = this.getContentPane();

    private EateryController eateryController;
    private MenuController menuController;
    private OrderController orderController;

    private OrderDashboard orderDashboard;
    private PlaceOrderPanel placeOrderPanel;
    private Customer currentCustomer;

    public CustomerMainFrame(EateryController eateryController, MenuController menuController, OrderController orderController) {
        this.eateryController = eateryController;
        this.menuController = menuController;
        this.orderController = orderController;
        this.container.setLayout(this.customerView);
        this.initialize();


    }

    public void initialize() {
        this.setTitle("DLSU Stationary Eatery Kiosk");
        this.setDefaultCloseOperation(3);
        this.setResizable(false);
        this.setSize(600, 750);
        this.setLocationRelativeTo((Component)null);

        CustomerPanel customerPanel = new CustomerPanel(this, orderController);
        orderDashboard = new OrderDashboard(this, orderController);
        placeOrderPanel = new PlaceOrderPanel(this, eateryController, menuController, orderController);

        this.container.add(customerPanel, "CUSTOMER");
        this.container.add(orderDashboard, "ORDER DASHBOARD");
        this.container.add(placeOrderPanel, "PLACE ORDER");
    }

    public void showScreen(String screenName) {
        if (screenName.equals("ORDER DASHBOARD")) {
            orderDashboard.refresh();
        } else if (screenName.equals("PLACE ORDER")) {
            placeOrderPanel.refresh();
        }
        
        this.customerView.show(this.container, screenName);
    }

    public Customer getCurrentCustomer() {
        return currentCustomer;
    }

    public void setCurrentCustomer(Customer currentCustomer) {
        this.currentCustomer = currentCustomer;
    }

    public void render() {
        this.setVisible(true);
    }
}
