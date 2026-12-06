package model;

public abstract class User {
    private String userId;
    private String displayName;

    public User(String userId, String displayName){
        setUserId(userId);
        setDisplayName(displayName);
    }

    public String getUserId(){
        return this.userId;
    }

    public String getDisplayName(){
        return this.displayName;
    }

    public void setUserId(String userId){
        this.userId = userId;
    }

    public void setDisplayName(String displayName){
        this.displayName = displayName;
    }

    public abstract void displayScreen();
   
}
