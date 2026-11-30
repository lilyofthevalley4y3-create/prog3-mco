package controller;
import java.util.ArrayList;
import model.Eatery;
import model.Order;

public class OrderController {
    private ArrayList<Order> orders;
    private Eatery eatery;

    public OrderController(ArrayList<Order> orders, Eatery eatery) {
        setOrders(orders);
        setEatery(eatery);
    }

    public boolean placeOrder(Order order) {
        if(!orders.contains(order)) {
            orders.add(order);
            return true;
        } else return false;
    }
    public void updateStatus(Order order, String status) {
        for(int i = 0; i < orders.size(); i++) {
            if(orders.get(i).equals(order)) {
                order.setStatus(status);
            }
        }
    }

    public void setOrders(ArrayList<Order> orders) {
        this.orders = orders;
    }
    public void setEatery(Eatery eatery) {
        this.eatery = eatery;
    }
}
