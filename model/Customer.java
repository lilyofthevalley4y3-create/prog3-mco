package model;
import service.Repository;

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

}