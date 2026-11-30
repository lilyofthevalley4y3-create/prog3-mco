package controller;

import model.Account;
import model.Eatery;

import java.util.ArrayList;

public class EateryController {
    private ArrayList<Eatery> eatery;
    private Account account;

    public EateryController(Eatery eatery, Account account) {
        this.eatery = new ArrayList<>();
        registerEatery(eatery);
        setAccount(account);
    }

    public void registerEatery(Eatery newEatery) {
        if (!eatery.contains(newEatery)) {
            this.eatery.add(newEatery);
        }
    }
    public boolean updateEatery(Eatery updatedEatery) {
        for(int i = 0; i < eatery.size(); i++) {
            if(eatery.get(i).getEateryId().equals(updatedEatery.getEateryId())) {
                eatery.set(i, updatedEatery);
                return true;
            }
        }
        return false;
    }
    public boolean deleteEatery(String eateryId, Eatery eatery) {
        if(eatery.getEateryId().equals(eateryId)){
            eatery = null;
            return true;
        } else return false;
    }

    public boolean addAccount(Account newAccount) {
        if(account.getAccountId().equals(newAccount.getAccountId())) {
            account = newAccount;
            return true;
        } else return false;
    }
    public boolean logIn(String email, String password) {
        return account.getEmail().equals(email) && account.getPassword().equals(password);
    }
    public boolean canManage(Account account, Eatery eatery) {
        return true;
    }


    public Account getAccount() {
        return account;
    }
    public void setAccount(Account account) {
        this.account = account;
    }
}
