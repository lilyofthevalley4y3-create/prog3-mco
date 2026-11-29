import model.Order;

public class Main {
    public static void main(String[] args) {
        Order myOrder = new Order(100, 1, "5:15 PM", "Preparing", "Dine-In") {};

        myOrder.setStatus("Ready");

        String receipt = myOrder.getReceipt();
        System.out.println(receipt);

        System.out.println("Current Status: " + myOrder.getStatus());
    }
}
