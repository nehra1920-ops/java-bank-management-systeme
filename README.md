# 🏦 Java Bank Management System

A console-based Bank Management System built with Java to practice and apply Object-Oriented Programming concepts through a real-world project.

The project is being developed incrementally, with the goal of evolving a basic banking application into a well-structured and maintainable OOP project.

---

## 🚧 Project Status

**Currently in active development**

The core banking workflow is functional. Advanced OOP concepts, validation, testing, and further architectural improvements are being implemented progressively.

---

## ✨ Features

### 👤 Account Management

- Create a new bank account
- Store account holder name
- Assign account number
- Set account PIN
- Set initial account balance

### 🔐 Authentication

- Account number based login
- PIN verification
- Login and logout flow
- Invalid account and PIN handling

### 💳 Banking Operations

- Check account balance
- Deposit money
- Withdraw money
- Transfer money between accounts

### 📊 Transaction Management

- Record deposits
- Record withdrawals
- Record transfers
- Store transaction amount
- Store transaction type
- Store transaction description
- Automatically record transaction date and time
- View transaction history

### 🖥️ Application Flow

- Main menu
- Account creation
- Login
- Banking menu
- Multiple operations during a login session
- Logout
- Exit application

---

## 🧠 OOP Concepts Currently Used

This project is being developed specifically to apply Object-Oriented Programming concepts in a practical environment.

### Encapsulation

Account information such as balance, account number, and PIN is kept private and controlled through methods.

```java
private double bankBalance;
private int accountNumber;
private long pin;