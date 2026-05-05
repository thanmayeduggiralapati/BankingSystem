# Banking System

A console-based banking application built in Java that simulates core banking operations.

## Features

- Create savings accounts
- Deposit and withdraw money
- Transfer funds between accounts
- View mini statement (last 5 transactions)
- Check account balance
- PIN authentication (stored securely as SHA-256 hash)
- Data persistence using file serialization

## Project Structure

```
BankingSystem/
└── src/
    └── com/bankapp/
        ├── app/
        │   └── ConsoleApp.java       # Entry point, handles user input
        ├── exception/
        │   ├── AccountNotFoundException.java
        │   ├── InsufficientFundsException.java
        │   └── InvalidInputException.java
        ├── model/
        │   ├── Account.java          # Base account class
        │   ├── SavingsAccount.java   # Enforces minimum balance of 1000
        │   └── Transaction.java      # Transaction record
        ├── service/
        │   └── BankService.java      # Core banking logic
        └── store/
            └── FileDataStore.java    # File-based data persistence
```

## How to Run

### Using Eclipse
1. Import the project: `File > Import > Existing Projects into Workspace`
2. Select the `BankingSystem` folder
3. Run `ConsoleApp.java` as a Java Application

### Using Command Line
```bash
# Compile
javac -d bin src/com/bankapp/**/*.java src/com/bankapp/app/ConsoleApp.java

# Run
java -cp bin com.bankapp.app.ConsoleApp
```

## Notes

- Savings accounts require a minimum balance of **₹1000** at all times
- PIN must be exactly **4 digits**
- Initial deposit must be at least **₹1000**
- Account data is saved locally in `.dat` files (not included in the repo)
