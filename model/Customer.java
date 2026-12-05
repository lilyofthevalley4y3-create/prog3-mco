package model;
import service.Repository;

import java.util.ArrayList;

public class Customer{
    private String customerId;
    private String customerName;

    public Customer(String customerId, String customerName){
        setCustomerId(customerId);
        setCustomerName(customerName);
    }

    public void setCustomerId(String customerId){
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }

    public String getCustomerId(){
        return this.customerId;
    }

    public String getCustomerName(){
        return this.customerName;
    }

    public void makeReview(){

    }

}