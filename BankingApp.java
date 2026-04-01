import java.util.Scanner;

public class BankingApp {

    private Bank bank;
    private Scanner sc;

    public BankingApp() {
        bank = Bank.loadData();
        sc = new Scanner(System.in);
    }

    public void run() {
        printBanner();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> createAccount();
                case 2 -> loginMenu();
                case 3 -> { System.out.println("\n  Thank you for banking with JavaBank! Goodbye.\n"); running = false; }
                default -> System.out.println("  [Invalid choice. Try again.]");
            }
        }
        sc.close();
    }

    // ─── Menus ──────────────────────────────────────────────────────────────────

    private void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║       JAVABANK - BANKING SYSTEM      ║");
        System.out.println("  ║          Console Edition v1.0        ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println();
    }

    private void printMainMenu() {
        System.out.println("  ┌─────────────────────────────┐");
        System.out.println("  │         MAIN MENU           │");
        System.out.println("  ├─────────────────────────────┤");
        System.out.println("  │  1. Create New Account      │");
        System.out.println("  │  2. Login to Account        │");
        System.out.println("  │  3. Exit                    │");
        System.out.println("  └─────────────────────────────┘");
    }

    private void printDashboard(Account acc) {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.printf ("  ║  Welcome, %-27s ║%n", acc.getHolderName() + "!");
        System.out.printf ("  ║  A/C No : %-27s ║%n", acc.getAccountNumber());
        System.out.printf ("  ║  Balance: ₹%-26.2f ║%n", acc.getBalance());
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println();
        System.out.println("  ┌─────────────────────────────┐");
        System.out.println("  │         ACCOUNT MENU        │");
        System.out.println("  ├─────────────────────────────┤");
        System.out.println("  │  1. Deposit                 │");
        System.out.println("  │  2. Withdraw                │");
        System.out.println("  │  3. Fund Transfer           │");
        System.out.println("  │  4. Transaction History     │");
        System.out.println("  │  5. Logout                  │");
        System.out.println("  └─────────────────────────────┘");
    }

    // ─── Account Creation ───────────────────────────────────────────────────────

    private void createAccount() {
        System.out.println("\n  ── CREATE NEW ACCOUNT ──────────────────");
        System.out.print("  Full Name     : ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) { System.out.println("  [Name cannot be empty.]"); return; }

        String pin = readPin();
        if (pin == null) return;

        double initial = readAmount("  Initial Deposit (min ₹500): ");
        if (initial < 500) { System.out.println("  [Minimum initial deposit is ₹500.]"); return; }

        Account acc = bank.createAccount(name, pin, initial);
        System.out.println("\n  ✔ Account created successfully!");
        System.out.println("  ► Your Account Number: " + acc.getAccountNumber());
        System.out.println("  ► Please save this number for login.\n");
    }

    // ─── Login ──────────────────────────────────────────────────────────────────

    private void loginMenu() {
        System.out.println("\n  ── LOGIN ────────────────────────────────");
        System.out.print("  Account Number: ");
        String accNo = sc.nextLine().trim().toUpperCase();
        System.out.print("  PIN           : ");
        String pin = sc.nextLine().trim();

        Account acc = bank.login(accNo, pin);
        if (acc == null) {
            System.out.println("\n  ✘ Invalid account number or PIN.\n");
            return;
        }
        System.out.println("\n  ✔ Login successful!");
        accountSession(acc);
    }

    // ─── Account Session ────────────────────────────────────────────────────────

    private void accountSession(Account acc) {
        boolean loggedIn = true;
        while (loggedIn) {
            printDashboard(acc);
            int choice = readInt("  Enter choice: ");
            switch (choice) {
                case 1 -> doDeposit(acc);
                case 2 -> doWithdraw(acc);
                case 3 -> doTransfer(acc);
                case 4 -> showHistory(acc);
                case 5 -> { System.out.println("\n  Logged out successfully.\n"); loggedIn = false; }
                default -> System.out.println("  [Invalid choice.]");
            }
        }
    }

    // ─── Transactions ───────────────────────────────────────────────────────────

    private void doDeposit(Account acc) {
        System.out.println("\n  ── DEPOSIT ──────────────────────────────");
        double amount = readAmount("  Enter amount to deposit: ₹");
        if (bank.deposit(acc, amount)) {
            System.out.printf("  ✔ ₹%.2f deposited. New Balance: ₹%.2f%n%n", amount, acc.getBalance());
        } else {
            System.out.println("  ✘ Invalid amount.\n");
        }
    }

    private void doWithdraw(Account acc) {
        System.out.println("\n  ── WITHDRAW ─────────────────────────────");
        System.out.printf("  Current Balance: ₹%.2f%n", acc.getBalance());
        double amount = readAmount("  Enter amount to withdraw: ₹");
        if (bank.withdraw(acc, amount)) {
            System.out.printf("  ✔ ₹%.2f withdrawn. New Balance: ₹%.2f%n%n", amount, acc.getBalance());
        } else {
            System.out.println("  ✘ Insufficient balance or invalid amount.\n");
        }
    }

    private void doTransfer(Account acc) {
        System.out.println("\n  ── FUND TRANSFER ────────────────────────");
        System.out.printf("  Your Balance: ₹%.2f%n", acc.getBalance());
        System.out.print("  Receiver A/C Number: ");
        String receiverAcc = sc.nextLine().trim();
        double amount = readAmount("  Enter amount to transfer: ₹");

        String result = bank.transfer(acc, receiverAcc, amount);
        if (result.equals("SUCCESS")) {
            System.out.printf("  ✔ ₹%.2f transferred to %s. New Balance: ₹%.2f%n%n",
                    amount, receiverAcc.toUpperCase(), acc.getBalance());
        } else {
            System.out.println("  ✘ Transfer failed: " + result + "\n");
        }
    }

    private void showHistory(Account acc) {
        System.out.println("\n  ── TRANSACTION HISTORY ──────────────────");
        System.out.println("  Account: " + acc.getAccountNumber() + " | " + acc.getHolderName());
        System.out.println("  ─────────────────────────────────────────");
        var history = acc.getTransactionHistory();
        if (history.isEmpty()) {
            System.out.println("  No transactions found.");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.printf("  %2d. %s%n", i + 1, history.get(i));
            }
        }
        System.out.println("  ─────────────────────────────────────────\n");
    }

    // ─── Helpers ────────────────────────────────────────────────────────────────

    private int readInt(String prompt) {
        System.out.print(prompt);
        try {
            int val = Integer.parseInt(sc.nextLine().trim());
            return val;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private double readAmount(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String readPin() {
        System.out.print("  Set 4-digit PIN : ");
        String pin = sc.nextLine().trim();
        if (!pin.matches("\\d{4}")) {
            System.out.println("  [PIN must be exactly 4 digits.]");
            return null;
        }
        System.out.print("  Confirm PIN     : ");
        String confirm = sc.nextLine().trim();
        if (!pin.equals(confirm)) {
            System.out.println("  [PINs do not match.]");
            return null;
        }
        return pin;
    }
}
