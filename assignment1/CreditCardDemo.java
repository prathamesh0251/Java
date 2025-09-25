package assignment1;

interface CreditCardInterface {
    void viewCreditAmount();
    void useCard(double amount);
    void payCredit(double amount);
    void increaseLimit();
}

class SilverCardCustomer implements CreditCardInterface {
    protected String name;
    protected String cardNumber;  // assuming as String for 16 digits
    protected double creditAmount = 0;
    protected double creditLimit = 50000;

    SilverCardCustomer(String name, String cardNumber) {
        this.name = name;
        this.cardNumber = cardNumber;
    }

    @Override
    public void viewCreditAmount() {
        System.out.println(name + "'s Credit Amount: " + creditAmount);
    }

    @Override
    public void useCard(double amount) {
        if (creditAmount + amount <= creditLimit) {
            creditAmount += amount;
            System.out.println("Transaction successful! Used Rs." + amount);
        } else {
            System.out.println("Transaction failed! Credit limit exceeded.");
        }
    }

    @Override
    public void payCredit(double amount) {
        if (amount <= creditAmount) {
            creditAmount -= amount;
            System.out.println("Payment successful! Paid Rs." + amount);
        } else {
            System.out.println("Payment failed! You cannot pay more than the owed amount.");
        }
    }

    @Override
    public void increaseLimit() {
        System.out.println("Increase limit not available for Silver Card Customers.");
    }
}

class GoldCardCustomer extends SilverCardCustomer {
    private int increaseCount = 0;  // count how many times limit increased
    private final int maxIncreaseCount = 3;
    private final double maxIncreaseAmount = 5000;

    GoldCardCustomer(String name, String cardNumber) {
        super(name, cardNumber);
        this.creditLimit = 100000;
    }

    @Override
    public void increaseLimit() {
        if (increaseCount < maxIncreaseCount) {
            creditLimit += maxIncreaseAmount;
            increaseCount++;
            System.out.println("Credit limit increased by Rs." + maxIncreaseAmount + 
                               ". New limit: Rs." + creditLimit);
        } else {
            System.out.println("Credit limit increase limit reached (max 3 times).");
        }
    }
}

public class CreditCardDemo {
    public static void main(String[] args) {
        SilverCardCustomer silver = new SilverCardCustomer("Alice", "1234567812345678");
        GoldCardCustomer gold = new GoldCardCustomer("Bob", "8765432187654321");

        System.out.println("Silver Card Customer Transactions:");
        silver.viewCreditAmount();
        silver.useCard(20000);
        silver.viewCreditAmount();
        silver.payCredit(5000);
        silver.viewCreditAmount();
        silver.increaseLimit();

        System.out.println("\nGold Card Customer Transactions:");
        gold.viewCreditAmount();
        gold.useCard(95000);
        gold.viewCreditAmount();
        gold.payCredit(10000);
        gold.viewCreditAmount();
        gold.increaseLimit(); // 1st time
        gold.increaseLimit(); // 2nd time
        gold.increaseLimit(); // 3rd time
        gold.increaseLimit(); // Should fail (exceeds 3 times)
        gold.useCard(20000);  // Check if limit update allows this
        gold.viewCreditAmount();
    }
}
