package model;
import java.util.ArrayList;

public abstract class Order{
    private int orderId;
    private int orderNum;
    private String time;
    private String status;
    private String orderType;
    private ArrayList<MenuItem> menuItems;
    private Eatery eatery;

    public Order(int orderId, int orderNum, String time, String status, String orderType){
        setOrderId(orderId);
        setOrderNum(orderNum);
        setTime(time);
        setStatus(status);
        setOrderType(orderType);
        this.menuItems = new ArrayList<>();
    }

    public void setOrderId(int orderId){
        this.orderId = orderId;
    }
    
    public void setOrderNum(int orderNum){
        this.orderNum = orderNum;
    }

    public void setTime(String time){
        this.time = time;
    }

    public void setStatus(String status){
        this.status = status;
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
    
    public void addMenuItem(MenuItem item){
        this.menuItems.add(item);

    }
    
    public int getOrderId(){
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

    public String getStatus(){
        return this.status;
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
                "\nStatus: " + getStatus() +
                "\nItems: " + itemsList +
                "\nTotal: " + computeTotal() + "\n";
    }



}