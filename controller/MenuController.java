package controller;

import java.util.ArrayList;
import model.Category;
import model.Eatery;
import model.Ingredient;
import model.MenuItem;
import service.Repository;

public class MenuController {
    private Repository repository;

    public MenuController(Repository repository) {
        this.repository = repository;
    }

    // Adds to the repository AND to that eatery's own menu so both stay in sync.
    public boolean addItem(String eateryId, MenuItem item) {
        boolean added = false;
        if (item != null) {
            Eatery target = repository.findEateryById(eateryId);
            if (target != null && repository.findMenuItemById(item.getItemId()) == null) {
                repository.addMenuItem(item);
                target.addMenuItem(item);
                added = true;
            }
        }
        return added;
    }

    public boolean updateItem(MenuItem updatedItem) {
        boolean updated = false;
        if(updatedItem != null && repository.updateMenuItem(updatedItem)) {
            for(Eatery e : repository.getAllEateries()) {
                ArrayList<MenuItem> menu = e.getMenuItems();
                for(int i = 0; i < menu.size(); i++) {
                    if(menu.get(i).getItemId() == updatedItem.getItemId()) {
                        menu.set(i, updatedItem);
                    }
                }
            }
            updated = true;
        }
        return updated;
    }

    public boolean deleteItem(String itemId) {
        if(repository.removeMenuItem(itemId)) {
            for(Eatery e : repository.getAllEateries()) {
                e.getMenuItems().removeIf(i -> i.getItemId() == itemId);
            }
            return true;
        }
        return false;
    }

    public void updateItemAvailability(String itemId, MenuItem item, Ingredient ingredient) {
        if(item != null) {
            if(itemId != item.getItemId()) {
                item.setAvailability(false);
            } else {
                setAvailability(item, ingredient);
            }
        }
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

    public void refreshAvailability(MenuItem item) {
        if(item != null) {
            boolean allAvailable = true;
            for(Ingredient ingredient : item.getIngredients()) {
                if(!ingredient.getIngredientAvailability()) {
                    allAvailable = false;
                }
            }
            item.setAvailability(allAvailable);
        }
    }

    public ArrayList<MenuItem> getMenu(Eatery eatery) {
        ArrayList<MenuItem> menu = new ArrayList<>();
        if(eatery != null) {
            menu = eatery.getMenuItems();
        }
        return menu;
    }

    public ArrayList<MenuItem> getMenu(String eateryId) {
        return getMenu(repository.findEateryById(eateryId));
    }

    public ArrayList<MenuItem> getByCategory(Category category) {
        return repository.getMenuItemsByCategory(category);
    }

    public ArrayList<MenuItem> getItems() {
        return repository.getAllMenuItems();
    }

    public void setRepository(Repository repository) {
        this.repository = repository;
    }
}
