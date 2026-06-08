import exceptions.InsufficientFundsException;
import exceptions.InvalidTransactionException;

import java.time.LocalDateTime;

public class CheckingAccount extends Account {

    private static final double MONTHLY_FEE = 5;
    private static final double OVERDRAFT_LIMIT = 500;

    public CheckingAccount(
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
                    "Deposit amount must be positive"
            );
        }

        balance += amount;

        Transaction t = new Transaction(
                "CHK-" + System.currentTimeMillis(),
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

        if (balance - amount < -OVERDRAFT_LIMIT) {

            throw new InsufficientFundsException(
                    "Would exceed overdraft limit of $"
                            + OVERDRAFT_LIMIT
            );
        }

        balance -= amount;

        Transaction t = new Transaction(
                "CHK-" + System.currentTimeMillis(),
                Transaction.TransactionType.WITHDRAW,
                amount,
                LocalDateTime.now()
        );

        transactions.add(t);
    }

    @Override
    public void applyFees() {

        balance -= MONTHLY_FEE;

        Transaction t = new Transaction(
                "CHK-" + System.currentTimeMillis(),
                Transaction.TransactionType.FEE,
                MONTHLY_FEE,
                LocalDateTime.now()
        );

        transactions.add(t);
    }
}