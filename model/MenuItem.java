package model;

import java.util.ArrayList;

public class MenuItem implements Discountable {
    private String itemId;
    private String name;
    private String description;
    private Category category;
    private double basePrice;
    private boolean availability;
    private ArrayList<Ingredient> ingredients;
    private double discountPercent = 0;

    public MenuItem(String itemId, String name, String description, Category category,
                    double basePrice, boolean availability, Ingredient ingredients) {
        this.ingredients = new ArrayList<>();
        if(ingredients != null) {
            addIngredient(ingredients);
        }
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
                "\nAvailability: " + getAvailability() +
                "\nIngredients: " + getIngredients() +
                "\nDiscount: " + getDiscountPercent() + "%";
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
    public Category getCategory() {
        return category;
    }
    public double getBasePrice() {
        return basePrice;
    }
    public boolean getAvailability() {
        return availability;
    }
    public ArrayList<Ingredient> getIngredients(){
        return ingredients;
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
    public void setCategory(Category category) {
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
        if(ingredient == null){
            throw new IllegalArgumentException("Ingredient cannot be null");
        }
        this.ingredients.add(ingredient);
    }

    @Override
    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        } else this.discountPercent = percent;
    }

    @Override
    public double getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public double getDiscountAmount() {
        return basePrice * discountPercent / 100;
    }

    @Override
    public double getDiscountedTotal() {
        return basePrice - getDiscountAmount();
    }
}