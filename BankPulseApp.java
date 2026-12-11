import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankPulseApp {

    // ==========================================
    // 1. Account Class (with Stretch Goal)
    // ==========================================
    static class Account {
        public static final double SAVINGS_MIN_BALANCE = 500.00;

        private final int accountNumber;
        private final String holderName;
        private final String accountType; // "SAVINGS" or "CURRENT"
        private double balance;

        public Account(int accountNumber, String holderName, String accountType) {
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.accountType = accountType.toUpperCase();
            this.balance = 0.0;
        }

        public int getAccountNumber() {
            return accountNumber;
        }

        public String getHolderName() {
            return holderName;
        }

        public String getAccountType() {
            return accountType;
        }

        public double getBalance() {
            return balance;
        }

        public boolean deposit(double amount) {
            if (amount <= 0) {
                System.out.println("Error: Deposit amount must be greater than 0.");
                return false;
            }
            balance += amount;
            System.out.printf("Success: Deposited %.2f into Account #%d. New Balance: %.2f%n",
                    amount, accountNumber, balance);
            return true;
        }

        public boolean withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Error: Withdrawal amount must be greater than 0.");
                return false;
            }
            if (amount > balance) {
                System.out.printf("Error: Insufficient funds. Current balance is %.2f.%n", balance);
                return false;
            }
            if ("SAVINGS".equals(accountType) && (balance - amount) < SAVINGS_MIN_BALANCE) {
                System.out.printf("Error: SAVINGS accounts must maintain a minimum balance of %.2f. Max withdrawable: %.2f.%n",
                        SAVINGS_MIN_BALANCE, Math.max(0, balance - SAVINGS_MIN_BALANCE));
                return false;
            }
            balance -= amount;
            System.out.printf("Success: Withdrew %.2f from Account #%d. New Balance: %.2f%n",
                    amount, accountNumber, balance);
            return true;
        }

        @Override
        public String toString() {
            return String.format("Account #%d | Holder: %-16s | Type: %-7s | Balance: %.2f",
                    accountNumber, holderName, accountType, balance);
        }
    }

    // ==========================================
    // 2. Bank Class
    // ==========================================
    static class Bank {
        private final List<Account> accounts;
        private int nextAccountNumber;

        public Bank() {
            this.accounts = new ArrayList<>();
            this.nextAccountNumber = 1001;
        }

        public Account openAccount(String name, String accountType) {
            Account account = new Account(nextAccountNumber++, name, accountType);
            accounts.add(account);
            return account;
        }

        public Account findAccount(int accountNumber) {
            for (Account account : accounts) {
                if (account.getAccountNumber() == accountNumber) {
                    return account;
                }
            }
            return null;
        }

        public void listAccounts() {
            if (accounts.isEmpty()) {
                System.out.println("No accounts found. Open an account first.");
                return;
            }
            System.out.println("\n--- Registered Accounts ---");
            for (Account account : accounts) {
                System.out.println(account);
            }
            System.out.println("---------------------------");
        }
    }

    // ==========================================
    // 3. Main Console Menu Loop
    // ==========================================
    public static void main(String[] args) {
        Bank bank = new Bank();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            
            System.out.println("=== Welcome to BankPulse Console Banking ===");
            
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                
                switch (choice) {
                    case "1" -> handleOpenAccount(bank, scanner);
                    case "2" -> handleDeposit(bank, scanner);
                    case "3" -> handleWithdraw(bank, scanner);
                    case "4" -> bank.listAccounts();
                    case "5" -> {
                        System.out.println("Exiting BankPulse. Goodbye!");
                        running = false;
                    }
                    default -> System.out.println("Invalid choice. Please select 1 to 5.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1) Open account");
        System.out.println("2) Deposit");
        System.out.println("3) Withdraw");
        System.out.println("4) List accounts");
        System.out.println("5) Exit");
        System.out.print("Enter choice: ");
    }

    private static void handleOpenAccount(Bank bank, Scanner scanner) {
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Holder name cannot be empty.");
            return;
        }

        System.out.print("Select account type (1 for SAVINGS, 2 for CURRENT): ");
        String typeChoice = scanner.nextLine().trim();
        String accountType;
        if (null == typeChoice) {
            System.out.println("Error: Invalid account type. Choose 1 or 2.");
            return;
        } else switch (typeChoice) {
            case "1" -> accountType = "SAVINGS";
            case "2" -> accountType = "CURRENT";
            default -> {
                System.out.println("Error: Invalid account type. Choose 1 or 2.");
                return;
            }
        }

        Account created = bank.openAccount(name, accountType);
        System.out.printf("Success: Opened %s Account #%d for %s (Balance: %.2f)%n",
                created.getAccountType(), created.getAccountNumber(),
                created.getHolderName(), created.getBalance());
    }

    private static void handleDeposit(Bank bank, Scanner scanner) {
        Account account = promptForAccount(bank, scanner);
        if (account == null) return;

        Double amount = promptForAmount(scanner, "Enter deposit amount: ");
        if (amount == null) return;

        account.deposit(amount);
    }

    private static void handleWithdraw(Bank bank, Scanner scanner) {
        Account account = promptForAccount(bank, scanner);
        if (account == null) return;

        Double amount = promptForAmount(scanner, "Enter withdrawal amount: ");
        if (amount == null) return;

        account.withdraw(amount);
    }

    private static Account promptForAccount(Bank bank, Scanner scanner) {
        System.out.print("Enter account number: ");
        try {
            int accNum = Integer.parseInt(scanner.nextLine().trim());
            Account account = bank.findAccount(accNum);
            if (account == null) {
                System.out.println("Error: Account #" + accNum + " not found.");
            }
            return account;
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric account number.");
            return null;
        }
    }

    private static Double promptForAmount(Scanner scanner, String prompt) {
        System.out.print(prompt);
        try {
            return Double.valueOf(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric amount.");
            return null;
        }
    }
}