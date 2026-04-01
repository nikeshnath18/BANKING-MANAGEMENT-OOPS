import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    private String accountNumber;
    private String holderName;
    private String pin; // stored as plain string for simplicity
    private double balance;
    private List<String> transactionHistory;

    public Account(String accountNumber, String holderName, String pin, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with initial deposit: ₹" + initialDeposit);
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getHolderName()    { return holderName; }
    public String getPin()           { return pin; }
    public double getBalance()       { return balance; }
    public List<String> getTransactionHistory() { return transactionHistory; }

    // Deposit
    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: ₹" + amount + " | Balance: ₹" + balance);
    }

    // Withdraw
    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        transactionHistory.add("Withdrawn: ₹" + amount + " | Balance: ₹" + balance);
        return true;
    }

    // Record incoming transfer
    public void receiveTransfer(double amount, String fromAccount) {
        balance += amount;
        transactionHistory.add("Transfer received ₹" + amount + " from A/C " + fromAccount + " | Balance: ₹" + balance);
    }

    // Record outgoing transfer
    public void sendTransfer(double amount, String toAccount) {
        balance -= amount;
        transactionHistory.add("Transfer sent ₹" + amount + " to A/C " + toAccount + " | Balance: ₹" + balance);
    }

    public boolean validatePin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    @Override
    public String toString() {
        return String.format("A/C: %s | Name: %s | Balance: ₹%.2f", accountNumber, holderName, balance);
    }
}
