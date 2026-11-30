package controller;
import java.util.ArrayList;

import model.Ingredient;
import model.MenuItem;
import model.Eatery;

public class MenuController {
    private ArrayList<MenuItem> items;
    private Eatery eatery;

    public MenuController(ArrayList<MenuItem> item, Eatery eatery) {
        setMenuItem(item);
        setEatery(eatery);
    }

    public boolean addItem(MenuItem item) {
        if (!items.contains(item)) {
            this.items.add(item);
            return true;
        } else return false;
    }
    public boolean updateItem(MenuItem updatedItem) {
        for(int i = 0; i < items.size(); i++) {
            if(items.get(i).getItemId().equals(updatedItem.getItemId())) {
                items.set(i, updatedItem);
                return true;
            }
        }
        return false;
    }
    public boolean deleteItem(String itemId, MenuItem item) {
        for(int i = 0; i < items.size(); i++) {
            if (item.getItemId().equals(itemId)) {
                this.items.remove(item);
                return true;
            }
        }
        return false;
    }

    public void updateItemAvailability(String itemId, MenuItem item, Ingredient ingredient) {
        if(itemId == null || itemId.isEmpty() || !itemId.equals(item.getItemId())){
            item.setAvailability(false);
        } else setAvailability(item, ingredient);
    }

    public ArrayList<MenuItem> getMenu(Eatery eatery) {
        return eatery.getMenuItems();
    }

    public ArrayList<MenuItem> getByCategory(Eatery eatery) {
        return eatery.getMenuItemsByCategory();
    }

    public ArrayList<MenuItem> getItems() {
        return items;
    }
    public Eatery getEatery() {
        return eatery;
    }

    public void setMenuItem(ArrayList<MenuItem> item) {
        this.items = item;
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
