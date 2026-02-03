package models;

public class SavingsAccount extends Account {
    private static final long serialVersionUID = 1L;

    public SavingsAccount(int accountNo, String name, String pin) {
        super(accountNo, name, pin);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}
