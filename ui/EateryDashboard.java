package ui;

import controller.EateryController;
import controller.OrderController;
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
    
    private DefaultTableModel tableModel;
    private JTable orderTable;
    private JScrollPane scrollPane;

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
        logoutButton = new JButton("Log Out");
        manageMenuButton.addActionListener(this);
        logoutButton.addActionListener(this);

        header.add(leftPanel, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightPanel.add(manageMenuButton);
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
        for (model.Order order : orderController.getOrderList()) {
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

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == manageMenuButton){
            mainFrame.showScreen("MANAGE MENU");
        } else if(e.getSource() == logoutButton){
            mainFrame.showScreen("LOGIN");
        }
    }
}
