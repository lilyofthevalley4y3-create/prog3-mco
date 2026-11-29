package model;

public class PickupOrder extends Order {
    private String pickupTime;

    public PickupOrder(int orderId, int orderNum, String time, String status, String orderType, String pickupTime){
        super(orderId, orderNum, time, status, orderType);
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
