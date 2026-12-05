package ui;

import javax.swing.*;

import controller.EateryController;
import controller.MenuController;
import controller.OrderController;

import java.awt.*;

public class EateryMainFrame extends JFrame {
    private CardLayout eateryView;
    private Container container;

    private EateryController eateryController;
    private MenuController menuController;
    private OrderController orderController;

    public EateryMainFrame(EateryController eateryController, MenuController menuController, OrderController orderController) {
        this.eateryController = eateryController;
        this.menuController = menuController;
        this.orderController = orderController;
        container = getContentPane();
        eateryView = new CardLayout();
        container.setLayout(eateryView);
        initialize();
    }

    public void initialize() {
        setTitle("Software for Stationary Eatery Kiosk");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(600, 750);
        setLocationRelativeTo(null);

        LogInPanel logInPanel = new LogInPanel(this, eateryController);
        EateryDashboard dashboard = new EateryDashboard(this, eateryController, orderController);
        ManageMenuPanel manageMenu = new ManageMenuPanel(this, eateryController, menuController);

        container.add(logInPanel, "LOGIN");
        container.add(dashboard, "DASHBOARD");
        container.add(manageMenu, "MANAGE MENU");
    }

    public void showScreen(String screenName) {
        eateryView.show(container, screenName);
    }

    public void render() {
        setVisible(true);
    }
}
