import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Bank implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String DATA_FILE = "bank_data.ser";

    private Map<String, Account> accounts;
    private int accountCounter;

    public Bank() {
        accounts = new HashMap<>();
        accountCounter = 1000;
    }

    // ─── Persistence ───────────────────────────────────────────────────────────

    public static Bank loadData() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                System.out.println("  [Data loaded from file]\n");
                return (Bank) ois.readObject();
            } catch (Exception e) {
                System.out.println("  [Could not load data, starting fresh]\n");
            }
        }
        return new Bank();
    }

    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(this);
        } catch (IOException e) {
            System.out.println("  [Warning: Could not save data: " + e.getMessage() + "]");
        }
    }

    // ─── Account Operations ─────────────────────────────────────────────────────

    public Account createAccount(String name, String pin, double initialDeposit) {
        accountCounter++;
        String accNo = "ACC" + accountCounter;
        Account account = new Account(accNo, name, pin, initialDeposit);
        accounts.put(accNo, account);
        saveData();
        return account;
    }

    public Account login(String accountNumber, String pin) {
        Account account = accounts.get(accountNumber.toUpperCase());
        if (account != null && account.validatePin(pin)) {
            return account;
        }
        return null;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber.toUpperCase());
    }

    public boolean deposit(Account account, double amount) {
        if (amount <= 0) return false;
        account.deposit(amount);
        saveData();
        return true;
    }

    public boolean withdraw(Account account, double amount) {
        if (amount <= 0) return false;
        boolean success = account.withdraw(amount);
        if (success) saveData();
        return success;
    }

    public String transfer(Account sender, String receiverAccNo, double amount) {
        if (amount <= 0) return "Invalid amount.";
        Account receiver = accounts.get(receiverAccNo.toUpperCase());
        if (receiver == null) return "Receiver account not found.";
        if (sender.getAccountNumber().equals(receiverAccNo.toUpperCase())) return "Cannot transfer to your own account.";
        if (sender.getBalance() < amount) return "Insufficient balance.";

        sender.sendTransfer(amount, receiverAccNo.toUpperCase());
        receiver.receiveTransfer(amount, sender.getAccountNumber());
        saveData();
        return "SUCCESS";
    }
}
