import java.math.BigDecimal;

public class TransactionProcessingState implements ATMState {
    
    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("Transaction in progress, please wait");
    }
    
    @Override
    public void ejectCard(ATM atm) {
        System.out.println("Cannot eject card during transaction processing");
    }
    
    @Override
    public void enterPin(ATM atm, String pin) {
        System.out.println("Transaction in progress");
    }
    
    @Override
    public void selectTransaction(ATM atm, TransactionType transactionType) {
        System.out.println("Transaction in progress, please wait");
    }
    
    @Override
    public void enterAmount(ATM atm, BigDecimal amount) {
        System.out.println("Transaction in progress, please wait");
    }
    
    @Override
    public void cancelTransaction(ATM atm) {
        System.out.println("Cannot cancel transaction during processing");
    }
    
    @Override
    public String getStateName() {
        return "TRANSACTION_PROCESSING";
    }
}
