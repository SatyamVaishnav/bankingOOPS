import exceptions.InsufficientFundsException;
import exceptions.InvalidTransactionException;

import java.time.LocalDateTime;

public class CreditAccount extends Account {

    private static final double CREDIT_LIMIT = 5000;
    private static final double INTEREST_RATE = 0.15;

    public CreditAccount(
            String accountNumber,
            String accountHolder,
            double initialBalance
    ) {

        super(accountNumber, accountHolder, initialBalance);
    }

    @Override
    public void deposit(double amount)
            throws InvalidTransactionException {

        if (amount <= 0) {
            throw new InvalidTransactionException(
                    "Payment must be positive"
            );
        }

        balance -= amount;

        if (balance < 0) {
            balance = 0;
        }

        Transaction t = new Transaction(
                "CRD-" + System.currentTimeMillis(),
                Transaction.TransactionType.DEPOSIT,
                amount,
                LocalDateTime.now()
        );

        transactions.add(t);
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException,
            InvalidTransactionException {

        if (amount <= 0) {
            throw new InvalidTransactionException(
                    "Withdrawal amount must be positive"
            );
        }

        if (balance + amount > CREDIT_LIMIT) {

            throw new InsufficientFundsException(
                    "Would exceed credit limit of $"
                            + CREDIT_LIMIT
            );
        }

        balance += amount;

        Transaction t = new Transaction(
                "CRD-" + System.currentTimeMillis(),
                Transaction.TransactionType.WITHDRAW,
                amount,
                LocalDateTime.now()
        );

        transactions.add(t);
    }

    @Override
    public double calculateInterest() {

        return (balance * INTEREST_RATE) / 12;
    }

    @Override
    public void applyFees() {

        double interest = calculateInterest();

        balance += interest;

        Transaction t = new Transaction(
                "CRD-" + System.currentTimeMillis(),
                Transaction.TransactionType.FEE,
                interest,
                LocalDateTime.now()
        );

        transactions.add(t);
    }
}