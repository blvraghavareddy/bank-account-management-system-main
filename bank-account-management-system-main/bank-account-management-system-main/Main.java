import java.util.*;
import models.*;
import services.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();

        while (true) {
            System.out.println("\n===== Welcome to Console Bank =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Choose Account Type (Savings/Current): ");
                    String type = sc.nextLine();
                    System.out.print("Set a 4-digit PIN: ");
                    String pin = sc.next();
                    Account acc = bank.register(name, type, pin);
                    System.out.println("✅ Account Created! Your Account No: " + acc.getAccountNo());
                }
                case 2 -> {
                    System.out.print("Enter Account No: ");
                    int accNo = sc.nextInt();
                    System.out.print("Enter PIN: ");
                    String pin = sc.next();
                    Account user = bank.login(accNo, pin);
                    if (user == null) {
                        System.out.println("❌ Invalid Account or PIN!");
                        break;
                    }
                    System.out.println("✅ Login Successful! Welcome " + user.getName());
                    boolean loggedIn = true;
                    while (loggedIn) {
                        System.out.println("\n--- Banking Menu ---");
                        System.out.println("1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Transfer");
                        System.out.println("4. Check Balance");
                        System.out.println("5. Mini Statement");
                        System.out.println("6. Logout");
                        System.out.print("Enter choice: ");
                        int opt = sc.nextInt();

                        switch (opt) {
                            case 1 -> {
                                System.out.print("Enter amount: ");
                                double dep = sc.nextDouble();
                                user.deposit(dep);
                                bank.save();
                                System.out.println("✅ Deposited! Balance: " + user.getBalance());
                            }
                            case 2 -> {
                                System.out.print("Enter amount: ");
                                double wd = sc.nextDouble();
                                if (user.withdraw(wd)) {
                                    bank.save();
                                    System.out.println("✅ Withdrawn! Balance: " + user.getBalance());
                                } else {
                                    System.out.println("❌ Insufficient balance!");
                                }
                            }
                            case 3 -> {
                                System.out.print("Enter Receiver AccNo: ");
                                int recv = sc.nextInt();
                                System.out.print("Enter amount: ");
                                double amt = sc.nextDouble();
                                Account recvAcc = bank.login(recv, bank.login(recv, "") == null ? "" : bank.login(recv, "").getPin());
                                if (recvAcc != null && user.getBalance() >= amt) {
                                    user.transfer(recvAcc, amt);
                                    bank.save();
                                    System.out.println("✅ Transferred " + amt + " to " + recvAcc.getName());
                                } else {
                                    System.out.println("❌ Transfer failed!");
                                }
                            }
                            case 4 -> System.out.println("💰 Balance: " + user.getBalance());
                            case 5 -> {
                                System.out.println("📜 Last Transactions:");
                                for (String t : user.getTransactions()) System.out.println(" - " + t);
                            }
                            case 6 -> {
                                loggedIn = false;
                                System.out.println("🔒 Logged out.");
                            }
                            default -> System.out.println("Invalid choice!");
                        }
                    }
                }
                case 3 -> {
                    System.out.println("👋 Thank you for using Console Bank!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
