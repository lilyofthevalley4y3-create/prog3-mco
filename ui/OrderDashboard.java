package ui;

import controller.OrderController;
import model.Customer;
import model.Order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class OrderDashboard extends JPanel implements ActionListener {
    private CustomerMainFrame mainFrame;
    private OrderController orderController;

    private JLabel welcomeLabel;
    private JButton placeOrderButton;
    private JButton refreshButton;
    private JButton exitButton;

    private DefaultTableModel ordersTableModel;
    private JTable ordersTable;

    public OrderDashboard(CustomerMainFrame mainFrame, OrderController orderController) {
        this.mainFrame = mainFrame;
        this.orderController = orderController;

        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel header = new JPanel(new BorderLayout());
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        JLabel mainLabel = new JLabel("ORDER DASHBOARD");
        mainLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        welcomeLabel = new JLabel("Welcome");
        titlePanel.add(mainLabel);
        titlePanel.add(Box.createVerticalStrut(4));
        titlePanel.add(welcomeLabel);

        placeOrderButton = new JButton("Place Order");
        exitButton = new JButton("Exit");
        placeOrderButton.addActionListener(this);
        exitButton.addActionListener(this);

        JPanel headerRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        headerRight.add(placeOrderButton);
        headerRight.add(exitButton);

        header.add(titlePanel, BorderLayout.WEST);
        header.add(headerRight, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        String[] columns = {"Order ID", "Eatery", "Type", "Total", "Status"};
        ordersTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        ordersTable = new JTable(ordersTableModel);

        JPanel ordersPanel = new JPanel(new BorderLayout(3, 3));
        ordersPanel.setBorder(BorderFactory.createTitledBorder("My Orders"));
        ordersPanel.add(new JScrollPane(ordersTable), BorderLayout.CENTER);

        refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(this);
        JPanel ordersButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        ordersButtons.add(refreshButton);
        ordersPanel.add(ordersButtons, BorderLayout.SOUTH);

        add(ordersPanel, BorderLayout.CENTER);

        javax.swing.Timer autoRefreshTimer = new javax.swing.Timer(1500, e -> {
            if (isShowing() && mainFrame.getCurrentCustomer() != null) {
                loadMyOrders();
            }
        });
        autoRefreshTimer.start();
    }

    public void refresh() {
        Customer customer = mainFrame.getCurrentCustomer();
        if (customer != null) {
            welcomeLabel.setText("Welcome, " + customer.getCustomerName());
        }
        loadMyOrders();
    }

    private void loadMyOrders() {
        ordersTableModel.setRowCount(0);
        Customer customer = mainFrame.getCurrentCustomer();
        if (customer != null) {
            for (Order order : orderController.getOrdersByCustomer(customer.getCustomerId())) {
                String eateryName = "";
                if (order.getEatery() != null) {
                    eateryName = order.getEatery().getEateryName();
                }
                String status = "";
                if (order.getCurrentStage() != null) {
                    status = order.getCurrentStage().getOrderStageName();
                }
                ordersTableModel.addRow(new Object[]{
                        order.getOrderId(),
                        eateryName,
                        order.getOrderType(),
                        String.format("%.2f", order.computeTotal()),
                        status
                });
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == placeOrderButton) {
            mainFrame.showScreen("PLACE ORDER");
        } else if (e.getSource() == refreshButton) {
            loadMyOrders();
        } else if (e.getSource() == exitButton) {
            mainFrame.setCurrentCustomer(null);
            mainFrame.showScreen("CUSTOMER");
        }
    }
}
