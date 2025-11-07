// Concrete Product
public class CoffeeOrder implements Order {
    private double total; // Price is set by the menu in MainApp
    private final String details;
    private final String customerName; // New field

    public CoffeeOrder(String details, String customerName) {
        this.details = details;
        this.customerName = customerName;
    }

    @Override
    public void processOrder() {
        System.out.println("--- Processing Coffee Order ---");
        System.out.println("Customer: " + customerName);
        System.out.println("Item: " + details);
        System.out.println("Total: " + total);
    }

    @Override
    public double getTotal() {
        return total;
    }
    
    @Override
    public void setTotal(double total) {
        this.total = total;
    }
}