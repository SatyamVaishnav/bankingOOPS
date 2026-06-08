import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Transaction {

    // this ENUM restricts transaction type to only 04 values
    public enum TransactionType {
        DEPOSIT, WITHDRAW, INTEREST, FEE
    }

    private String transactionId;
    private TransactionType type;
    private double amount;
    private LocalDateTime timeStamp;

    // constructor to initialize attributes
    public Transaction(String transactionId, TransactionType type, double amount, LocalDateTime timeStamp){
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.timeStamp = timeStamp;
    }
    //Getters
    public String getTransactionId(){
        return transactionId;
    }
    public TransactionType getType(){
        return type;
    }
    public double getAmount (){
        return amount;
    }
    public LocalDateTime getTimeStamp (){
        return timeStamp;
    }

    @Override
    public String toString(){
        return String.format("[%s] %s: $%.2f at %s", transactionId, type, amount, timeStamp);
    }

}
