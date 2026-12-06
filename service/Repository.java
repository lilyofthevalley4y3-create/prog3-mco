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
import model.User;

public class Repository{
    private ArrayList<User> users;
    private ArrayList<Account> accounts;
    private ArrayList<Eatery> eateries;
    private ArrayList<Customer> customers;
    private ArrayList<MenuItem> menuItems;
    private ArrayList<Ingredient> ingredients;
    private ArrayList<Order> orders;
    private ArrayList<OrderStage> orderStages;

    public Repository(){
        this.users = new ArrayList<>();
        this.accounts = new ArrayList<>();
        this.eateries = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.menuItems = new ArrayList<>();
        this.ingredients = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.orderStages = new ArrayList<>();

        seedData();
    }

    private void seedData(){
        orderStages.add(new OrderStage("S01", "Placed"));
        orderStages.add(new OrderStage("S02", "Preparing"));
        orderStages.add(new OrderStage("S03", "Ready"));
        orderStages.add(new OrderStage("S04", "Completed"));

        Account testAccount = new Account("ACC-01", "Potima", "Orolfo", "potima@gmail.com", "hello123", Role.OWNER);
        testAccount.setEateryId("E01");
        addAccount(testAccount);

        Account mcdoAccount = new Account("ACC-02", "Aisha", "Tesorero", "aisha@gmail.com", "hello123", Role.OWNER);
        mcdoAccount.setEateryId("E02");
        addAccount(mcdoAccount);

        Eatery jollibee = new Eatery("E01", "Jollibee", "09171234567", "University Hall", true);
        Eatery mcdo = new Eatery("E02", "McDonald's", "09181234567", "Main Gate", true);
        addEatery(jollibee);
        addEatery(mcdo);

        Ingredient chicken = seedIngredient("I01", "Fried chicken", true);
        Ingredient rice = seedIngredient("I02", "Rice", true);
        Ingredient noodles = seedIngredient("I03", "Spaghetti noodles", true);
        Ingredient peachMango = seedIngredient("I04", "Peach mango filling", true);
        Ingredient cola = seedIngredient("I05", "Cola syrup", true);
        Ingredient iceCream = seedIngredient("I06", "Ice cream", true);
        Ingredient patty = seedIngredient("I07", "Beef patty", true);
        Ingredient bun = seedIngredient("I08", "Burger bun", true);
        Ingredient potato = seedIngredient("I09", "Potato", true);

        seedItem(jollibee, "M01", "Chickenjoy w/ Rice", "1pc fried chicken with rice", Category.SOLO_MEALS, 99.0, chicken, rice);
        seedItem(jollibee, "M02", "Jolly Spaghetti", "Sweet-style spaghetti with hotdog", Category.BUDGET_MEALS, 65.0, noodles);
        seedItem(jollibee, "M03", "Peach Mango Pie", "Crispy pie with peach mango filling", Category.DESSERT, 45.0, peachMango);
        seedItem(jollibee, "M04", "Coke Float", "Cola topped with vanilla ice cream", Category.BEVERAGES, 59.0, cola, iceCream);

        seedItem(mcdo, "M05", "Big Mac", "Double beef patty burger", Category.SOLO_MEALS, 189.0, patty, bun);
        seedItem(mcdo, "M06", "Chicken McDo w/ Rice", "1pc crispy chicken with rice", Category.BUDGET_MEALS, 99.0, chicken, rice);
        seedItem(mcdo, "M07", "Large Fries", "Golden french fries", Category.ADDONS, 79.0, potato);
        seedItem(mcdo, "M08", "McFlurry", "Soft serve with toppings", Category.PROMOS, 75.0, iceCream);
        findMenuItemById("M08").applyDiscount(20);
    }

    private Ingredient seedIngredient(String id, String name, boolean available){
        Ingredient ingredient = new Ingredient(id, name, available);
        addIngredient(ingredient);
        return ingredient;
    }

    private void seedItem(Eatery eatery, String id, String name, String description,
                          Category category, double price, Ingredient... itemIngredients){
        boolean available = true;
        for(Ingredient i : itemIngredients){
            if(!i.getIngredientAvailability()){
                available = false;
            }
        }
        MenuItem item = new MenuItem(id, name, description, category, price, available, null);
        for(Ingredient i : itemIngredients){
            item.addIngredient(i);
        }
        addMenuItem(item);
        eatery.addMenuItem(item);
    }

    public void addAccount(Account account){
        accounts.add(account);
    }

    public Account findAccountEmail(String email){
        for (Account account: accounts){
            if(account.getEmail() != null && account.getEmail().equals(email)){
                return account;
            }
        }
        return null;
    }

    public boolean addEatery(Eatery eatery){
        if(findEateryById(eatery.getEateryId()) != null){
            return false;
        } else {
            eateries.add(eatery);
            users.add(eatery);
            return true;
        }
    }

    public boolean removeEatery(String eateryId) {
        for (int i = 0; i < eateries.size(); i++) {
            if (eateries.get(i).getEateryId().equalsIgnoreCase(eateryId)) {
                eateries.remove(i);
                return true;
            }
        }
        return false;
    }

    public Eatery findEateryById(String eateryId){
        for (int i = 0; i < eateries.size(); i++) {
            if (eateries.get(i).getEateryId().equalsIgnoreCase(eateryId)) {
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
        users.add(customer);
        customers.add(customer);
    }

    public Customer findCustomerById(String customerId){
        for (Customer c : customers){
            if(c.getCustomerId().equalsIgnoreCase(customerId)){
                return c;
            }
        }
        return null;
    }

    public boolean updateCustomer(Customer updatedCustomer){
        for(int i = 0; i < customers.size(); i++){
            if(customers.get(i).getCustomerId().equalsIgnoreCase(updatedCustomer.getCustomerId())){
                customers.set(i, updatedCustomer);
                return true;
            }
        }
        return false;
    }

    public boolean removeCustomer(String customerId) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerId().equalsIgnoreCase(customerId)) {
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

    public boolean updateMenuItem(MenuItem updatedItem){
        for(int i = 0; i < menuItems.size(); i++){
            if(menuItems.get(i).getItemId().equalsIgnoreCase(updatedItem.getItemId())){
                menuItems.set(i, updatedItem);
                return true;
            }
        }
        return false;
    }

    public boolean removeMenuItem(String itemId){
        for(int i = 0; i < menuItems.size(); i++){
            if(menuItems.get(i).getItemId().equalsIgnoreCase(itemId)){
                menuItems.remove(i);
                return true;
            }
        }
        return false;
    }

    public MenuItem findMenuItemById(String itemId){
        for (int i = 0; i < menuItems.size(); i++) {
            if (menuItems.get(i).getItemId().equalsIgnoreCase(itemId)) {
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

    public boolean addIngredient(Ingredient ingredient){
        if(findIngredientById(ingredient.getIngredientId()) != null){
            return false;
        }
        ingredients.add(ingredient);
        return true;
    }

    public Ingredient findIngredientById(String ingredientId){
        for(Ingredient i : ingredients){
            if(i.getIngredientId().equalsIgnoreCase(ingredientId)){
                return i;
            }
        }
        return null;
    }

    public boolean updateIngredient(Ingredient updatedIngredient){
        for(int i = 0; i < ingredients.size(); i++){
            if(ingredients.get(i).getIngredientId().equalsIgnoreCase(updatedIngredient.getIngredientId())){
                ingredients.set(i, updatedIngredient);
                return true;
            }
        }
        return false;
    }

    public boolean removeIngredient(String ingredientId){
        for(int i = 0; i < ingredients.size(); i++){
            if(ingredients.get(i).getIngredientId().equalsIgnoreCase(ingredientId)){
                ingredients.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Ingredient> getAllIngredients(){
        return ingredients;
    }

    public void addOrder(Order order){
        orders.add(order);
    }

    public Order findOrderById(String orderId){
        for(Order o : orders){
            if(o.getOrderId() != null && o.getOrderId().equalsIgnoreCase(orderId)){
                return o;
            }
        }
        return null;
    }

    public boolean updateOrderStage(Order order, OrderStage newStage){
        Order found = findOrderById(order.getOrderId());
        if(found != null){
            found.setCurrentStage(newStage);
            return true;
        }
        return false;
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

    public ArrayList<Order> getOrdersByCustomerId(String customerId) {
        ArrayList<Order> orderList = new ArrayList<>();
        for (Order order : orders) {
            if (order.getCustomer() != null && order.getCustomer().getCustomerId().equalsIgnoreCase(customerId)) {
                orderList.add(order);
            }
        }
        return orderList;
    }

    public ArrayList<OrderStage> getAllOrderStages(){
        return orderStages;
    }

    public OrderStage findOrderStageByName(String stageName){
        for (OrderStage stage : orderStages) {
            if (stage.getOrderStageName().equalsIgnoreCase(stageName)) {
                return stage;
            }
        }
        return null;
    }

    public ArrayList<Order> getAllOrders(){
        return orders;
    }

}
