package models;

public class CurrentAccount extends Account {
    private static final long serialVersionUID = 1L;

    public CurrentAccount(int accountNo, String name, String pin) {
        super(accountNo, name, pin);
    }

    @Override
    public String getAccountType() {
        return "Current";
    }
}
