import java.math.BigDecimal;

public class TransactionCompleteState implements ATMState {
    
    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("Please complete current session first");
    }
    
    @Override
    public void ejectCard(ATM atm) {
        System.out.println("Thank you for using our ATM. Card ejected.");
        atm.setCurrentCard(null);
        atm.resetSession();
        atm.setState(new ReadyState());
    }
    
    @Override
    public void enterPin(ATM atm, String pin) {
        System.out.println("Transaction already completed");
    }
    
    @Override
    public void selectTransaction(ATM atm, TransactionType transactionType) {
        System.out.println("Starting new transaction: " + transactionType);
        atm.setCurrentTransactionType(transactionType);
        atm.setState(new TransactionSelectionState());
        atm.getState().selectTransaction(atm, transactionType);
    }
    
    @Override
    public void enterAmount(ATM atm, BigDecimal amount) {
        System.out.println("Transaction already completed");
    }
    
    @Override
    public void cancelTransaction(ATM atm) {
        System.out.println("Transaction already completed");
        ejectCard(atm);
    }
    
    @Override
    public String getStateName() {
        return "TRANSACTION_COMPLETE";
    }
}
