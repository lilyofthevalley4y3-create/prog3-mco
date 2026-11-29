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

    public void setCustomerName(String customerName1){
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

    public Order placeOrder(int orderId, int orderNum, String time, String status, String orderType, ArrayList<MenuItem> menuItems){
        Order order = new Order(orderId, orderNum, time, status, orderType){};

        if (menuItems != null) {
            for (MenuItem item: menuItems) {
                order.addMenuItem(item);
            }
        }

        return order;

    }
}