package model;

import java.util.ArrayList;

public class MenuItem {
    private String itemId;
    private String name;
    private String description;
    private String category;
    private double basePrice;
    private boolean availability;
    private ArrayList<Ingredient> ingredients;

    public MenuItem(String itemId, String name, String description, String category,
                    double basePrice, boolean availability, Ingredient ingredient) {
        setItemId(itemId);
        setName(name);
        setDescription(description);
        setCategory(category);
        setBasePrice(basePrice);
        setAvailability(availability);
    }

    public String itemDetails() {
        return "Item ID: " + getItemId() +
                "\nName: " + getName() +
                "\nDescription: " + getDescription() +
                "\nCategory: " + getCategory() +
                "\nPrice: " + getBasePrice() +
                "\nAvailability: " + getAvailability() + "\n";
    }

    public String getItemId() {
        return itemId;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public String getCategory() {
        return category;
    }
    public double getBasePrice() {
        return basePrice;
    }
    public boolean getAvailability() {
        return availability;
    }

    public ArrayList<Ingredient> getIngredients(){
        return this.ingredients;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        } else this.basePrice = basePrice;
    }

    public void setAvailability(boolean availability){
        this.availability = availability;
    }

    public void addIngredient(Ingredient ingredient){
        this.ingredients.add(ingredient);
    }
}