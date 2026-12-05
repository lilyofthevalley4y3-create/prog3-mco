package ui;

import javax.swing.*;
import java.awt.*;

public class EateryMainFrame extends JFrame {
    private CardLayout eateryView;
    private Container container;

    public EateryMainFrame() {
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

        LogInPanel logInPanel = new LogInPanel(this);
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
