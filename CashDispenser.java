import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class CashDispenser {
    private Map<Integer, Integer> cashInventory;
    private BigDecimal totalCash;
    private static final int[] DENOMINATIONS = {100, 50, 20, 10, 5};
    
    public CashDispenser() {
        initializeCashInventory();
    }

    private void initializeCashInventory() {
        cashInventory = new HashMap<>();
        cashInventory.put(100, 50);
        cashInventory.put(50, 100);
        cashInventory.put(20, 200);
        cashInventory.put(10, 100);
        cashInventory.put(5, 50);
        
        calculateTotalCash();
    }
    

    private void calculateTotalCash() {
        totalCash = BigDecimal.ZERO;
        for (Map.Entry<Integer, Integer> entry : cashInventory.entrySet()) {
            BigDecimal denominationTotal = new BigDecimal(entry.getKey())
                .multiply(new BigDecimal(entry.getValue()));
            totalCash = totalCash.add(denominationTotal);
        }
    }
    

    public boolean hasSufficientCash(BigDecimal amount) {
        return totalCash.compareTo(amount) >= 0 && canDispenseAmount(amount);
    }

    private boolean canDispenseAmount(BigDecimal amount) {
        int amountInt = amount.intValue();
        
        Map<Integer, Integer> tempInventory = new HashMap<>(cashInventory);
        
        for (int denomination : DENOMINATIONS) {
            int billsNeeded = amountInt / denomination;
            int availableBills = tempInventory.get(denomination);
            int billsToUse = Math.min(billsNeeded, availableBills);
            
            amountInt -= billsToUse * denomination;
            tempInventory.put(denomination, availableBills - billsToUse);
        }
        
        return amountInt == 0; 
    }
    
    public boolean dispenseCash(BigDecimal amount) {
        if (!hasSufficientCash(amount)) {
            System.out.println("Cannot dispense cash: Insufficient funds or invalid denomination");
            return false;
        }
        
        int amountInt = amount.intValue();
        Map<Integer, Integer> dispensedBills = new HashMap<>();
        
        for (int denomination : DENOMINATIONS) {
            int billsNeeded = amountInt / denomination;
            int availableBills = cashInventory.get(denomination);
            int billsToDispense = Math.min(billsNeeded, availableBills);
            
            if (billsToDispense > 0) {
                dispensedBills.put(denomination, billsToDispense);
                cashInventory.put(denomination, availableBills - billsToDispense);
                amountInt -= billsToDispense * denomination;
            }
        }
        
        if (amountInt == 0) {
            calculateTotalCash();
            System.out.println("Cash dispensed successfully:");
            for (Map.Entry<Integer, Integer> entry : dispensedBills.entrySet()) {
                System.out.println("$" + entry.getKey() + " bills: " + entry.getValue());
            }
            return true;
        }
        return false;
    }
}
