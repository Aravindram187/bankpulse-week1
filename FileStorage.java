import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    public static void saveAccounts(List<Account> accounts, String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Account acc : accounts) {
                writer.write(acc.getAccountNumber() + "," + acc.getHolderName() + "," + acc.getBalance());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not save accounts to " + path + " (" + e.getMessage() + ")");
        }
    }

    public static List<Account> loadAccounts(String path) {
        List<Account> accounts = new ArrayList<>();
        File file = new File(path);
        if (!file.exists()) {
            return accounts;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length != 3) {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }
                String accNum = parts[0].trim();
                String name = parts[1].trim();
                double balance = Double.parseDouble(parts[2].trim());
                accounts.add(new Account(accNum, name, balance, true));
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Warning: Could not read accounts cleanly from " + path + ". Starting with zero accounts.");
            return new ArrayList<>();
        }
        return accounts;
    }
}