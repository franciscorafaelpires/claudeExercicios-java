package solid.dip;

/**
 * EXEMPLO 6: Sistema de Pedidos
 * 
 * VIOLAÇÃO DO DIP: A classe OrderService depende diretamente
 * de OrderRepository e EmailNotifier em vez de abstrações
 */
class OrderRepository {
    public void saveOrder(String orderId, double amount) {
        System.out.println("Salvando pedido " + orderId + " no banco...");
        System.out.println("Valor: R$ " + amount);
    }
}

class EmailNotifier {
    public void notifyCustomer(String email, String message) {
        System.out.println("Enviando email para: " + email);
        System.out.println("Mensagem: " + message);
    }
}

class OrderService {
    private OrderRepository repository;
    private EmailNotifier notifier;
    
    public OrderService() {
        // VIOLAÇÃO: Dependências criadas diretamente
        this.repository = new OrderRepository();
        this.notifier = new EmailNotifier();
    }
    
    public void createOrder(String orderId, double amount, String customerEmail) {
        repository.saveOrder(orderId, amount);
        notifier.notifyCustomer(customerEmail, "Pedido " + orderId + " criado!");
    }
}

public class OrderServiceBefore {
    public static void main(String[] args) {
        OrderService service = new OrderService();
        service.createOrder("PED001", 250.00, "cliente@email.com");
    }
}
