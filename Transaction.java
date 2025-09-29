import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private String transactionId;
    private TransactionType type;
    private BigDecimal amount;
    private String accountNumber;
    private LocalDateTime timestamp;
    private TransactionStatus status;
    private String description;
    
    public Transaction(String transactionId, TransactionType type, BigDecimal amount, String accountNumber, String description) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.description = description;
        this.timestamp = LocalDateTime.now();
        this.status = TransactionStatus.PENDING;
    }
    
    public String getTransactionId() { return transactionId; }
    public TransactionType getType() { return type; }
    public BigDecimal getAmount() { return amount; }
    public String getAccountNumber() { return accountNumber; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public TransactionStatus getStatus() { return status; }
    public String getDescription() { return description; }
    
    public void setStatus(TransactionStatus status) { this.status = status; }

}

enum TransactionType {
    WITHDRAWAL, DEPOSIT, BALANCE_INQUIRY, MINI_STATEMENT, TRANSFER
}

enum TransactionStatus {
    PENDING, SUCCESS, FAILED, CANCELLED
}
