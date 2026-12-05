package service;

import java.util.ArrayList;
import model.Account;
import model.Customer;
import model.Category;
import model.Eatery;
import model.MenuItem;
import model.Ingredient;
import model.Order;
import model.OrderStage;
import model.Role;

public class Repository{
    private ArrayList<Account> accounts;
    private ArrayList<Eatery> eateries;
    private ArrayList<Customer> customers;
    private ArrayList<MenuItem> menuItems;
    private ArrayList<Ingredient> ingredients;
    private ArrayList<Order> orders;

    public Repository(){
        this.accounts = new ArrayList<>();
        this.eateries = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.menuItems = new ArrayList<>();
        this.ingredients = new ArrayList<>();
        this.orders = new ArrayList<>();

        seedData();
    }

    private void seedData(){
        Account testAccount = new Account("ACC-01", "Potima", "Orolfo", "admin@eatery.com", "hello123", Role.OWNER);
        addAccount(testAccount);

        Eatery testEatery = new Eatery("E01", "Ocean City", "09171234567", "University Hall", true);
        addEatery(testEatery);
    }

    public void addAccount(Account account){
        accounts.add(account);
    }

    public Account findAccountEmail(String email){
        for (Account account: accounts){
            if(account.getEmail() != null && account.getEmail().equalsIgnoreCase(email)){
                return account;
            }
        }
        return null;
    }

    public void addEatery(Eatery eatery){
        eateries.add(eatery);
    }

    public void removeEatery(String eateryId) {
        for (int i = 0; i < eateries.size(); i++) {
            if (eateries.get(i).getEateryId().equals(eateryId)) {
                eateries.remove(i);
                return;
            }
        }
    }

    public Eatery findEateryById(String eateryId){
        for (int i = 0; i < eateries.size(); i++) {
            if (eateries.get(i).getEateryId().equals(eateryId)) {
                return eateries.get(i);
            }
        }
        return null;
    }

    public ArrayList<Account> getAllAccounts(){
        return accounts;
    }

    public ArrayList<Eatery> getAllEateries(){
        return eateries;
    }

    public ArrayList<Customer> getAllCustomers(){
        return customers;
    }

    public void addMenuItem(MenuItem item){
        menuItems.add(item);
    }

    public MenuItem findMenuItemById(String itemId){
        for (int i = 0; i < menuItems.size(); i++) {
            if (menuItems.get(i).getItemId().equals(itemId)) {
                return menuItems.get(i);
            }
        }
        return null;
    }

    public ArrayList<MenuItem> getMenuItemsByCategory(Category category){
        ArrayList<MenuItem> menuList = new ArrayList<>();
        for (MenuItem item : menuItems) {
            if (item.getCategory() == category) {
                menuList.add(item);
            }
        }
        return menuList;
    }

    public ArrayList<MenuItem> getAllMenuItems(){
        return menuItems;
    }

    public ArrayList<Ingredient> getAllIngredients(){
        return ingredients;
    }

    public void addOrder(Order order){
        orders.add(order);
    }

    public ArrayList<Order> getOrdersByEateryId(String eateryId) {
    ArrayList<Order> orderList = new ArrayList<>();
    for (int i = 0; i < orders.size(); i++) {
        Order order = orders.get(i);
        if (order.getEatery() != null && order.getEatery().getEateryId().equals(eateryId)) {
            orderList.add(order);
        }
    }
    return orderList;
    }

    public ArrayList<Order> getOrdersByStage(String status) {
    ArrayList<Order> orderList = new ArrayList<>();
    for (int i = 0; i < orders.size(); i++) {
        Order order = orders.get(i);
        if (order.getCurrentStage()!= null && order.getCurrentStage().getOrderStageName().equalsIgnoreCase(status)) {
            orderList.add(order);
        }
    }
    return orderList;
    }

    public ArrayList<Order> getAllOrders(){
        return orders;
    }

}
