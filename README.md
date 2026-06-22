# Banking Management System

## Day 09 - Java Swing Project

### Overview

The Banking Management System is a desktop application developed using Java Swing. It simulates basic banking operations such as customer management, account management, deposits, withdrawals, transfers, and mini statement generation.

The project follows Object-Oriented Programming (OOP) principles and uses Java Swing components for the user interface.

---

## Features

### Login System
- Secure login screen
- Username and password validation

### Customer Management
- Create Customer
- Search Customer
- Delete Customer
- Display customers using JTable

### Account Management
- Create Account
- Delete Account
- Display account records using JTable
- Customer validation before account creation

### Banking Operations
- Deposit Money
- Withdraw Money
- Transfer Money between accounts
- Automatic balance updates

### Mini Statement
- View transaction history for a specific account
- Displays all deposits, withdrawals, and transfers

### Data Display
- Dynamic JTable integration
- Real-time updates after every operation

### Validation & Exception Handling
- Required field validation
- Numeric field validation
- Insufficient balance validation
- Account existence validation
- Exception handling using try-catch blocks

---

## Technologies Used

- Java
- Java Swing
- JTable
- DefaultTableModel
- Maven
- Object-Oriented Programming (OOP)

---

## Project Structure

```text
src
└── main
    └── java
        └── org.example
            ├── LoginPage.java
            ├── BankingManagementSystem.java
            ├── Customer.java
            ├── Account.java
            └── Transaction.java
```

---

## OOP Concepts Used

### Customer Class
Stores customer information.

Fields:
- Customer ID
- Customer Name

### Account Class
Stores account information.

Fields:
- Account Number
- Customer ID
- Balance

### Transaction Class
Stores transaction information.

Fields:
- Transaction ID
- Account Number
- Transaction Type
- Amount
- Target Account

---

## Functional Workflow

1. User logs into the system.
2. Customer records are created.
3. Accounts are created for existing customers.
4. Users can:
   - Deposit money
   - Withdraw money
   - Transfer money
5. All transactions are recorded.
6. Mini statements can be generated from transaction history.

---

## Login Credentials

Username:
admin

Password:
1234

---

## How to Run

1. Open the project in IntelliJ IDEA.
2. Build the Maven project.
3. Run `LoginPage.java`.
4. Enter valid login credentials.
5. Access the Banking Management Dashboard.

---

## Author

Tayyaba Anjum

Java Frontend Internship Project
