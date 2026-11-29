package model;

public abstract class User {
    private int userId;
    private String displayName;

    public User(int userId, String displayName){
        setUserId(userId);
        setDisplayName(displayName);
    }

    public void setUserId(int userId){
        this.userId = userId;
    }

    public void setDisplayName(String displayName){
        this.displayName = displayName;
    }

    public int getUserId(){
        return this.userId;
    }

    public String getDisplayName(){
        return this.displayName;
    }
    public abstract void displayScreen();
   
}
