```mermaid
classDiagram
    class ATM {
        -CardReader cardReader
        -CashDispenser cashDispenser
        -BankService bankService
        -Keypad keypad
        -ATMState currentState
        -Card currentCard
        -TransactionType currentTransactionType
        -BigDecimal currentAmount
        -int pinAttempts
        +insertCard(Card)
        +ejectCard()
        +enterPin(String)
        +selectTransaction(TransactionType)
        +enterAmount(BigDecimal)
        +cancelTransaction()
        +setState(ATMState)
        +resetSession()
    }

    class ATMState {
        <<interface>>
        +insertCard(ATM, Card)
        +ejectCard(ATM)
        +enterPin(ATM, String)
        +selectTransaction(ATM, TransactionType)
        +enterAmount(ATM, BigDecimal)
        +cancelTransaction(ATM)
        +getStateName() String
    }

    class ReadyState {
        +insertCard(ATM, Card)
        +ejectCard(ATM)
        +enterPin(ATM, String)
        +selectTransaction(ATM, TransactionType)
        +enterAmount(ATM, BigDecimal)
        +cancelTransaction(ATM)
        +getStateName() String
    }

    class CardValidationState {
        +insertCard(ATM, Card)
        +ejectCard(ATM)
        +enterPin(ATM, String)
        +selectTransaction(ATM, TransactionType)
        +enterAmount(ATM, BigDecimal)
        +cancelTransaction(ATM)
        +getStateName() String
    }

    class TransactionSelectionState {
        +insertCard(ATM, Card)
        +ejectCard(ATM)
        +enterPin(ATM, String)
        +selectTransaction(ATM, TransactionType)
        +enterAmount(ATM, BigDecimal)
        +cancelTransaction(ATM)
        +getStateName() String
    }

    class AmountEntryState {
        +insertCard(ATM, Card)
        +ejectCard(ATM)
        +enterPin(ATM, String)
        +selectTransaction(ATM, TransactionType)
        +enterAmount(ATM, BigDecimal)
        +cancelTransaction(ATM)
        +getStateName() String
        -processTransaction(ATM)
        -processWithdrawal(ATM)
        -processDeposit(ATM)
    }

    class TransactionProcessingState {
        +insertCard(ATM, Card)
        +ejectCard(ATM)
        +enterPin(ATM, String)
        +selectTransaction(ATM, TransactionType)
        +enterAmount(ATM, BigDecimal)
        +cancelTransaction(ATM)
        +getStateName() String
    }

    class TransactionCompleteState {
        +insertCard(ATM, Card)
        +ejectCard(ATM)
        +enterPin(ATM, String)
        +selectTransaction(ATM, TransactionType)
        +enterAmount(ATM, BigDecimal)
        +cancelTransaction(ATM)
        +getStateName() String
    }

    class CardReader {
        -Card insertedCard
        -boolean cardInserted
        +insertCard(Card) boolean
        +validateCard(Card) boolean
        +ejectCard() Card
        +isCardInserted() boolean
        +getInsertedCard() Card
        +readCardData() String
    }

    class CashDispenser {
        -Map~Integer,Integer~ cashInventory
        -BigDecimal totalCash
        +hasSufficientCash(BigDecimal) boolean
        +dispenseCash(BigDecimal) boolean
        +printCashInventory()
        +refillCash(int, int)
        +getTotalCash() BigDecimal
        -calculateTotalCash()
        -canDispenseAmount(BigDecimal) boolean
    }

    class BankService {
        -Map~String,BigDecimal~ accountBalances
        -Map~String,String~ pinDatabase
        +validatePin(Card, String) boolean
        +getBalance(Card) BigDecimal
        +checkBalance(Card, BigDecimal) boolean
        +processWithdrawal(Card, BigDecimal) boolean
        +processDeposit(Card, BigDecimal) boolean
    }

    class Keypad {
        -Scanner scanner
        +readPin() String
        +readMenuSelection() int
        +readAmount() BigDecimal
        +readConfirmation() boolean
        +waitForKeyPress()
        +readString() String
        +clearBuffer()
    }

    class Card {
        -String cardNumber
        -String bankCode
        -String accountNumber
        -boolean isValid
        +getCardNumber() String
        +getBankCode() String
        +getAccountNumber() String
        +isValid() boolean
        +invalidate()
    }

    class Transaction {
        -String transactionId
        -TransactionType type
        -BigDecimal amount
        -String accountNumber
        -LocalDateTime timestamp
        -TransactionStatus status
        -String description
        +getTransactionId() String
        +getType() TransactionType
        +getAmount() BigDecimal
        +getStatus() TransactionStatus
        +setStatus(TransactionStatus)
    }

    class TransactionType {
        <<enumeration>>
        WITHDRAWAL
        DEPOSIT
        BALANCE_INQUIRY
        MINI_STATEMENT
        TRANSFER
    }

    class TransactionStatus {
        <<enumeration>>
        PENDING
        SUCCESS
        FAILED
        CANCELLED
    }

    %% Relationships
    ATM --> ATMState : uses
    ATM --> CardReader : has
    ATM --> CashDispenser : has
    ATM --> BankService : has
    ATM --> Keypad : has
    ATM --> Card : manages
    ATM --> Transaction : creates

    ATMState <|.. ReadyState : implements
    ATMState <|.. CardValidationState : implements
    ATMState <|.. TransactionSelectionState : implements
    ATMState <|.. AmountEntryState : implements
    ATMState <|.. TransactionProcessingState : implements
    ATMState <|.. TransactionCompleteState : implements

    Transaction --> TransactionType : uses
    Transaction --> TransactionStatus : uses

    ReadyState ..> CardValidationState : transitions to
    CardValidationState ..> TransactionSelectionState : transitions to
    CardValidationState ..> ReadyState : transitions to
    TransactionSelectionState ..> AmountEntryState : transitions to
    TransactionSelectionState ..> TransactionProcessingState : transitions to
    TransactionSelectionState ..> ReadyState : transitions to
    AmountEntryState ..> TransactionProcessingState : transitions to
    AmountEntryState ..> TransactionSelectionState : transitions to
    AmountEntryState ..> ReadyState : transitions to
    TransactionProcessingState ..> TransactionCompleteState : transitions to
    TransactionCompleteState ..> TransactionSelectionState : transitions to
    TransactionCompleteState ..> ReadyState : transitions to
```