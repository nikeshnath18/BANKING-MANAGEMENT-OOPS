# JavaBank - Banking Management System
A console-based Banking Management System built in Java.

## Project Structure
```
BankingSystem/
├── Main.java          # Entry point
├── BankingApp.java    # UI controller (menus, user interaction)
├── Bank.java          # Core banking logic + file persistence
├── Account.java       # Account model
└── README.md
```

## Features
- **Account Creation** – Register with name, 4-digit PIN, initial deposit (min ₹500)
- **Login** – Authenticate with Account Number + PIN
- **Deposit / Withdraw** – With balance validation
- **Fund Transfer** – Transfer between accounts with error handling
- **Transaction History** – Full log per account
- **Data Persistence** – Saved to `bank_data.ser` automatically

## How to Compile & Run

### Step 1 – Compile all files
```bash
javac *.java
```

### Step 2 – Run the application
```bash
java Main
```

## Sample Flow
```
1. Choose "Create New Account" → note your Account Number (e.g. ACC1001)
2. Choose "Login" → enter ACC1001 + your PIN
3. Deposit, Withdraw, Transfer, or View History
```

## Concepts Used
- Object-Oriented Programming (classes, encapsulation)
- Java Collections (HashMap, ArrayList)
- File Serialization (ObjectInputStream / ObjectOutputStream)
- Input validation and error handling
