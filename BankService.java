import java.math.BigDecimal;
import java.util.Map;

public class BankService {
    private Map<String, BigDecimal> accountBalances;
    private Map<String, String> pinDatabase;
    
    public BankService() {
    }

    public boolean validatePin(Card card, String pin) {
        try {
            System.out.println("Validating PIN with bank...");

            String storedPin = pinDatabase.get(card.getCardNumber());
            boolean isValid = pin.equals(storedPin);
            
            System.out.println("PIN validation result: " + (isValid ? "VALID" : "INVALID"));
            return isValid;
            
        } catch (Exception e) {
            System.out.println("Bank service interrupted");
            return false;
        }
    }
    
    public BigDecimal getBalance(Card card) {
        try {
            System.out.println("Retrieving balance from bank...");
            
            BigDecimal balance = accountBalances.get(card.getCardNumber());
            if (balance != null) {
                System.out.println("Balance retrieved successfully");
                return balance;
            }
            
            System.out.println("Account not found");
            return null;
            
        } catch (Exception e) {
            System.out.println("Bank service interrupted");
            return null;
        }
    }

    public boolean checkBalance(Card card, BigDecimal amount) {
        BigDecimal balance = getBalance(card);
        return balance != null && balance.compareTo(amount) >= 0;
    }

    public boolean processWithdrawal(Card card, BigDecimal amount) {
        try {
            System.out.println("Processing withdrawal with bank...");
            
            BigDecimal currentBalance = accountBalances.get(card.getCardNumber());
            if (currentBalance != null && currentBalance.compareTo(amount) >= 0) {
                accountBalances.put(card.getCardNumber(), currentBalance.subtract(amount));
                System.out.println("Withdrawal approved by bank");
                return true;
            }
            
            System.out.println("Withdrawal declined by bank");
            return false;
            
        } catch (Exception e) {
            System.out.println("Bank service interrupted");
            return false;
        }
    }
    
    public boolean processDeposit(Card card, BigDecimal amount) {
        try {
            System.out.println("Processing deposit with bank...");
            
            // Simulate network delay
            Thread.sleep(1200);
            
            BigDecimal currentBalance = accountBalances.get(card.getCardNumber());
            if (currentBalance != null) {
                // Credit the amount
                accountBalances.put(card.getCardNumber(), currentBalance.add(amount));
                System.out.println("Deposit approved by bank");
                return true;
            }
            
            System.out.println("Deposit declined by bank");
            return false;
            
        } catch (InterruptedException e) {
            System.out.println("Bank service interrupted");
            return false;
        }
    }
   
}
