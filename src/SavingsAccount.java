import exceptions.InsufficientFundsException;
import exceptions.InvalidTransactionException;

import java.time.LocalDateTime;

public class SavingsAccount extends Account {

    private static final double INTEREST_RATE = 0.03;

    private static final int MAX_WITHDRAWALS = 3;

    private int withdrawalCount;

    public SavingsAccount(
            String accountNumber,
            String accountHolder,
            double initialBalance
    ) {

        super(accountNumber, accountHolder, initialBalance);

        this.withdrawalCount = 0;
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
                "SAV-" + System.currentTimeMillis(),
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

        if (withdrawalCount >= MAX_WITHDRAWALS) {

            throw new InvalidTransactionException(
                    "Monthly withdrawal limit reached"
            );
        }

        if (amount > balance) {

            throw new InsufficientFundsException(
                    "Insufficient balance"
            );
        }

        balance -= amount;

        withdrawalCount++;

        Transaction t = new Transaction(
                "SAV-" + System.currentTimeMillis(),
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

    }

    public void resetWithdrawalCount() {
        withdrawalCount = 0;
    }
}