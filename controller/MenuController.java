package controller;
import java.util.ArrayList;

import model.Ingredient;
import model.MenuItem;
import model.Eatery;


public class MenuController {
    private ArrayList<MenuItem> items;
    private Eatery eatery;

    public MenuController(MenuItem item, Eatery eatery) {
        this.items = new ArrayList<>();
        addItem(item);
        setEatery(eatery);
    }

    public void addItem(MenuItem item) {
        if (item != null) {
            this.items.add(item);
        }
    }
    public ArrayList<MenuItem> updateItem(MenuItem item) {

    }
    public void deleteItem(MenuItem item) {
        if (item != null) {
            this.items.remove(item);
        }
    }
    public ArrayList<MenuItem> getMenu(Eatery eatery) {
        return items;
    }

    public ArrayList<MenuItem> getByCategory(Eatery eatery) {
        return items;
    }
    public void updateItemAvailability(String itemId, MenuItem item, Ingredient ingredient) {
        if(itemId == null || itemId.isEmpty() || !itemId.equals(item.getItemId())){
            item.setAvailability(false);
        } else setAvailability(item, ingredient);
    }

    public Eatery getEatery() {
        return eatery;
    }
    public void setEatery(Eatery eatery) {
        this.eatery = eatery;
    }

    public void setAvailability(MenuItem item, Ingredient ingredient) {
        if (item != null) {
            if (ingredient == null) {
                item.setAvailability(false);
            } else {
                item.setAvailability(ingredient.getIngredientAvailability());
            }
        }
    }
}
