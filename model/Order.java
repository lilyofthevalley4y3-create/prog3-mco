package model;
import java.util.ArrayList;

public abstract class Order{
    private String orderId;
    private int orderNum;
    private String time;
    private String orderType;
    private ArrayList<MenuItem> menuItems;
    private Eatery eatery;
    private OrderStage currentStage;
    private Customer customer;

    public Order(String orderId, int orderNum, String time, String orderType, Eatery eatery, OrderStage currentStage){
        setOrderId(orderId);
        setOrderNum(orderNum);
        setTime(time);
        setOrderType(orderType);
        setEatery(eatery);
        setCurrentStage(currentStage);
        this.menuItems = new ArrayList<>();
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public void setOrderId(String orderId){
        this.orderId = orderId;
    }
    
    public void setOrderNum(int orderNum){
        this.orderNum = orderNum;
    }

    public void setTime(String time){
        this.time = time;
    }

    public void setOrderType(String orderType){
        this.orderType = orderType;
    }

    public void setEatery(Eatery eatery){
        this.eatery = eatery;
    }

    public Eatery getEatery(){
        return this.eatery;
    }

    public void setCurrentStage(OrderStage currentStage){
        this.currentStage = currentStage;
    }

    public OrderStage getCurrentStage(){
        return this.currentStage;
    }

    public void addMenuItem(MenuItem item){
        this.menuItems.add(item);

    }
    
    public String getOrderId(){
        return this.orderId;
    }

    public String getOrderType(){
        return this.orderType;
    }

    public int getOrderNum(){
        return this.orderNum;
    }

    public String getTime(){
        return this.time;
    }

    public ArrayList<MenuItem> getMenuItems(){
        return this.menuItems;
    }

    public abstract double computeTotal();

    public String getReceipt() {
        String itemsList = "";
        for (MenuItem item : menuItems) {
            itemsList += "\n  - " + item.getName() + " (" + item.getBasePrice() + ")";
        }

        return "Order ID: " + getOrderId() +
                "\nOrder Number: " + getOrderNum() +
                "\nOrder Type: " + getOrderType() +
                "\nTime: " + getTime() +
                "\nStatus: " + getCurrentStage().getOrderStageName() +
                "\nItems: " + itemsList +
                "\nTotal: " + computeTotal() + "\n";
    }



}