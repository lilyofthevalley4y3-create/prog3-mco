package ui;

import controller.EateryController;
import controller.MenuController;
import controller.OrderController;
import model.Eatery;
import model.MenuItem;
import model.Order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PlaceOrderPanel extends JPanel implements ActionListener {
    private CustomerMainFrame mainFrame;
    private EateryController eateryController;
    private MenuController menuController;
    private OrderController orderController;

    private JComboBox<Eatery> eateryCombo;
    private JButton backButton;

    private DefaultTableModel menuTableModel;
    private JTable menuTable;
    private JButton addButton;

    private DefaultListModel<String> cartModel;
    private JList<String> cartList;
    private JComboBox<String> typeCombo;
    private JLabel totalLabel;
    private JButton removeButton;
    private JButton placeButton;

    private ArrayList<MenuItem> shownItems = new ArrayList<>();
    private ArrayList<MenuItem> cart = new ArrayList<>();
    private boolean updating = false;

    public PlaceOrderPanel(CustomerMainFrame mainFrame, EateryController eateryController,
                           MenuController menuController, OrderController orderController) {
        this.mainFrame = mainFrame;
        this.eateryController = eateryController;
        this.menuController = menuController;
        this.orderController = orderController;

        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel header = new JPanel(new BorderLayout());
        JLabel mainLabel = new JLabel("PLACE ORDER");
        mainLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        eateryCombo = new JComboBox<>();
        eateryCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Eatery) {
                    setText(((Eatery) value).getEateryName());
                }
                return this;
            }
        });
        eateryCombo.addActionListener(this);
        backButton = new JButton("Back");
        backButton.addActionListener(this);

        JPanel headerRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        headerRight.add(new JLabel("Eatery:"));
        headerRight.add(eateryCombo);
        headerRight.add(backButton);
        header.add(mainLabel, BorderLayout.WEST);
        header.add(headerRight, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        String[] menuColumns = {"Item ID", "Name", "Category", "Price", "Discount"};
        menuTableModel = new DefaultTableModel(menuColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        menuTable = new JTable(menuTableModel);
        addButton = new JButton("Add to Cart");
        addButton.addActionListener(this);

        JPanel menuPanel = new JPanel(new BorderLayout(3, 3));
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu"));
        menuPanel.add(new JScrollPane(menuTable), BorderLayout.CENTER);
        JPanel menuButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        menuButtons.add(addButton);
        menuPanel.add(menuButtons, BorderLayout.SOUTH);

        cartModel = new DefaultListModel<>();
        cartList = new JList<>(cartModel);
        typeCombo = new JComboBox<>(new String[]{"Pickup", "Delivery"});
        typeCombo.addActionListener(this);
        totalLabel = new JLabel("Total: 0.00");
        removeButton = new JButton("Remove Selected");
        placeButton = new JButton("Place Order");
        removeButton.addActionListener(this);
        placeButton.addActionListener(this);

        JPanel cartPanel = new JPanel(new BorderLayout(3, 3));
        cartPanel.setBorder(BorderFactory.createTitledBorder("Your Cart"));
        cartPanel.add(new JScrollPane(cartList), BorderLayout.CENTER);
        JPanel cartButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        cartButtons.add(typeCombo);
        cartButtons.add(totalLabel);
        cartButtons.add(removeButton);
        cartButtons.add(placeButton);
        cartPanel.add(cartButtons, BorderLayout.SOUTH);

        JPanel center = new JPanel(new GridLayout(2, 1, 5, 5));
        center.add(menuPanel);
        center.add(cartPanel);
        add(center, BorderLayout.CENTER);

        javax.swing.Timer liveMenuTimer = new javax.swing.Timer(1000, e -> {
            if (isShowing()) {
                int selectedRow = menuTable.getSelectedRow();
                String selectedId = (selectedRow >= 0) ? menuTableModel.getValueAt(selectedRow, 0).toString() : null;

                loadMenu();

                if (selectedId != null) {
                    for (int i = 0; i < menuTableModel.getRowCount(); i++) {
                        if (menuTableModel.getValueAt(i, 0).toString().equals(selectedId)) {
                            menuTable.setRowSelectionInterval(i, i);
                            break;
                        }
                    }
                }
            }
        });
        liveMenuTimer.start();

    }

    public void refresh() {
        updating = true;
        eateryCombo.removeAllItems();
        for (Eatery eatery : eateryController.getEateries()) {
            eateryCombo.addItem(eatery);
        }
        updating = false;

        cart.clear();
        refreshCart();
        loadMenu();
    }

    private void loadMenu() {
        menuTableModel.setRowCount(0);
        shownItems.clear();
        Eatery eatery = (Eatery) eateryCombo.getSelectedItem();
        if (eatery != null) {
            for (MenuItem item : menuController.getMenu(eatery)) {
                if (item.getAvailability()) {
                    shownItems.add(item);
                    menuTableModel.addRow(new Object[]{
                            item.getItemId(),
                            item.getName(),
                            item.getCategory(),
                            String.format("%.2f", item.getDiscountedTotal()),
                            discountText(item)
                    });
                }
            }
        }
    }

    private void refreshCart() {
        cartModel.clear();
        for (MenuItem item : cart) {
            cartModel.addElement(item.getName() + " - " + String.format("%.2f", item.getBasePrice()));
        }
        updateTotal();
    }

    private void updateTotal() {
        double total = 0.0;
        for (MenuItem item : cart) {
            total += item.getBasePrice();
        }
        if (!cart.isEmpty() && "Delivery".equals(typeCombo.getSelectedItem())) {
            total += OrderController.DELIVERY_FEE;
        }
        totalLabel.setText("Total: " + String.format("%.2f", total));
    }

    private String discountText(MenuItem item) {
        String text = "-";
        if (item.getDiscountPercent() > 0) {
            text = String.format("%.0f%% off", item.getDiscountPercent());
        }
        return text;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == eateryCombo) {
            if (!updating) {
                cart.clear();
                refreshCart();
                loadMenu();
            }
        } else if (source == typeCombo) {
            updateTotal();
        } else if (source == addButton) {
            int row = menuTable.getSelectedRow();
            if (row >= 0) {
                cart.add(shownItems.get(row));
                refreshCart();
            } else {
                JOptionPane.showMessageDialog(this, "Select a menu item first.");
            }
        } else if (source == removeButton) {
            int index = cartList.getSelectedIndex();
            if (index >= 0) {
                cart.remove(index);
                refreshCart();
            } else {
                JOptionPane.showMessageDialog(this, "Select a cart item to remove.");
            }
        } else if (source == placeButton) {
            Eatery eatery = (Eatery) eateryCombo.getSelectedItem();
            String type = (String) typeCombo.getSelectedItem();
            Order order = orderController.placeOrder(mainFrame.getCurrentCustomer(), eatery, type, cart);
            if (order != null) {
                JOptionPane.showMessageDialog(this, order.getReceipt(), "Order Placed", JOptionPane.INFORMATION_MESSAGE);
                cart.clear();
                refreshCart();
                mainFrame.showScreen("ORDER DASHBOARD");
            } else {
                JOptionPane.showMessageDialog(this, "Your cart is empty.", "Cannot Place Order", JOptionPane.WARNING_MESSAGE);
            }
        } else if (source == backButton) {
            mainFrame.showScreen("ORDER DASHBOARD");
        }
    }
}
