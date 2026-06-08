import java.io.*;
public class DataManager {
    private static final String DATA_FOLDER = "data/";
    private static final String SAVINGS_FILE = DATA_FOLDER + "savings_accounts.csv";
    private static final String CHECKING_FILE = DATA_FOLDER + "checking_accounts.csv";
    private static final String CREDIT_FILE = DATA_FOLDER + "credit_accounts.csv";

    // SAVE accounts to CSV files
    public static void saveAccountsToFile(Bank bank) throws IOException {
        createDataFolder();

        // Separate accounts by type and save each to appropriate file
        try (FileWriter savingsWriter = new FileWriter(SAVINGS_FILE);
             FileWriter checkingWriter = new FileWriter(CHECKING_FILE);
             FileWriter creditWriter = new FileWriter(CREDIT_FILE)) {

            // Write headers
            savingsWriter.write("AccountNumber,Holder,Balance,CreationDate,IsActive\n");
            checkingWriter.write("AccountNumber,Holder,Balance,CreationDate,IsActive\n");
            creditWriter.write("AccountNumber,Holder,Balance,CreationDate,IsActive\n");

            // Write each account to appropriate file
            for (Account account : bank.listAll()) {
                String line = String.format("%s,%s,%.2f,%s,%s\n",
                        account.getAccountNumber(),
                        account.getAccountHolder(),
                        account.getBalance(),
                        account.getCreationDate(),
                        account.isActive()
                );

                if (account instanceof SavingsAccount) {
                    savingsWriter.write(line);
                } else if (account instanceof CheckingAccount) {
                    checkingWriter.write(line);
                } else if (account instanceof CreditAccount) {
                    creditWriter.write(line);
                }
            }
        }
    }

    // LOAD accounts from CSV files
    public static Bank loadAccountsFromFile() throws IOException {

        Bank bank = new Bank();

        createDataFolder();

        // Load from each file
        loadAccountsFromFile(bank, SAVINGS_FILE, "savings");
        loadAccountsFromFile(bank, CHECKING_FILE, "checking");
        loadAccountsFromFile(bank, CREDIT_FILE, "credit");

        return bank;
    }

    private static void loadAccountsFromFile(Bank bank, String filePath, String type) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine();  // Skip header

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String accountNumber = parts[0];
                String holder = parts[1];
                double balance = Double.parseDouble(parts[2]);

                Account account = null;
                if (type.equals("savings")) {
                    account = new SavingsAccount(accountNumber, holder, balance);
                } else if (type.equals("checking")) {
                    account = new CheckingAccount(accountNumber, holder, balance);
                } else if (type.equals("credit")) {
                    account = new CreditAccount(accountNumber, holder, balance);
                }

                if (account != null) {
                    bank.getAccounts().add(account);  // Add to bank's list
                }
            }
        }
    }

    private static void createDataFolder() {
        File folder = new File(DATA_FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }
    }
}