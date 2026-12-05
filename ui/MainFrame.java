package ui;

import javax.swing.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        this.setTitle("Kiosk System");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setSize(500, 600);
        this.setVisible(true);
    }

}