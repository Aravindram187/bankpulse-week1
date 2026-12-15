# BankPulse: Enterprise Banking & Transaction Management System

A Java console-based banking application built as part of the **SkillMe Java / Spring Boot Internship**.

## Features

### Week 1 — Core Console Banking
- Create bank accounts with unique account numbers, holder names, and initial deposits
- Deposit and withdraw funds with validation against negative amounts and overdrafts
- View individual account details and list all active accounts

### Week 2 — Transaction History & File Persistence
- **Transaction Tracking (Composition & Enums):** Each `Account` maintains a `List<Transaction>` categorized by `TransactionType` (`DEPOSIT`, `WITHDRAWAL`) with `LocalDateTime` timestamps
- **Account Statements:** `printStatement()` displays an account's complete transaction history from oldest to newest along with its current balance
- **File Persistence:** `FileStorage` automatically loads existing account records from `accounts.txt` on startup and saves updated balances on exit using `BufferedReader` and `BufferedWriter`
- **Graceful Error Handling:** Uses `try/catch` blocks so missing or corrupted `accounts.txt` files recover cleanly with zero crashes
- **Fund Transfers:** `transferFunds()` debits the source account and credits the destination account in a single operation

## Project Structure

- `BankPulseApp.java` — Main console entry point and interactive menu loop
- `Bank.java` — Manages the collection of accounts, lookups, and fund transfers
- `Account.java` — Encapsulates account state, deposits/withdrawals, and statement printing
- `Transaction.java` — Immutable record storing transaction type, amount, and timestamp
- `TransactionType.java` — Enum defining `DEPOSIT` and `WITHDRAWAL`
- `FileStorage.java` — Handles reading and writing `accountNumber,name,balance` rows to `accounts.txt`

## How to Compile & Run

1. Open a terminal in the folder containing the `.java` files.
2. Compile all source files:
   ```bash
   javac *.java