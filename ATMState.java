import java.math.BigDecimal;

public interface ATMState {
    void insertCard(ATM atm, Card card);
    void ejectCard(ATM atm);
    void enterPin(ATM atm, String pin);
    void selectTransaction(ATM atm, TransactionType transactionType);
    void enterAmount(ATM atm, BigDecimal amount);
    void cancelTransaction(ATM atm);
    String getStateName();
}
