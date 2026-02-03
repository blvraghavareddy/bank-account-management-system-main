package services;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import models.Account;

public class FileService {
    private static final String FILE_NAME = "data/accounts.dat";

    public static void saveAccounts(Map<Integer, Account> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (Exception e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<Integer, Account> loadAccounts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (HashMap<Integer, Account>) ois.readObject();
        } catch (Exception e) {
            return new HashMap<>();
        }
    }
}
