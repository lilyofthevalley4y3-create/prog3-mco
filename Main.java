import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import ui.EateryMainFrame;
//import ui.PlaceOrderPanel;
import controller.EateryController;
import controller.OrderController;
import model.Eatery;
import service.Repository;

public class Main {
    public static void main(String[] args) {
        EateryMainFrame eateryView = new EateryMainFrame();
        eateryView.render();

    }
}
