package controller;

import java.util.ArrayList;
import model.Order;
import model.OrderStage;
import service.Repository;

public class OrderController {
    private Repository repository;

    public OrderController(Repository repository) {
        this.repository = repository;
    }

    public boolean placeOrder(Order order) {
        if(order != null && !repository.getAllOrders().contains(order)) {
            repository.addOrder(order);
            return true;
        }
        return false;
    }

    public boolean updateStage(Order order, OrderStage newStage) {
        if(order != null && newStage != null) {
            ArrayList<Order> orders = repository.getAllOrders();
            for(int i = 0; i < orders.size(); i++) {
                if(orders.get(i).equals(order)) {
                    orders.get(i).setCurrentStage(newStage);
                    return true;
                }
            }
        }
        return false;
    }

    public ArrayList<Order> getOrderList(String eateryId) {
        return repository.getOrdersByEateryId(eateryId);
    }

    public ArrayList<Order> getOrderList() {
        return repository.getAllOrders(); 
    }

}
