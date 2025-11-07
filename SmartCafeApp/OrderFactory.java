// Factory: Centralizes object creation
public class OrderFactory {
    // Factory Method: AHORA RECIBE TRES ARGUMENTOS
    public static Order createOrder(String type, String details, String customerName) {
        if ("COFFEE".equalsIgnoreCase(type)) {
            // Se envía el nombre del cliente
            return new CoffeeOrder(details, customerName); 
        } else if ("PASTRIES".equalsIgnoreCase(type)) {
            // Future implementation for PastryOrder...
            System.out.println("Order type not fully supported yet. Using Coffee order fallback.");
            // Se envía el nombre del cliente
            return new CoffeeOrder(details, customerName); 
        } else {
            throw new IllegalArgumentException("Invalid order type: " + type);
        }
    }
}