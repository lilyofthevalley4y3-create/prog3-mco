package model;

public class Ingredient{
    private int ingredientId;
    private String ingredientName;
    private boolean ingredientAvailability;

    public Ingredient(int ingredientId, String ingredientName, boolean ingredientAvailability){
        setIngredientId(ingredientId);
        setIngredientName(ingredientName);
        setIngredientAvailability(ingredientAvailability);
    }

    public void setIngredientId(int ingredientId){
        this.ingredientId = ingredientId;
    }

    public void setIngredientName(String ingredientName){
        this.ingredientName = ingredientName;
    }

    public void setIngredientAvailability(boolean ingredientAvailability){
        this.ingredientAvailability = ingredientAvailability;
    }

    public int getIngredientId(){
        return this.ingredientId;
    }

    public String getIngredientName(){
        return this.ingredientName;
    }

    public boolean getIngredientAvailability(){
        return this.ingredientAvailability;
    }


}