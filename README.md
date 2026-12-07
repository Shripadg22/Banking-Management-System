# Banking Management System

A console-based Banking Management System developed using Java. This application allows users to create bank accounts, deposit money, withdraw money, check balances, and view transaction history.

## Features

- Create Bank Account
- Deposit Money
- Withdraw Money
- Check Account Balance
- View Account Details
- Transaction History
- Input Validation

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- VS Code

## Project Structure

```text
BankingManagementSystem/
│
├── src/
│   ├── Main.java
│   └── BankAccount.java
│
├── out/
└── README.md
```

## How to Run

1. Install Java JDK.
2. Open the project in VS Code.
3. Open the terminal.
4. Compile the Java files:

```bash
javac -d out src/*.java
```

5. Run the application:

```bash
java -cp out Main
```

## Note

This project currently stores account and transaction information in memory. Data is reset when the application closes.

## Author

Shripad Ghayal