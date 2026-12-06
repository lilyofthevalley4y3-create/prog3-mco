package controller;

import java.util.ArrayList;
import model.Account;
import model.Eatery;
import service.Repository;

public class EateryController {
    private final Repository repository;
    private Account account;

    public EateryController(Repository repository) {
        this.repository = repository;
    }

    public boolean registerEatery(Eatery newEatery) {
        if (newEatery != null && newEatery.getEateryId() != null) {
            return repository.addEatery(newEatery);
        }
        return false;
    }

    public boolean updateEatery(Eatery updatedEatery) {
        if (updatedEatery != null) {
            return repository.updateEatery(updatedEatery);
        }
        return false;
    }

    public boolean deleteEatery(String eateryId) {
        if (eateryId != null && !eateryId.isEmpty()) {
            return repository.removeEatery(eateryId);
        }
        return false;
    }

    public Eatery getEatery(String eateryId) {
        return repository.findEateryById(eateryId);
    }

    public Eatery getEateryId(String eateryId) {
        return repository.findEateryById(eateryId);
    }

    public ArrayList<Eatery> getEateries() {
        return repository.getAllEateries();
    }

    public boolean addAccount(Account newAccount) {
        boolean added = false;
        if (newAccount != null && repository.findAccountById(newAccount.getAccountId()) == null && repository.findAccountEmail(newAccount.getEmail()) == null) {
            repository.addAccount(newAccount);
            return true;
        }
        return false;
    }

    public boolean logIn(String email, String password) {
        Account found = repository.findAccountEmail(email);
        if (found != null && found.getPassword().equals(password)) {
            this.account = found;
            return true;
        }
        return false;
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
