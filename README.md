# BankPulse — Week 1: Accounts and Transactions in the Console

A Java console banking application built as part of the **SkillMe Java & Spring Boot Internship**. This project demonstrates object-oriented programming, `ArrayList` collection management, input validation, and console menu control flow.

## Features
- **Open Accounts:** Create `SAVINGS` or `CURRENT` accounts with auto-generated sequential account numbers starting from `1001`.
- **Deposit Funds:** Safely add funds to an existing account with validation against negative or zero amounts.
- **Withdraw Funds:** Deduct funds with checks for insufficient balance and a `500.00` minimum balance rule for `SAVINGS` accounts.
- **List Accounts:** View all registered accounts with formatted two-decimal-place balances.
- **Interactive Menu Loop:** Runs continuously until the user selects `Exit`.

## Prerequisites
- Java Development Kit (JDK) 8 or higher

## How to Compile and Run
1. Open a terminal in the project directory.
2. Compile the Java source file:
   ```bash
   javac BankPulseApp.javas