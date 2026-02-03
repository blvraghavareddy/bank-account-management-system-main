package services;

import java.util.*;
import models.*;

public class BankService {
    private Map<Integer, Account> accounts = new HashMap<>();
    private int accountCounter = 1000;

    public BankService() {
        accounts = FileService.loadAccounts();
        if (!accounts.isEmpty()) {
            accountCounter = Collections.max(accounts.keySet());
        }
    }

    public Account register(String name, String type, String pin) {
        int newAccNo = ++accountCounter;
        Account acc;
        if (type.equalsIgnoreCase("Savings")) {
            acc = new SavingsAccount(newAccNo, name, pin);
        } else {
            acc = new CurrentAccount(newAccNo, name, pin);
        }
        accounts.put(newAccNo, acc);
        FileService.saveAccounts(accounts);
        return acc;
    }

    public Account login(int accNo, String pin) {
        if (accounts.containsKey(accNo) && accounts.get(accNo).getPin().equals(pin)) {
            return accounts.get(accNo);
        }
        return null;
    }

    public void save() {
        FileService.saveAccounts(accounts);
    }
}
