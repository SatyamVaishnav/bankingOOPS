import exceptions.InsufficientFundsException;
import exceptions.InvalidTransactionException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected LocalDateTime creationDate;
    protected boolean active;

    protected List<Transaction> transactions;

    public Account(
            String accountNumber,
            String accountHolder,
            double initialBalance
    ) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;

        this.creationDate = LocalDateTime.now();

        this.active = true;

        this.transactions = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public boolean isActive() {
        return active;
    }

    public List<Transaction> getTransactionHistory() {
        return transactions;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public abstract void deposit(double amount)
            throws InvalidTransactionException;

    public abstract void withdraw(double amount)
            throws InsufficientFundsException,
            InvalidTransactionException;

    public double calculateInterest() {
        return 0;
    }

    public abstract void applyFees();

    @Override
    public String toString() {

        return "Account Number: " + accountNumber +
                " | Holder: " + accountHolder +
                " | Balance: $" + balance;
    }
}