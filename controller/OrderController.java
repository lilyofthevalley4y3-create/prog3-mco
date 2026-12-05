package controller;
import java.util.ArrayList;
import model.Eatery;
import model.Order;
import model.OrderStage;
import service.Repository;

public class OrderController {
    private Repository repository;
    private Eatery eatery;

    public OrderController(Repository repository) {
        this.repository = repository;
    }

    public OrderController(Repository repository, Eatery eatery) {
        this.repository = repository;
        setEatery(eatery);
    }

    public boolean placeOrder(Order order) {
        if (order != null && !repository.getAllOrders().contains(order)) {
            repository.addOrder(order);
            return true;
        }
        return false;
    }

    public void updateStage(Order order, OrderStage newStage) {
        ArrayList<Order> orders = repository.getAllOrders();
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).equals(order)) {
                orders.get(i).setCurrentStage(newStage);
                return;
            }
        }
    }

    public ArrayList<Order> getOrderList() {
        if (repository.getAllOrders() == null) {
            return new ArrayList<>();
        }
        return repository.getOrdersByEateryId(eatery.getEateryId());
    }

    public void setEatery(Eatery eatery) {
        this.eatery = eatery;
    }
}
