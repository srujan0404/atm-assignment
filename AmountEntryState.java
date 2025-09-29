import java.math.BigDecimal;

public class AmountEntryState implements ATMState {
    
    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("Transaction in progress");
    }
    
    @Override
    public void ejectCard(ATM atm) {
        System.out.println("Transaction cancelled. Card ejected.");
        atm.setCurrentCard(null);
        atm.setState(new ReadyState());
    }
    
    @Override
    public void enterPin(ATM atm, String pin) {
        System.out.println("PIN already validated");
    }
    
    @Override
    public void selectTransaction(ATM atm, TransactionType transactionType) {
        System.out.println("Please complete current transaction or cancel");
    }
    
    @Override
    public void enterAmount(ATM atm, BigDecimal amount) {
        System.out.println("Amount entered: $" + amount);
        atm.setCurrentAmount(amount);

        atm.setState(new TransactionProcessingState());
        processTransaction(atm);
    }
    
    @Override
    public void cancelTransaction(ATM atm) {
        System.out.println("Transaction cancelled");
        atm.setState(new TransactionSelectionState());
        showTransactionMenu();
    }
    
    private void processTransaction(ATM atm) {
        if (atm.getCurrentTransactionType() == TransactionType.WITHDRAWAL) {
            processWithdrawal(atm);
        } else if (atm.getCurrentTransactionType() == TransactionType.DEPOSIT) {
            processDeposit(atm);
        }
    }
    
    private void processWithdrawal(ATM atm) {
        System.out.println("Processing withdrawal...");
    }
    
    private void processDeposit(ATM atm) {
        System.out.println("Processing deposit...");
    }
    
    private void showTransactionMenu() {
        System.out.println("Select Transaction:");
        System.out.println("1. Withdrawal");
        System.out.println("2. Balance Inquiry");
        System.out.println("3. Deposit");
        System.out.println("4. Exit");
    }
    
    @Override
    public String getStateName() {
        return "AMOUNT_ENTRY";
    }
}
