package ui;

import javax.swing.JLabel;

public class MainLabel extends JLabel{
    public MainLabel() {
        this.setText("Pick Eatery");
        this.setVisible(true);
        this.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        this.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        this.setForeground(javax.swing.UIManager.getDefaults().getColor("Button.background"));
    }
}
