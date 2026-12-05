package controller;
import java.util.ArrayList;

import model.Category;
import model.Eatery;
import model.Ingredient;
import model.MenuItem;
import service.Repository;

public class MenuController {
    private Repository repository;
    private Eatery eatery;

    public MenuController(Repository repository) {
        this.repository = repository;
        
    }

    public MenuController(Repository repository, Eatery eatery) {
        this.repository = repository;
        setEatery(eatery);
    }

    public boolean addItem(MenuItem item) {
        if (!repository.getAllMenuItems().contains(item)) {
            repository.addMenuItem(item);
            return true;
        } else return false;
    }

    public boolean updateItem(MenuItem updatedItem) {
        ArrayList<MenuItem> items = repository.getAllMenuItems();
        for(int i = 0; i < items.size(); i++) {
            if(items.get(i).getItemId().equals(updatedItem.getItemId())) {
                items.set(i, updatedItem);
                return true;
            }
        }
        return false;
    }

    public boolean deleteItem(String itemId, MenuItem item) {
        ArrayList<MenuItem> items = repository.getAllMenuItems();
        for(int i = 0; i < items.size(); i++) {
            if (items.get(i).getItemId().equals(itemId)) {
                items.remove(item);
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

    public ArrayList<MenuItem> getByCategory(Category category) {
        return repository.getMenuItemsByCategory(category);
    }

    public ArrayList<MenuItem> getItems() {
        return repository.getAllMenuItems();
    }
    public Eatery getEatery() {
        return eatery;
    }

    public void setRepository(Repository repository) {
        this.repository = repository;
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
