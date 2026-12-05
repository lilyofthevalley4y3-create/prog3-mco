package controller;

import model.Account;
import model.Eatery;
import service.Repository;

import java.util.ArrayList;

public class EateryController {
    private Repository repository;
    private ArrayList<Eatery> eatery;
    private Account account;

    public EateryController(Repository repository) {
        this.repository = repository;
        this.eatery = repository.getAllEateries();
    }

    public EateryController(ArrayList<Eatery> eatery, Account account) {
        setEatery(eatery);
        setAccount(account);
    }

    public boolean registerEatery(Eatery newEatery) {
        if(!eatery.contains(newEatery)) {
            this.eatery.add(newEatery);
            return true;
        } else return false;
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
        Account foundAccount = repository.findAccountEmail(email);
        if (foundAccount != null && foundAccount.getPassword().equals(password)) {
            this.account = foundAccount; 
            return true;
        }
        return false;
    }

    @Deprecated
    public boolean canManage(Account account, Eatery eatery) {
        return true;
    }

    public Account getAccount() {
        return account;
    }
    public void setEatery(ArrayList<Eatery> eatery) {
        this.eatery = eatery;
    }
    public void setAccount(Account account) {
        this.account = account;
    }
}
