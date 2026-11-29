package model;

import java.util.ArrayList;

public class Customer{
    private int customerId;
    private String customerName;

    public Customer(int customerId, String customerName){
        setCustomerId(customerId);
        setCustomerName(customerName);
    }

    public void setCustomerId(int customerId){
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }

    public int getCustomerId(){
        return this.customerId;
    }

    public String getCustomerName(){
        return this.customerName;
    }

    public void makeReview(){

    }

    public Order placeOrder(int orderId, int orderNum, String orderTime, String status, String orderType, String time, double deliveryFee, ArrayList<MenuItem> menuItems) {
        Order order;

        if (orderType.equalsIgnoreCase("Pickup")) {
            order = new PickupOrder(orderId, orderNum, orderTime, status, orderType, time);
        } else {
            order = new DeliveryOrder(orderId, orderNum, orderTime, status, orderType, time, deliveryFee);
        }

        if (menuItems != null) {
            for (MenuItem item : menuItems) {
                order.addMenuItem(item);
            }
        }

        return order;
    }
}