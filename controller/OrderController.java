package controller;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import model.Customer;
import model.DeliveryOrder;
import model.Eatery;
import model.MenuItem;
import model.Order;
import model.OrderStage;
import model.PickupOrder;
import service.Repository;

public class OrderController {
    public static final double DELIVERY_FEE = 30.0;

    private Repository repository;

    public OrderController(Repository repository) {
        this.repository = repository;
    }

    public Customer createCustomer(String name) {
        Customer customer = null;
        if(name != null && !name.trim().isEmpty()) {
            String id = String.format("C%03d", repository.getAllCustomers().size() + 1);
            customer = new Customer(id, name.trim());
            repository.addCustomer(customer);
        }
        return customer;
    }

    public boolean placeOrder(Order order) {
        if(order != null && repository.findOrderById(order.getOrderId()) == null) {
            repository.addOrder(order);
            return true;
        }
        return false;
    }

    public Order placeOrder(Customer customer, Eatery eatery, String orderType, ArrayList<MenuItem> items) {
        Order order = null;
        if(customer != null && eatery != null && items != null && !items.isEmpty()) {
            int orderNum = repository.getAllOrders().size() + 1;
            String orderId = String.format("O%03d", orderNum);
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
            OrderStage stage = repository.findOrderStageByName("Placed");

            if("Delivery".equalsIgnoreCase(orderType)) {
                order = new DeliveryOrder(orderId, orderNum, time, "Delivery", eatery, stage, "ASAP", DELIVERY_FEE);
            } else {
                order = new PickupOrder(orderId, orderNum, time, "Pickup", eatery, stage, "ASAP");
            }
            order.setCustomer(customer);
            for(MenuItem item : items) {
                order.addMenuItem(item);
            }
            repository.addOrder(order);
        }
        return order;
    }

    public boolean updateStage(Order order, OrderStage newStage) {
        if(order != null && newStage != null) {
            return repository.updateOrderStage(order, newStage);
        }
        return false;
    }

    public Order getOrder(String orderId) {
        return repository.findOrderById(orderId);
    }

    public ArrayList<Order> getOrderList(String eateryId) {
        return repository.getOrdersByEateryId(eateryId);
    }

    public ArrayList<Order> getOrderList() {
        return repository.getAllOrders();
    }

    public ArrayList<Order> getOrdersByCustomer(String customerId) {
        return repository.getOrdersByCustomerId(customerId);
    }

    public ArrayList<OrderStage> getStages() {
        return repository.getAllOrderStages();
    }

    public OrderStage getStage(String stageName) {
        return repository.findOrderStageByName(stageName);
    }
}
