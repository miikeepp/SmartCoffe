import java.util.Scanner;

// Concrete Strategy B
public class CashPayment implements PaymentStrategy {
    private final Scanner scanner;

    public CashPayment(Scanner scanner) {
        this.scanner = scanner;
    }
    
    @Override
    public void pay(double amount) {
        double paidAmount = 0;
        
        // New logic to ask how much the customer pays
        while (paidAmount < amount) {
            System.out.print("Ingrese el monto con que paga (Efectivo): ");
            try {
                paidAmount = Double.parseDouble(scanner.nextLine());
                if (paidAmount < amount) {
                    System.out.println("Error: El monto ingresado es menor al total (" + amount + "). Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, ingrese un número válido.");
            }
        }
        
        double change = paidAmount - amount;
        
        System.out.println("-> Pagado " + paidAmount + " en Efectivo.");
        System.out.printf("-> Su cambio es: %.2f\n", change); // Format to 2 decimal places
    }
}