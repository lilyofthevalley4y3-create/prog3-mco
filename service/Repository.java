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

    public boolean addEatery(Eatery eatery){
        if(eateries.contains(eatery)){
            return false;
        } else {
            eateries.add(eatery);
            return true;
        }
    }

    public boolean removeEatery(String eateryId) {
        for (int i = 0; i < eateries.size(); i++) {
            if (eateries.get(i).getEateryId().equals(eateryId)) {
                eateries.remove(i);
                return true;
            }
        }
        return false;
    }

    public Eatery findEateryById(String eateryId){
        for (int i = 0; i < eateries.size(); i++) {
            if (eateries.get(i).getEateryId().equals(eateryId)) {
                return eateries.get(i);
            }
        }
        return null;
    }

    public boolean updateEatery(Eatery updatedEatery){
        for(int i = 0; i < eateries.size(); i++){
            if(eateries.get(i).getEateryId().equalsIgnoreCase(updatedEatery.getEateryId())){
                eateries.set(i, updatedEatery);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Eatery> searchEateries(String eatery){
        ArrayList<Eatery> results = new ArrayList<>();
        for (Eatery e : eateries){
            if(e.getEateryId().toLowerCase().contains(eatery.toLowerCase()) ||
            e.getEateryName().toLowerCase().contains(eatery.toLowerCase())){
                results.add(e);
            }   
        }
        return results;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public Customer findCustomerById(String customerId){
        for (Customer c : customers){
            if(c.getCustomerId() == customerId){
                return c;
            }
        }
        return null;
    }

    public boolean updateCustomer(Customer updatedCustomer){
        for(int i = 0; i < customers.size(); i++){
            if(customers.get(i).getCustomerId() == updatedCustomer.getCustomerId()){
                customers.set(i, updatedCustomer);
                return true;
            }
        }
        return false;
    }

    public boolean removeCustomer(String customerId) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerId() == customerId) {
                customers.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Customer> searchCustomers(String keyword) {
        ArrayList<Customer> results = new ArrayList<>();
        for (Customer c : customers) {
            if (String.valueOf(c.getCustomerId()).contains(keyword) ||
                c.getCustomerName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(c);
            }
        }
        return results;
    }

    public Account findAccountById(String accountId) {
        for (Account acc : accounts) {
            if (acc.getAccountId().equalsIgnoreCase(accountId)) {
                return acc;
            }
        }
        return null;
    }

    public boolean updateAccount(Account updatedAccount) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountId().equalsIgnoreCase(updatedAccount.getAccountId())) {
                accounts.set(i, updatedAccount);
                return true;
            }
        }
        return false;
    }

    public boolean removeAccount(String accountId) {
        for(int i = 0; i < accounts.size(); i++){
            if(accounts.get(i).getAccountId().equalsIgnoreCase(accountId)){
                accounts.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Account> searchAccounts(String keyword) {
        ArrayList<Account> results = new ArrayList<>();
        for (Account acc : accounts) {
            if (acc.getAccountId().toLowerCase().contains(keyword.toLowerCase()) ||
                acc.getFirstName().toLowerCase().contains(keyword.toLowerCase()) ||
                acc.getLastName().toLowerCase().contains(keyword.toLowerCase()) ||
                acc.getEmail().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(acc);
            }
        }
        return results;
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
