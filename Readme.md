# Banking Management System

A simple console-based Banking Management System built using **Java, JDBC, and MySQL**. This project demonstrates core backend concepts like database connectivity, user authentication, and basic banking operations such as account creation and money transfers.

---

## 📌 Features

* User registration and login
* Open new bank accounts
* Credit and debit money
* Transfer money between accounts
* Check account balance
* Secure data storage using MySQL

---

## 🏗️ Project Structure

The project is divided into clear logical components:

### 1️⃣ Accounts

Handles all account-related operations:

* `open_account()`
* `generate_account_number()`
* `get_account_number()`
* `account_exists()`

### 2️⃣ User

Manages user authentication:

* `register()`
* `login()`
* `user_exist()`

### 3️⃣ Account Manager

Handles financial transactions:

* `credit_money()`
* `debit_money()`
* `transfer_money()`
* `check_balance()`

### 4️⃣ Banking App

Main entry point of the application:

* Loads JDBC driver
* Connects to MySQL database
* Displays main menu
* Creates required class instances

---

## 🛠️ Technologies Used

* Java (Core Java)
* JDBC (Java Database Connectivity)
* MySQL
* Maven / MySQL Connector J

---

## 🗄️ Database Schema

### User Table

* full_name (VARCHAR)
* email (PRIMARY KEY)
* password (VARCHAR)

### Accounts Table

* account_number (PRIMARY KEY)
* full_name
* email (UNIQUE)
* balance
* security_pin

---

## ⚙️ Setup Instructions

1. Clone the repository
2. Create a MySQL database named `bank_db`
3. Create required tables using the provided SQL scripts
4. Add MySQL Connector/J to the project (or Maven dependency)
5. Update database credentials in the code
6. Run `BankingApp.java`

---

## ▶️ How to Run

```bash
javac BankingApp.java
java BankingApp
```

---

## 🚀 Future Improvements

* Password hashing
* Transaction history
* Admin panel
* Better exception handling
* GUI or web interface

---
