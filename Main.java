import ui.CustomerMainFrame;
import ui.EateryMainFrame;
import controller.EateryController;
import controller.MenuController;
import controller.OrderController;
import service.Repository;

public class Main {
    public static void main(String[] args) {
        Repository repository = new Repository();

        EateryController eateryController = new EateryController(repository);
        MenuController menuController = new MenuController(repository);
        OrderController orderController = new OrderController(repository);

        EateryMainFrame eateryView = new EateryMainFrame(eateryController, menuController, orderController);
        eateryView.render();

        CustomerMainFrame customerView = new CustomerMainFrame(eateryController, menuController, orderController);
        customerView.render();
    }
}
