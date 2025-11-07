import java.util.Scanner;

public class MainApp {
    
    // Simulación de un menú
    private static final String[][] MENU = {
        {"1", "Espresso", "3.00"},
        {"2", "Latte", "4.50"},
        {"3", "Capuccino", "5.00"},
        {"4", "Té Verde", "3.50"}
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- SINGLETON USAGE ---
        ConfigurationManager config = ConfigurationManager.getInstance();
        System.out.println("Bienvenido a " + config.getStoreName() + " (v" + config.getAppVersion() + ")");
        System.out.println("Las instancias de configuración son la misma: " + (config == ConfigurationManager.getInstance()) + "\n");
        // 

        // 1. SOLICITAR NOMBRE DEL CLIENTE
        System.out.print("Nombre del Cliente para el pedido: ");
        String customerName = scanner.nextLine();

        // 2. MOSTRAR MENÚ
        System.out.println("\n--- ESTE ES NUESTRO MENÚ ---");
        System.out.printf("%-5s %-15s %-5s\n", "ID", "Bebida", "Precio");
        System.out.println("---------------------------------");
        for (String[] item : MENU) {
            System.out.printf("%-5s %-15s $%.2f\n", item[0], item[1], Double.parseDouble(item[2]));
        }
        System.out.println("---------------------------------");

        // 3. SELECCIÓN DEL PEDIDO
        System.out.print("\n1. Ingrese el ID de la bebida a pedir: ");
        String selectionId = scanner.nextLine();
        
        String selectedItem = "Artículo Desconocido";
        double selectedPrice = 0;
        
        // Buscar el precio en el menú
        for (String[] item : MENU) {
            if (item[0].equals(selectionId)) {
                selectedItem = item[1];
                selectedPrice = Double.parseDouble(item[2]);
                break;
            }
        }

        if (selectedPrice == 0) {
            System.out.println("ID no válido. Cancelando pedido.");
            scanner.close();
            return;
        }

        // --- FACTORY USAGE ---
        Order newOrder;
        try {
            // Factory creates the order, passing the customer name and item details
            // LÍNEA CORREGIDA (AHORA):
            newOrder = OrderFactory.createOrder("COFFEE", selectedItem, customerName);
            newOrder.setTotal(selectedPrice); // Assign the price from the menu
            newOrder.processOrder();
        } catch (IllegalArgumentException e) {
            System.out.println("Error de Fábrica: " + e.getMessage());
            scanner.close();
            return;
        }
        
        double orderTotal = newOrder.getTotal();
        System.out.println("Monto a pagar: " + orderTotal);
        // 
        
        // --- STRATEGY USAGE ---
        PaymentStrategy paymentMethod = null;
        
        System.out.println("\n2. Seleccione un método de pago (1: Tarjeta, 2: Efectivo):");
        String paymentChoice = scanner.nextLine();
        
        // The Context (MainApp) selects the Strategy at runtime
        if ("1".equals(paymentChoice)) {
            System.out.print("Ingrese el número de tarjeta (4 dígitos visibles): ");
            String cardNum = scanner.nextLine();
            System.out.print("Ingrese el nombre en la tarjeta: ");
            String name = scanner.nextLine();
            
            paymentMethod = new CardPayment(cardNum, name);
        } else if ("2".equals(paymentChoice)) {
            // Passes the scanner to the CashPayment strategy for interactive input
            paymentMethod = new CashPayment(scanner); 
        } else {
            System.out.println("Opción de pago no válida. Cancelando pedido.");
            scanner.close();
            return;
        }

        // The strategy is executed
        paymentMethod.pay(orderTotal); 
        System.out.println("\n¡Pago y pedido completado! Gracias por su compra, " + customerName + ".");
        // 

        scanner.close();
    }
}