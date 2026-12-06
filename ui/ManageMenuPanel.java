package ui;

import controller.EateryController;
import controller.MenuController;
import model.Category;
import model.Eatery;
import model.MenuItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ManageMenuPanel extends JPanel implements ActionListener {
    private EateryMainFrame mainFrame;
    private MenuController menuController;
    private EateryController eateryController;

    private JButton backButton;
    private JTextField searchField;
    private JButton searchButton;
    private JButton showAllButton;

    private DefaultTableModel tableModel;
    private JTable menuTable;
    private JScrollPane scrollPane;

    private JTextField idField;
    private JTextField nameField;
    private JTextField descField;
    private JTextField priceField;
    private JComboBox<Category> categoryCombo;
    private JCheckBox availableCheck;

    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;

    public ManageMenuPanel(EateryMainFrame mainFrame, EateryController eateryController, MenuController menuController) {
        this.mainFrame = mainFrame;
        this.eateryController = eateryController;
        this.menuController = menuController;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchField = new JTextField(12);
        searchButton = new JButton("Search");
        showAllButton = new JButton("Show All");
        backButton = new JButton("Dashboard");

        searchButton.addActionListener(this);
        showAllButton.addActionListener(this);
        backButton.addActionListener(this);

        searchPanel.add(new JLabel("Search Menu Item ID/Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        topPanel.add(searchPanel, BorderLayout.WEST);
        topPanel.add(backButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"Item ID", "Name", "Description", "Category", "Base Price", "Available"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        menuTable = new JTable(tableModel);
        scrollPane = new JScrollPane(menuTable);
        add(scrollPane, BorderLayout.CENTER);

        menuTable.getSelectionModel().addListSelectionListener(e -> {
            int row = menuTable.getSelectedRow();
            if (row >= 0) {
                idField.setText(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                descField.setText(tableModel.getValueAt(row, 2).toString());
                categoryCombo.setSelectedItem(Category.valueOf(tableModel.getValueAt(row, 3).toString()));
                priceField.setText(tableModel.getValueAt(row, 4).toString());
                availableCheck.setSelected(Boolean.parseBoolean(tableModel.getValueAt(row, 5).toString()));
            }
        });

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        JPanel formPanel = new JPanel(new GridLayout(3, 4, 5, 5));

        idField = new JTextField();
        nameField = new JTextField();
        descField = new JTextField();
        priceField = new JTextField();
        categoryCombo = new JComboBox<>(Category.values());
        availableCheck = new JCheckBox("Available", true);

        formPanel.add(new JLabel("Item ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Description:"));
        formPanel.add(descField);
        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryCombo);
        formPanel.add(new JLabel("Base Price:"));
        formPanel.add(priceField);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(availableCheck);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        clearButton = new JButton("Clear");

        addButton.addActionListener(this);
        updateButton.addActionListener(this);
        deleteButton.addActionListener(this);
        clearButton.addActionListener(this);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        bottomPanel.add(formPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);

    }

    private void loadTable(ArrayList<MenuItem> items) {
        tableModel.setRowCount(0);
        for (MenuItem item : items) {
            tableModel.addRow(new Object[]{
                    item.getItemId(),
                    item.getName(),
                    item.getDescription(),
                    item.getCategory(),
                    item.getBasePrice(),
                    item.getAvailability()
            });
        }
    }

    private Eatery currentEatery() {
        return eateryController.getEatery(eateryController.getAccount().getEateryId());
    }

    public void refreshMenu() {
        loadTable(menuController.getMenu(currentEatery()));
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        descField.setText("");
        priceField.setText("");
        availableCheck.setSelected(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            mainFrame.showScreen("DASHBOARD");

        } else if (e.getSource() == searchButton) {
            loadTable(menuController.searchItems(currentEatery(), searchField.getText()));

        } else if (e.getSource() == showAllButton) {
            searchField.setText("");
            refreshMenu();

        } else if (e.getSource() == clearButton) {
            clearForm();

        } else if (e.getSource() == addButton) {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                String desc = descField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                Category category = (Category) categoryCombo.getSelectedItem();
                boolean available = availableCheck.isSelected();

                if (id.isEmpty() || name.isEmpty() || desc.isEmpty() || price <= 0) {
                    JOptionPane.showMessageDialog(this, "Enter valid ID, Name, Description, and Price.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                MenuItem newItem = new MenuItem(id, name, desc, category, price, available, null);
                if (menuController.addItem(eateryController.getAccount().getEateryId(), newItem)) {
                    JOptionPane.showMessageDialog(this, "Menu item added!");
                    refreshMenu();
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(this, "Item ID already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Base Price must be a valid number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }

        } else if (e.getSource() == updateButton) {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                String desc = descField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                Category category = (Category) categoryCombo.getSelectedItem();
                boolean available = availableCheck.isSelected();

                if (id.isEmpty() || name.isEmpty() || desc.isEmpty() || price <= 0) {
                    JOptionPane.showMessageDialog(this, "Select an item and enter valid values.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                MenuItem updatedItem = new MenuItem(id, name, desc, category, price, available, null);
                if (menuController.updateItem(updatedItem)) {
                    JOptionPane.showMessageDialog(this, "Menu item updated!");
                    refreshMenu();
                } else {
                    JOptionPane.showMessageDialog(this, "Item ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Base Price must be a valid number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }

        } else if (e.getSource() == deleteButton) {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select or enter an Item ID to delete.");
                return;
            }
            
            if (menuController.deleteItem(currentEatery(), id)) {
                JOptionPane.showMessageDialog(this, "Menu item deleted!");
                refreshMenu();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Item ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

