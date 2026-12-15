import java.util.ArrayList;
import java.util.List;

public class Bank {
    private final List<Account> accounts;

    public Bank(List<Account> initialAccounts) {
        this.accounts = (initialAccounts != null) ? initialAccounts : new ArrayList<>();
    }

    public boolean createAccount(String accountNumber, String holderName, double initialDeposit) {
        if (findAccount(accountNumber) != null || initialDeposit < 0) {
            return false;
        }
        accounts.add(new Account(accountNumber, holderName, initialDeposit));
        return true;
    }

    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equalsIgnoreCase(accountNumber.trim())) {
                return acc;
            }
        }
        return null;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public boolean transferFunds(String fromAccNum, String toAccNum, double amount) {
        Account from = findAccount(fromAccNum);
        Account to = findAccount(toAccNum);
        if (from == null || to == null || from == to || amount <= 0) {
            return false;
        }
        if (from.withdraw(amount)) {
            to.deposit(amount);
            return true;
        }
        return false;
    }
}