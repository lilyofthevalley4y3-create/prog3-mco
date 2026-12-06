package model;

public class Customer extends User{
    private String customerId;
    private String customerName;

    public Customer(String customerId, String customerName){
        super(customerId, customerName);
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
    
    @Override
    public void displayScreen() {
    }

}