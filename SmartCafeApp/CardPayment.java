// Concrete Strategy A
public class CardPayment implements PaymentStrategy {
    private final String cardNumber;
    private final String name;

    public CardPayment(String cardNumber, String name) {
        this.cardNumber = cardNumber;
        this.name = name;
    }

    @Override
    public void pay(double amount) {
        System.out.println("-> Pagando " + amount + " con Tarjeta.");
        // Shows only the last 4 digits for security simulation
        System.out.println("-> Card ending in " + cardNumber.substring(Math.max(0, cardNumber.length() - 4)) + " (Name: " + name + ")"); 
        // Real payment gateway logic would go here
    }
}