package controller;
import java.util.ArrayList;
import model.MenuItem;
import model.Eatery;


public class MenuController {
    private ArrayList<MenuItem> item;
    private Eatery eatery;

    public MenuController(MenuItem item, Eatery eatery) {
        setItem(item);
        setEatery(eatery);
    }

    public void addItem() {

    }

    @Override
    public void setAvailability(String itemId, boolean availability) {

    }

    public ArrayList<MenuItem> getItems(Eatery eatery) {
        return item;
    }
    public Eatery getEatery() {
        return eatery;
    }

    public void setItem(MenuItem item) {

    }
    public void setEatery(Eatery eatery) {
        this.eatery = eatery;
    }
}
