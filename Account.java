import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<Transaction> transactions;

    public Account(String accountNumber, String holderName, double initialBalance) {
        this(accountNumber, holderName, initialBalance, false);
    }

    public Account(String accountNumber, String holderName, double initialBalance, boolean isLoadedFromFile) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        if (!isLoadedFromFile && initialBalance > 0) {
            this.transactions.add(new Transaction(TransactionType.DEPOSIT, initialBalance));
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactions.add(new Transaction(TransactionType.DEPOSIT, amount));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction(TransactionType.WITHDRAWAL, amount));
        return true;
    }

    public void printStatement() {
        System.out.println("\n--- Statement for " + holderName + " (" + accountNumber + ") ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded in this session.");
        } else {
            for (Transaction tx : transactions) {
                System.out.println(tx);
            }
        }
        System.out.printf("Current Balance: %.2f%n", balance);
    }

    @Override
    public String toString() {
        return String.format("Account[%s | %s | Balance: %.2f]", accountNumber, holderName, balance);
    }
}