package models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    protected int accountNo;
    protected String name;
    protected String pin;
    protected double balance;
    protected List<String> transactions = new ArrayList<>();

    public Account(int accountNo, String name, String pin) {
        this.accountNo = accountNo;
        this.name = name;
        this.pin = pin;
        this.balance = 0.0;
        addTransaction("Account created with balance 0");
    }

    public int getAccountNo() { return accountNo; }
    public String getName() { return name; }
    public String getPin() { return pin; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        balance += amount;
        addTransaction("Deposited: " + amount);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        addTransaction("Withdrew: " + amount);
        return true;
    }

    public void transfer(Account toAcc, double amount) {
        if (withdraw(amount)) {
            toAcc.deposit(amount);
            addTransaction("Transferred " + amount + " to AccNo: " + toAcc.accountNo);
        }
    }

    public void addTransaction(String detail) {
        if (transactions.size() == 5) transactions.remove(0);
        transactions.add(detail);
    }

    public List<String> getTransactions() {
        return transactions;
    }

    public abstract String getAccountType();
}
