import java.math.BigDecimal;

public class ReadyState implements ATMState {
    
    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("Card inserted: " + card);
        atm.setCurrentCard(card);

        if (atm.getCardReader().validateCard(card)) {
            atm.setState(new CardValidationState());
            System.out.println("Please enter your PIN:");
        } else {
            System.out.println("Invalid card. Please try another card.");
            ejectCard(atm);
        }
    }
    
    @Override
    public void ejectCard(ATM atm) {
        System.out.println("No card to eject");
    }
    
    @Override
    public void enterPin(ATM atm, String pin) {
        System.out.println("Please insert a card first");
    }
    
    @Override
    public void selectTransaction(ATM atm, TransactionType transactionType) {
        System.out.println("Please insert a card first");
    }
    
    @Override
    public void enterAmount(ATM atm, BigDecimal amount) {
        System.out.println("Please insert a card first");
    }
    
    @Override
    public void cancelTransaction(ATM atm) {
        System.out.println("No transaction to cancel");
    }
    
    @Override
    public String getStateName() {
        return "READY";
    }
}
