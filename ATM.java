import java.math.BigDecimal;

public class ATM {
    // Components
    private CardReader cardReader;
    private CashDispenser cashDispenser;
    private BankService bankService;
    private Keypad keypad;
    
    // State
    private ATMState currentState;
    
    // Current session data
    private Card currentCard;
    private TransactionType currentTransactionType;
    private BigDecimal currentAmount;
    private int pinAttempts;
    
    public ATM() {
        this.cardReader = new CardReader();
        this.cashDispenser = new CashDispenser();
        this.bankService = new BankService();
        this.keypad = new Keypad();
        
        this.currentState = new ReadyState();
        this.pinAttempts = 0;
        
        System.out.println("ATM System Initialized");
        System.out.println("Current State: " + currentState.getStateName());
    }
    
    public void setState(ATMState state) {
        System.out.println("State changed from " + currentState.getStateName() + " to " + state.getStateName());
        this.currentState = state;
    }
    
    public ATMState getState() {
        return currentState;
    }
    
    public void insertCard(Card card) {
        currentState.insertCard(this, card);
    }
    
    public void ejectCard() {
        currentState.ejectCard(this);
    }
    
    public void enterPin(String pin) {
        currentState.enterPin(this, pin);
    }
    
    public void selectTransaction(TransactionType transactionType) {
        currentState.selectTransaction(this, transactionType);
    }
    
    public void enterAmount(BigDecimal amount) {
        currentState.enterAmount(this, amount);
    }
    
    public void cancelTransaction() {
        currentState.cancelTransaction(this);
    }
    
    public void resetSession() {
        this.currentCard = null;
        this.currentTransactionType = null;
        this.currentAmount = null;
        this.pinAttempts = 0;
    }
    
    public Card getCurrentCard() { return currentCard; }
    public void setCurrentCard(Card currentCard) { this.currentCard = currentCard; }
    
    public TransactionType getCurrentTransactionType() { return currentTransactionType; }
    public void setCurrentTransactionType(TransactionType currentTransactionType) { 
        this.currentTransactionType = currentTransactionType; 
    }
    
    public BigDecimal getCurrentAmount() { return currentAmount; }
    public void setCurrentAmount(BigDecimal currentAmount) { this.currentAmount = currentAmount; }
    
    public int getPinAttempts() { return pinAttempts; }
    public void incrementPinAttempts() { this.pinAttempts++; }
    
    public CardReader getCardReader() { return cardReader; }
    public CashDispenser getCashDispenser() { return cashDispenser; }
    public BankService getBankService() { return bankService; }
    public Keypad getKeypad() { return keypad; }
    
    public void showCurrentState() {
        System.out.println("Current ATM State: " + currentState.getStateName());
    }
    
    public void showStatus() {
        System.out.println("=== ATM Status ===");
        System.out.println("State: " + currentState.getStateName());
        System.out.println("Card Inserted: " + (currentCard != null ? "Yes" : "No"));
        System.out.println("Transaction Type: " + currentTransactionType);
        System.out.println("Amount: " + currentAmount);
        System.out.println("PIN Attempts: " + pinAttempts);
        System.out.println("================");
    }
}
