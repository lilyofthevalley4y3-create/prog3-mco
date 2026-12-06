package model;

public class Account {
    private String accountId;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Role role;
    private String eateryId;

    public Account(String accountId, String firstName, String lastName, String email, String password, Role role) {
        setAccountId(accountId);
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
        setPassword(password);
        setRole(role);
    }

    public String getAccountId() {
        return accountId;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }
    public Role getRole() {
        return role;
    }
    public String getEateryId() {
        return eateryId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setRole(Role role) {
        this.role = role;
    }
    public void setEateryId(String eateryId) {
        this.eateryId = eateryId;
    }
}
