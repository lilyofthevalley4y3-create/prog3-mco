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

    public boolean addItem(String eateryId, MenuItem item){
        if(repository.findMenuItemById(item.getItemId()) != null){
            return false;
        }
        repository.addMenuItem(item);
        return true;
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

    public boolean deleteItem(Eatery targetEatery, String itemId) {
        boolean removed = false;
        ArrayList<MenuItem> items = repository.getAllMenuItems();
        for(int i = 0; i < items.size(); i++) {
            if (items.get(i).getItemId().equalsIgnoreCase(itemId)) {
                items.remove(i);
                removed =  true;
            }
        }

        if(targetEatery != null){
            ArrayList<MenuItem> menu = targetEatery.getMenuItems();
            for (int i = 0; i < menu.size(); i++) {
                if (menu.get(i).getItemId().equalsIgnoreCase(itemId)) {
                    menu.remove(i);
                    break;
                }
            }
        }
        return removed;
    }

    public ArrayList<MenuItem> searchItems(Eatery eatery, String target) {
        ArrayList<MenuItem> results = new ArrayList<>();
        for (MenuItem item : getMenu(eatery)) {
            if (target == null || target.trim().isEmpty() || item.getItemId().toLowerCase().contains(target.toLowerCase())
                    || item.getName().toLowerCase().contains(target.toLowerCase())) {
                results.add(item);
            }
        }
        return results;
    }

    public boolean addIngredient(Ingredient ingredient) {
        ArrayList<Ingredient> ingredientList = repository.getAllIngredients();
        for (Ingredient i : ingredientList) {
            if (i.getIngredientId().equalsIgnoreCase(ingredient.getIngredientId())) {
                return false;
            }
        }
        ingredientList.add(ingredient);
        return true;
    }

    public boolean updateIngredient(Ingredient updated) {
        ArrayList<Ingredient> ingredientList = repository.getAllIngredients();
        for (int i = 0; i < ingredientList.size(); i++) {
            if (ingredientList.get(i).getIngredientId().equalsIgnoreCase(updated.getIngredientId())) {
                ingredientList.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public boolean deleteIngredient(String ingredientId) {
        ArrayList<Ingredient> ingredientList = repository.getAllIngredients();
        for (int i = 0; i < ingredientList.size(); i++) {
            if (ingredientList.get(i).getIngredientId().equalsIgnoreCase(ingredientId)) {
                ingredientList.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Ingredient> getAllIngredients() {
        return repository.getAllIngredients();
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
