package ui;

import controller.EateryController;
import controller.OrderController;
import model.Order;
import model.OrderStage;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.event.*;
import java.awt.*;

public class EateryDashboard extends JPanel implements ActionListener {
    private EateryMainFrame mainFrame;
    private EateryController eateryController;
    private OrderController orderController;

    private JPanel leftPanel = new JPanel();
    private JPanel header;
    private JLabel mainLabel;
    private JLabel name;
    private JLabel roleLabel;
    private JButton manageMenuButton;
    private JButton logoutButton;
    private JButton manageIngredientsButton;

    private DefaultTableModel tableModel;
    private JTable orderTable;
    private JScrollPane scrollPane;

    private JComboBox<String> stageCombo;
    private JButton updateStatusButton;
    private JButton refreshButton;

    public EateryDashboard(EateryMainFrame mainFrame, EateryController eateryController, OrderController orderController) {
        this.mainFrame = mainFrame;
        this.eateryController = eateryController;
        this.orderController = orderController;

        setLayout(new BorderLayout());
        header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        mainLabel = new JLabel("DASHBOARD");
        mainLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        name = new JLabel();
        roleLabel = new JLabel();

        leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.add(mainLabel);
        leftPanel.add(Box.createVerticalStrut(4));
        leftPanel.add(name);
        leftPanel.add(roleLabel);

        manageMenuButton = new JButton("Manage Menu");
        manageIngredientsButton = new JButton("Manage Ingredients");
        logoutButton = new JButton("Log Out");
        manageMenuButton.addActionListener(this);
        manageIngredientsButton.addActionListener(this);
        logoutButton.addActionListener(this);

        header.add(leftPanel, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightPanel.add(manageMenuButton);
        rightPanel.add(manageIngredientsButton);
        rightPanel.add(logoutButton);

        header.add(leftPanel, BorderLayout.WEST);
        header.add(rightPanel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        String[] columns = {"Order ID", "Customer", "Order Type", "Total Amount", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        orderTable = new JTable(tableModel);
        scrollPane = new JScrollPane(orderTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        add(scrollPane, BorderLayout.CENTER);

        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        statusPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 15, 20));
        stageCombo = new JComboBox<>();
        for (OrderStage stage : orderController.getStages()) {
            stageCombo.addItem(stage.getOrderStageName());
        }
        updateStatusButton = new JButton("Update Status");
        refreshButton = new JButton("Refresh");
        updateStatusButton.addActionListener(this);
        refreshButton.addActionListener(this);
        statusPanel.add(new JLabel("Set selected order to:"));
        statusPanel.add(stageCombo);
        statusPanel.add(updateStatusButton);
        statusPanel.add(refreshButton);
        add(statusPanel, BorderLayout.SOUTH);

        orderTable.getSelectionModel().addListSelectionListener(e -> {
            int row = orderTable.getSelectedRow();
            if (row >= 0) {
                stageCombo.setSelectedItem(tableModel.getValueAt(row, 4).toString());
            }
        });

        javax.swing.Timer autoRefreshTimer = new javax.swing.Timer(1500, e -> {
            if (isShowing() && eateryController.getAccount() != null) {
                loadOrders();
            }
        });
        autoRefreshTimer.start();
    }

    public void refreshUserInfo() {
        if (eateryController.getAccount() != null) {
            String fullName = eateryController.getAccount().getFirstName() + " " + eateryController.getAccount().getLastName();
            name.setText("Welcome, " + fullName);
            String role = eateryController.getAccount().getRole().toString();
            roleLabel.setText(role);
        }
        loadOrders();
    }

    public void loadOrders() {
        tableModel.setRowCount(0);
        String eateryId = eateryController.getAccount().getEateryId();
        for (model.Order order : orderController.getOrderList(eateryId)) {
            String customerName = "";
            if (order.getCustomer() != null) {
                customerName = order.getCustomer().getCustomerName();
            }

            String status = "";
            if (order.getCurrentStage() != null) {
                status = order.getCurrentStage().getOrderStageName();
            }

            tableModel.addRow(new Object[]{
                    order.getOrderId(),
                    customerName,
                    order.getOrderType(),
                    String.format("%.2f", order.computeTotal()),
                    status
            });
        }
    }

    private void updateSelectedOrderStatus() {
        int row = orderTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select an order first.");
        } else {
            String orderId = tableModel.getValueAt(row, 0).toString();
            Order order = orderController.getOrder(orderId);
            OrderStage stage = orderController.getStage((String) stageCombo.getSelectedItem());
            if (orderController.updateStage(order, stage)) {
                JOptionPane.showMessageDialog(this, "Order " + orderId + " is now " + stage.getOrderStageName() + ".");
                loadOrders();
            } else {
                JOptionPane.showMessageDialog(this, "Could not update the order.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == manageMenuButton){
            mainFrame.showScreen("MANAGE MENU");
        } else if (e.getSource() == manageIngredientsButton) {
            mainFrame.showScreen("MANAGE INGREDIENTS");
        } else if(e.getSource() == logoutButton){
            mainFrame.showScreen("LOGIN");
        } else if(e.getSource() == updateStatusButton){
            updateSelectedOrderStatus();
        } else if(e.getSource() == refreshButton){
            loadOrders();
        }
    }
}
