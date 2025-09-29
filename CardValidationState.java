import java.math.BigDecimal;

public class CardValidationState implements ATMState {
    
    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("Card already inserted, please wait for validation");
    }
    
    @Override
    public void ejectCard(ATM atm) {
        System.out.println("Card ejected during validation");
        atm.setCurrentCard(null);
        atm.setState(new ReadyState());
    }
    
    @Override
    public void enterPin(ATM atm, String pin) {
        System.out.println("PIN entered: ****");
    }
    
    @Override
    public void selectTransaction(ATM atm, TransactionType transactionType) {
        System.out.println("Please enter PIN first");
    }
    
    @Override
    public void enterAmount(ATM atm, BigDecimal amount) {
        System.out.println("Please enter PIN first");
    }
    
    @Override
    public void cancelTransaction(ATM atm) {
        System.out.println("Transaction cancelled");
        ejectCard(atm);
    }
    
    @Override
    public String getStateName() {
        return "CARD_VALIDATION";
    }
}
