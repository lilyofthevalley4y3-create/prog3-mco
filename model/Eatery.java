package model;
import java.util.ArrayList;

public class Eatery extends User{
    private String eateryId;
    private String eateryName;
    private String contactNum;
    private String location;
    private boolean status; 
    private ArrayList<MenuItem> menuItems;
    private ArrayList<Ingredient> ingredients; 

    public Eatery(String eateryId, String eateryName, String contactNum, String location, boolean status){
        super(eateryId, eateryName);
        setEateryId(eateryId);
        setEateryName(eateryName);
        setContactNum(contactNum);
        setLocation(location);
        setStatus(status);
        this.menuItems = new ArrayList<>();
        this.ingredients = new ArrayList<>();
    }

    public void setEateryId(String eateryId){
        this.eateryId = eateryId;
    }

    public void setEateryName(String eateryName){
        this.eateryName = eateryName;
    }

    public void setContactNum(String contactNum){
        this.contactNum = contactNum;
    }

    public void setLocation(String location){
        this.location = location;
    }

    public void setStatus(boolean status){
        this.status = status;
    }

    public String getEateryId(){
        return this.eateryId;
    }

    public String getEateryName(){
        return this.eateryName;
    }

    public String getContactNum(){
        return this.contactNum;
    }

    public String getLocation(){
        return this.location;
    }

    public boolean getStatus(){
        return this.status;
    }

    public ArrayList<MenuItem> getMenuItems(){
        return this.menuItems;
    }

    public ArrayList<Ingredient> getAllIngredients() {
        return this.ingredients;
    }

    public void addMenuItem(MenuItem item){
        if (item != null) {
            this.menuItems.add(item);
        }
    }

    public void updateOrderStatus(Order order, String status){

    }

    public void displayScreen(){

    }

}
