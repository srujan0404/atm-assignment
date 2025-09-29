public class CardReader {
    private Card insertedCard;
    private boolean cardInserted;
    
    public CardReader() {
        this.cardInserted = false;
    }
    
      public boolean insertCard(Card card) {
        if (cardInserted) {
            System.out.println("Card reader already has a card inserted");
            return false;
        }
        
        this.insertedCard = card;
        this.cardInserted = true;
        System.out.println("Card inserted: " + card.getCardNumber().substring(0, 4) + "****");
        return true;
    }
    
    public boolean validateCard(Card card) {
        if (card == null) {
            return false;
        }
        
        if (card.getCardNumber() == null || card.getCardNumber().length() != 16) {
            System.out.println("Invalid card number format");
            return false;
        }
        
        if (!card.isValid()) {
            System.out.println("Card is blocked or invalid");
            return false;
        }
        
        if (card.getBankCode() == null || card.getBankCode().isEmpty()) {
            System.out.println("Invalid bank code");
            return false;
        }
        
        System.out.println("Card validation successful");
        return true;
    }
    
    public Card ejectCard() {
        if (!cardInserted) {
            System.out.println("No card to eject");
            return null;
        }
        
        Card ejectedCard = insertedCard;
        insertedCard = null;
        cardInserted = false;
        System.out.println("Card ejected");
        return ejectedCard;
    }
    
    public boolean isCardInserted() {
        return cardInserted;
    }
    
    public Card getInsertedCard() {
        return insertedCard;
    }
    
    public String readCardData() {
        if (!cardInserted || insertedCard == null) {
            return null;
        }
        
        return insertedCard.getCardNumber() + "|" + 
               insertedCard.getBankCode() + "|" + 
               insertedCard.getAccountNumber();
    }
}
