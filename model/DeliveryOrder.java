package model;

public class DeliveryOrder extends Order {
    private String deliveryTime;
    private double deliveryFee;

    public DeliveryOrder(String orderId, int orderNum, String time, String orderType, Eatery eatery, OrderStage currentStage, String deliveryTime, double deliveryFee){
        super(orderId, orderNum, time, orderType, eatery, currentStage);
        setDeliveryTime(deliveryTime);
        setDeliveryFee(deliveryFee);
    }

    public void setDeliveryTime(String deliveryTime){
        this.deliveryTime = deliveryTime;
    }

    public void setDeliveryFee(double deliveryFee){
        this.deliveryFee = deliveryFee;
    }

    public String getDeliveryTime(){
        return this.deliveryTime;
    }

    public double getDeliveryFee(){
        return this.deliveryFee;
    }

    @Override 
    public double computeTotal(){
        double total =  0.0;
        for(MenuItem item : getMenuItems()){
            total += item.getBasePrice();
        }
        return total + getDeliveryFee();
    }

}
