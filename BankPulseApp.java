import java.util.List;
import java.util.Scanner;

public class BankPulseApp {
    private static final String DATA_FILE = "accounts.txt";

    public static void main(String[] args) {
        List<Account> loadedAccounts = FileStorage.loadAccounts(DATA_FILE);
        Bank bank = new Bank(loadedAccounts);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Loaded " + loadedAccounts.size() + " account(s) from " + DATA_FILE);

        boolean running = true;
        while (running) {
            System.out.println("\n=== BankPulse Console ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. List All Accounts");
            System.out.println("5. Print Statement");
            System.out.println("6. Transfer Funds");
            System.out.println("0. Save & Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Account Number: ");
                    String accNum = scanner.nextLine().trim();
                    System.out.print("Holder Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Initial Deposit: ");
                    double initDeposit = parseAmount(scanner.nextLine());
                    if (bank.createAccount(accNum, name, initDeposit)) {
                        System.out.println("Account created.");
                    } else {
                        System.out.println("Failed: Duplicate account number or invalid deposit.");
                    }
                    break;

                case "2":
                    System.out.print("Account Number: ");
                    Account depAcc = bank.findAccount(scanner.nextLine());
                    if (depAcc == null) {
                        System.out.println("Account not found.");
                        break;
                    }
                    System.out.print("Deposit Amount: ");
                    double depAmt = parseAmount(scanner.nextLine());
                    if (depAcc.deposit(depAmt)) {
                        System.out.printf("Deposited %.2f. New balance: %.2f%n", depAmt, depAcc.getBalance());
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case "3":
                    System.out.print("Account Number: ");
                    Account witAcc = bank.findAccount(scanner.nextLine());
                    if (witAcc == null) {
                        System.out.println("Account not found.");
                        break;
                    }
                    System.out.print("Withdrawal Amount: ");
                    double witAmt = parseAmount(scanner.nextLine());
                    if (witAcc.withdraw(witAmt)) {
                        System.out.printf("Withdrew %.2f. New balance: %.2f%n", witAmt, witAcc.getBalance());
                    } else {
                        System.out.println("Insufficient funds or invalid amount.");
                    }
                    break;

                case "4":
                    List<Account> all = bank.getAccounts();
                    if (all.isEmpty()) {
                        System.out.println("No accounts available.");
                    } else {
                        for (Account a : all) {
                            System.out.println(a);
                        }
                    }
                    break;

                case "5":
                    System.out.print("Account Number: ");
                    Account stmtAcc = bank.findAccount(scanner.nextLine());
                    if (stmtAcc == null) {
                        System.out.println("Account not found.");
                    } else {
                        stmtAcc.printStatement();
                    }
                    break;

                case "6":
                    System.out.print("From Account Number: ");
                    String fromNum = scanner.nextLine();
                    System.out.print("To Account Number: ");
                    String toNum = scanner.nextLine();
                    System.out.print("Transfer Amount: ");
                    double xferAmt = parseAmount(scanner.nextLine());
                    if (bank.transferFunds(fromNum, toNum, xferAmt)) {
                        System.out.println("Transfer completed.");
                    } else {
                        System.out.println("Transfer failed (check account numbers or balance).");
                    }
                    break;

                case "0":
                    FileStorage.saveAccounts(bank.getAccounts(), DATA_FILE);
                    System.out.println("Accounts saved to " + DATA_FILE + ". Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

    private static double parseAmount(String input) {
        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}