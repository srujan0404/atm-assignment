import java.math.BigDecimal;

public class TransactionSelectionState implements ATMState {
    
    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("Card already inserted and validated");
    }
    
    @Override
    public void ejectCard(ATM atm) {
        System.out.println("Thank you for using our ATM. Card ejected.");
        atm.setCurrentCard(null);
        atm.setState(new ReadyState());
    }
    
    @Override
    public void enterPin(ATM atm, String pin) {
        System.out.println("PIN already validated");
    }
    
    @Override
    public void selectTransaction(ATM atm, TransactionType transactionType) {
        System.out.println("Transaction selected: " + transactionType);
        atm.setCurrentTransactionType(transactionType);
    }
    
    @Override
    public void enterAmount(ATM atm, BigDecimal amount) {
        System.out.println("Please select a transaction first");
    }
    
    @Override
    public void cancelTransaction(ATM atm) {
        System.out.println("Transaction cancelled");
        ejectCard(atm);
    }
    
    @Override
    public String getStateName() {
        return "TRANSACTION_SELECTION";
    }
}
