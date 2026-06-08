
import exceptions.InvalidAccountException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts;
    private int accountCounter;

    public Bank() {
        this.accounts = new ArrayList<>();
        this.accountCounter = 1000;
    }

    public Account createAccount(
            String accountHolder,
            String accountType,
            double initialBalance
    ) throws InvalidAccountException {

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new InvalidAccountException(
                    "Account holder name cannot be empty"
            );
        }

        if (initialBalance < 0) {
            throw new InvalidAccountException(
                    "Initial balance cannot be negative"
            );
        }

        String accountNumber = String.valueOf(accountCounter++);

        Account account;

        switch (accountType.toLowerCase()) {

            case "savings":
                account = new SavingsAccount(
                        accountNumber,
                        accountHolder,
                        initialBalance
                );
                break;

            case "checking":
                account = new CheckingAccount(
                        accountNumber,
                        accountHolder,
                        initialBalance
                );
                break;

            case "credit":
                account = new CreditAccount(
                        accountNumber,
                        accountHolder,
                        initialBalance
                );
                break;

            default:
                throw new InvalidAccountException(
                        "Invalid account type"
                );
        }

        accounts.add(account);

        return account;
    }

    public Account getAccount(String accountNumber)
            throws InvalidAccountException {

        for (Account account : accounts) {

            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        throw new InvalidAccountException(
                "Account not found: " + accountNumber
        );
    }

    public List<Account> listAll() {
        return new ArrayList<>(accounts);
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void monthlyProcessing() {

        for (Account account : accounts) {

            if (account.isActive()) {

                double interest = account.calculateInterest();

                if (interest > 0) {

                    Transaction t = new Transaction(
                            "INT-" + System.currentTimeMillis(),
                            Transaction.TransactionType.INTEREST,
                            interest,
                            LocalDateTime.now()
                    );

                    account.addTransaction(t);

                    account.balance += interest;
                }

                account.applyFees();

                if (account instanceof SavingsAccount) {
                    ((SavingsAccount) account)
                            .resetWithdrawalCount();
                }
            }
        }
    }
}