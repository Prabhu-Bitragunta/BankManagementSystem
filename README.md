# 🏦 Banking Management System (Core Java)

A simple **console-based Banking Management System** developed using **Core Java** to demonstrate Object-Oriented Programming (OOP) concepts such as Encapsulation, Composition, Classes & Objects, and Collections.

This project allows users to manage customer information and perform basic banking operations through a menu-driven console application. Customers are stored in an `ArrayList`, and each customer has their own address and bank account. :contentReference[oaicite:0]{index=0} :contentReference[oaicite:1]{index=1}

---

## 📌 Features

- Add a new customer
- Search customer using Customer ID
- Display all customers
- Delete a customer
- Deposit money
- Withdraw money
- Check account balance
- Automatic account number generation

---

## 🛠️ Technologies Used

- Java
- Eclipse IDE
- Java Collections (ArrayList)
- OOP Concepts
- Console-Based Application

---

## 📂 Project Structure

```
src/
│
├── Main.java
├── Bank.java
├── Customer.java
├── Address.java
└── Account.java
```

---

## 📖 Classes Description

### Main
Handles the menu-driven user interface and performs banking operations based on user input. :contentReference[oaicite:2]{index=2}

### Bank
Maintains the list of customers and provides methods to:
- Add Customer
- Search Customer
- Delete Customer
- Display All Customers :contentReference[oaicite:3]{index=3}

### Customer
Stores customer details such as:
- Customer ID
- Name
- Phone Number
- Gender
- Date of Birth
- Address
- Account :contentReference[oaicite:4]{index=4}

### Address
Stores customer address information including:
- Door Number
- Village
- City
- District
- State
- Pincode :contentReference[oaicite:5]{index=5}

### Account
Handles banking operations:
- Deposit Money
- Withdraw Money
- Check Balance
- Display Account Details
- Auto-generated Account Number :contentReference[oaicite:6]{index=6}

---

## ⚙️ Functionalities

### Add Customer
Creates a new customer along with address and account details.

### Search Customer
Finds a customer using their Customer ID.

### Display Customers
Displays all registered customers.

### Delete Customer
Removes a customer from the bank records.

### Deposit Money
Deposits money into the customer's account.

### Withdraw Money
Withdraws money after validating sufficient balance.

### Check Balance
Displays the current account balance.

---

## ▶️ How to Run

1. Clone the repository.

```
git clone <repository-url>
```

2. Open the project in Eclipse.

3. Run `Main.java`.

4. Choose an option from the menu.

---

## 📷 Sample Menu

```
Welcome to Pradeep Bank of India

1. Add Customer
2. Search Customer
3. Display All Customers
4. Delete Customer
5. Deposit Money
6. Withdraw Money
7. Check Balance
8. Exit
```

---

## 💡 OOP Concepts Used

- Classes & Objects
- Encapsulation
- Composition (HAS-A Relationship)
- Collections (ArrayList)
- Method Calling
- Object Interaction

---

## 🚀 Future Enhancements

- File Handling for Data Persistence
- Login Authentication
- Transaction History
- Money Transfer Between Accounts
- Interest Calculation
- Exception Handling
- GUI using Java Swing or JavaFX
- Database Integration using JDBC & MySQL

---

## 👨‍💻 Author

**Anil Bitragunta**

 B.Tech  Graduate(Information Technology)

Aspiring Java Full Stack Developer
