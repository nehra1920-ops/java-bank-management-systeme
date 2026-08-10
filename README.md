# 🏦 Bank Management System — V3

A console-based **Bank Management System built in Java** to practice core Java programming, Arrays, ArrayLists, loops, methods, conditional logic, and basic data management.

This project is being developed progressively as I learn Java and DSA concepts, with new features added in each version.

---

## 🚀 Version 3 Features

### 👤 Account Management
- Create a new bank account
- Store account holder name
- Store account number
- Set account PIN
- Set initial account balance
- Search accounts using account number

### 🔐 PIN Authentication
- PIN verification before accessing account transactions
- Prevents unauthorized access to account operations
- Supports PIN validation for account-specific actions

### 💰 Banking Operations
- Deposit money
- Withdraw money
- Check current balance
- Validate invalid deposit/withdrawal amounts
- Prevent withdrawals when the balance is insufficient

### 📜 Transaction History
- Maintain transaction history separately for each account
- Record deposits
- Record withdrawals
- Display previous transactions for the logged-in account

### 💸 Money Transfer
- Transfer money between two existing accounts
- Verify sender account
- Verify receiver account
- Check available sender balance
- Deduct money from sender
- Add money to receiver
- Record the transfer in transaction history

---

## 🛠️ Technologies & Concepts

- ☕ Java
- `ArrayList`
- `ArrayList<ArrayList<String>>`
- `for` loops
- `if / else`
- Methods
- Variables and data types
- Array indexing
- Searching through ArrayLists
- `get()`
- `add()`
- `set()`
- Basic input validation

---

## 📂 Current Data Structure

The project currently uses separate ArrayLists to manage account information.

```text
Account Index
     │
     ├── Account Holder Name
     ├── Account Number
     ├── PIN
     ├── Bank Balance
     └── Transaction History