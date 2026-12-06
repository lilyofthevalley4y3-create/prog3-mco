package model;

public class OrderStage{
    private String orderStageId;
    private String orderStageName;

    public OrderStage(String orderStageId, String orderStageName){
        setOrderStageId(orderStageId);
        setOrderStageName(orderStageName);
    }

    public void setOrderStageId(String orderStageId) {
        this.orderStageId = orderStageId;
    }

    public void setOrderStageName(String orderStageName){
        this.orderStageName = orderStageName;
    }

    public String getOrderStageId(){
        return this.orderStageId;
    }

    public String getOrderStageName(){
        return this.orderStageName;
    }
}