public class Card {
    private String cardNumber;
    private String bankCode;
    private String accountNumber;
    private boolean isValid;
    
    public Card(String cardNumber, String bankCode, String accountNumber) {
        this.cardNumber = cardNumber;
        this.bankCode = bankCode;
        this.accountNumber = accountNumber;
        this.isValid = true;
    }
    
    public String getCardNumber() { return cardNumber; }
    public String getBankCode() { return bankCode; }
    public String getAccountNumber() { return accountNumber; }
    public boolean isValid() { return isValid; }
    
    public void invalidate() { this.isValid = false; }
}
