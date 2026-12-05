package model;

public class PickupOrder extends Order {
    private String pickupTime;

    public PickupOrder(String orderId, int orderNum, String time, String orderType, Eatery eatery, OrderStage currentStage, String pickupTime) {
    super(orderId, orderNum, time, orderType, eatery, currentStage);
    setPickupTime(pickupTime);
    }

    public void setPickupTime(String pickupTime) {
        this.pickupTime = pickupTime;
    }

    public String getPickupTime() {
        return this.pickupTime;
    }

    @Override 
    public double computeTotal(){
        double total =  0.0;
        for(MenuItem item : getMenuItems()){
            total += item.getBasePrice();
        }
        return total;
    }

}
