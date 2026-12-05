package model;

public class Ingredient{
    private String ingredientId;
    private String ingredientName;
    private boolean ingredientAvailability;

    public Ingredient(String ingredientId, String ingredientName, boolean ingredientAvailability){
        setIngredientId(ingredientId);
        setIngredientName(ingredientName);
        setIngredientAvailability(ingredientAvailability);
    }

    public void setIngredientId(String ingredientId){
        this.ingredientId = ingredientId;
    }

    public void setIngredientName(String ingredientName){
        this.ingredientName = ingredientName;
    }

    public void setIngredientAvailability(boolean ingredientAvailability){
        this.ingredientAvailability = ingredientAvailability;
    }

    public String getIngredientId(){
        return this.ingredientId;
    }

    public String getIngredientName(){
        return this.ingredientName;
    }

    public boolean getIngredientAvailability(){
        return this.ingredientAvailability;
    }


}