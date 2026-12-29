# ATM Interface – Java Console Application

## Project Overview
The ATM Interface is a console-based Java application developed using Object-Oriented Programming (OOP) concepts. It simulates basic ATM operations and allows users to securely log in using their User ID and PIN.

Users can perform banking transactions such as withdrawing money, depositing money, transferring funds, and viewing transaction history.

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- ArrayList
- HashMap
- Scanner
- IntelliJ IDEA

## Features
- User authentication using User ID and PIN.
- Maximum of three incorrect login attempts.
- Transaction history management.
- Cash withdrawal with balance validation.
- Cash deposit and automatic balance updates.
- Money transfer between accounts.
- Insufficient funds validation.
- Exit option with a goodbye message.

## Sample Login Credentials

| User ID | PIN | Account ID | Initial Balance |
|---|---|---|---|
| user123 | 1234 | 1001 | ₹10,000 |
| user456 | 5678 | 1002 | ₹5,000 |

## ATM Menu

1. Transaction History
2. Withdraw
3. Deposit
4. Transfer
5. Quit

## OOP Concepts Implemented

- **Encapsulation:** Private data members with controlled access through methods.
- **Abstraction:** Banking operations are handled through separate methods.
- **Classes and Objects:** Five classes are used to organize the application.
- **ArrayList:** Stores transaction history.
- **HashMap:** Manages bank accounts.
- **Switch Case:** Handles ATM menu selection.
