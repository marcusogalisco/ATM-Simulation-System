# ATM Simulation System

A Java-based console application that simulates basic ATM operations, including user authentication, balance inquiry, and cash withdrawal. This project demonstrates object-oriented programming concepts and exception handling.

## Project Overview

The ATM Simulation System allows users to log in using an account number and PIN, check their account balance, withdraw money, and exit the application. It also validates user input and locks an account after three incorrect PIN attempts.

## Features

- **Account Login** – Authenticate users using an account number and PIN.
- **Account Locking** – Lock an account after three incorrect PIN attempts.
- **Balance Inquiry** – Display the current account balance.
- **Cash Withdrawal** – Withdraw money if the amount is valid and sufficient funds are available.
- **Input Validation** – Reject invalid withdrawal amounts.
- **Balance Updating** – Automatically update the balance after a successful withdrawal.
- **Exception Handling** – Handle insufficient funds and invalid withdrawal amounts.
- **Menu-Driven Interface** – Navigate through the ATM using a console menu.

## Object-Oriented Programming Concepts

- **Encapsulation** – Protect account data using private fields and methods.
- **Inheritance** – Use specialized account classes that inherit from a common account class.
- **Polymorphism** – Allow account subclasses to provide specialized behavior.
- **Abstraction** – Define common account behavior through an abstract class.
- **Exception Handling** – Manage errors during ATM transactions.

## Technologies Used

- Java
- Java Development Kit (JDK)
- Command Prompt or Terminal
- Visual Studio Code or another Java-compatible IDE

## Project Structure

```text
ATM-Simulation-System/
├── src/
│   ├── Account.java
│   ├── SavingsAccount.java
│   ├── CheckingAccount.java
│   ├── ATM.java
│   ├── Main.java
│   ├── InvalidAmountException.java
│   └── InsufficientFundsException.java
├── docs/
│   ├── Test-Cases.md
│   └── UML-Class-Diagram.md
├── screenshots/
│   └── README.txt
├── .gitignore
└── README.md
```

## Requirements

- Java Development Kit (JDK) installed
- A code editor or terminal
- Basic knowledge of Java

## How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/marcusogalisco/ATM-Simulation-System.git
```

### 2. Open the Project Folder

```bash
cd ATM-Simulation-System
```

### 3. Compile the Java Files

```bash
javac -d out src/*.java
```

### 4. Run the Application

```bash
java -cp out Main
```

## Demo Accounts

Use these sample accounts to test the application.

| Account Type | Account Number | PIN |
|---|---|---|
| Savings Account | `1001001` | `1234` |
| Checking Account | `2002002` | `5678` |

**Note:** These are demonstration credentials for an educational project only. Do not use real banking information.

## ATM Menu

The application provides the following options:

1. Balance Inquiry
2. Withdraw Money
3. Exit

## Validation Rules

- Users must provide a valid account number and PIN.
- An account is locked after three incorrect PIN attempts.
- Withdrawal amounts must be greater than zero.
- Withdrawal amounts must be in multiples of 100.
- Withdrawals cannot exceed the available balance.
- Successful withdrawals update the account balance.

## Testing

The application can be tested using the scenarios documented in [`docs/Test-Cases.md`](docs/Test-Cases.md), including successful login, incorrect PIN attempts, balance inquiry, valid withdrawals, and invalid withdrawal amounts.

## Project Limitations

- Account information is stored in memory and resets when the application restarts.
- The application does not connect to a real bank or database.
- PINs are demonstration credentials and are not stored using production-grade security.
- The application uses a console-based interface.

## Project Purpose

This project was developed for educational purposes to demonstrate Java programming, object-oriented design, validation, and exception handling through a simple ATM simulation.

## Contributors

- Cedrick P. Atienza
- John Lawrence B. Harina
- Marcus Gabriel B. Ogalisco

## Disclaimer

This application is for educational and demonstration purposes only. It is not intended for real banking transactions.
