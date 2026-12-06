package ui;

import controller.EateryController;
import controller.MenuController;
import model.Category;
import model.Eatery;
import model.Ingredient;
import model.MenuItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ManageIngredientsPanel extends JPanel implements ActionListener {
    private EateryMainFrame mainFrame;
    private MenuController menuController;
    private EateryController eateryController;

    private JButton backButton;
    private JTextField searchField;
    private JButton searchButton;
    private JButton showAllButton;

    private DefaultTableModel tableModel;
    private JTable ingredientTable;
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

    public ManageIngredientsPanel(EateryMainFrame mainFrame, EateryController eateryController, MenuController menuController) {
        this.mainFrame = mainFrame;
        this.eateryController = eateryController;
        this.menuController = menuController;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchField = new JTextField(10);
        searchButton = new JButton("Search");
        showAllButton = new JButton("Show All");
        backButton = new JButton("Dashboard");

        searchButton.addActionListener(this);
        showAllButton.addActionListener(this);
        backButton.addActionListener(this);

        searchPanel.add(new JLabel("Search Ingredient Item ID/Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        topPanel.add(searchPanel, BorderLayout.WEST);
        topPanel.add(backButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Name", "Available"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ingredientTable = new JTable(tableModel);
        scrollPane = new JScrollPane(ingredientTable);
        add(scrollPane, BorderLayout.CENTER);

        ingredientTable.getSelectionModel().addListSelectionListener(e -> {
            int row = ingredientTable.getSelectedRow();
            if (row >= 0) {
                idField.setText(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                availableCheck.setSelected(Boolean.parseBoolean(tableModel.getValueAt(row, 2).toString()));
            }
        });

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        JPanel formPanel = new JPanel(new GridLayout(3, 4, 5, 5));

        idField = new JTextField();
        nameField = new JTextField();
        availableCheck = new JCheckBox("Available", true);

        formPanel.add(new JLabel("Item ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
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

        if(eateryController.getAccount() != null){
            refreshIngredients();
        }
    }

    private void loadTable(ArrayList<Ingredient> ingredients) {
        tableModel.setRowCount(0);
        for (Ingredient ingredient : ingredients) {
            tableModel.addRow(new Object[]{
                    ingredient.getIngredientId(),
                    ingredient.getIngredientName(),
                    ingredient.getIngredientAvailability()
            });
        }
    }

    private Eatery currentEatery() {
        return eateryController.getEatery(eateryController.getAccount().getEateryId());
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        availableCheck.setSelected(true);
    }

    public void refreshIngredients(){
        loadTable(menuController.getAllIngredients(currentEatery()));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            mainFrame.showScreen("DASHBOARD");

        } else if (e.getSource() == searchButton) {
            loadTable(menuController.searchIngredients(currentEatery(), searchField.getText()));

        } else if (e.getSource() == showAllButton) {
            searchField.setText("");
            refreshIngredients();

        } else if (e.getSource() == clearButton) {
            clearForm();

        } else if (e.getSource() == addButton) {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                boolean available = availableCheck.isSelected();

                Ingredient newIngredient = new Ingredient(id, name, available);
                if (menuController.addIngredient(eateryController.getAccount().getEateryId(), newIngredient)) {
                    JOptionPane.showMessageDialog(this, "Ingredient added!");
                    refreshIngredients();
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(this, "Ingredient ID already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }

        } else if (e.getSource() == updateButton) {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                boolean available = availableCheck.isSelected();

                Ingredient updatedItem = new Ingredient(id, name, available);
                if (menuController.updateIngredient(eateryController.getAccount().getEateryId(), updatedItem)) {
                    JOptionPane.showMessageDialog(this, "Ingredient updated!");
                    refreshIngredients();
                } else {
                    JOptionPane.showMessageDialog(this, "Ingredient ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }

        } else if (e.getSource() == deleteButton) {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select or enter an Ingredient ID to delete.");
                return;
            }
            
            if (menuController.deleteIngredient(currentEatery(), id)) {
                JOptionPane.showMessageDialog(this, "Ingredient deleted!");
                refreshIngredients();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Ingredient ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

