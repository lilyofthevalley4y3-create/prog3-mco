package ui;

import javax.swing.*;
import java.awt.event.*;

public class EateryDashboard extends JPanel implements ActionListener {
    private EateryMainFrame mainFrame;
    private JLabel mainLabel;

    public EateryDashboard(EateryMainFrame mainFrame) {
        this.mainFrame = mainFrame;

        mainLabel = new JLabel("DASHBOARD ");

        add(mainLabel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
    }
}
