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
        setSize(420, 500);
        setLocationRelativeTo(null);

        LogInPanel logInPanel = new LogInPanel(this, eateryController);
        EateryDashboard dashboard = new EateryDashboard(this);

        container.add(logInPanel, "LOGIN");
        container.add(dashboard, "DASHBOARD");
    }

    public void showScreen(String screenName) {
        eateryView.show(container, screenName);
    }

    public void render() {
        setVisible(true);
    }
}
