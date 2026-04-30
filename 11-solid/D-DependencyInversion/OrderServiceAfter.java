package solid.dip;

/**
 * EXEMPLO 6: Sistema de Pedidos - APLICANDO DIP
 * 
 * SOLUÇÃO: OrderService depende de abstrações
 * (Repository e Notifier) em vez de implementações concretas
 */

// Abstrações
interface Repository {
    void save(String id, double amount);
}

interface Notifier {
    void notify(String recipient, String message);
}

// Implementações concretas de Repository
class OrderRepository implements Repository {
    public void save(String orderId, double amount) {
        System.out.println("Salvando pedido " + orderId + " no banco...");
        System.out.println("Valor: R$ " + amount);
    }
}

class FileRepository implements Repository {
    public void save(String orderId, double amount) {
        System.out.println("Salvando pedido " + orderId + " em arquivo...");
        System.out.println("Valor: R$ " + amount);
    }
}

class CacheRepository implements Repository {
    public void save(String orderId, double amount) {
        System.out.println("Salvando pedido " + orderId + " em cache...");
        System.out.println("Valor: R$ " + amount);
    }
}

// Implementações concretas de Notifier
class EmailNotifier implements Notifier {
    public void notify(String recipient, String message) {
        System.out.println("Enviando email para: " + recipient);
        System.out.println("Mensagem: " + message);
    }
}

class SmsNotifier implements Notifier {
    public void notify(String recipient, String message) {
        System.out.println("Enviando SMS para: " + recipient);
        System.out.println("Mensagem: " + message);
    }
}

class PushNotifier implements Notifier {
    public void notify(String recipient, String message) {
        System.out.println("Enviando push notification para: " + recipient);
        System.out.println("Mensagem: " + message);
    }
}

// Classe de alto nível
class OrderService {
    private Repository repository;
    private Notifier notifier;
    
    // DIP: Injeção de dependência via construtor
    public OrderService(Repository repository, Notifier notifier) {
        this.repository = repository;
        this.notifier = notifier;
    }
    
    public void createOrder(String orderId, double amount, String customerEmail) {
        repository.save(orderId, amount);
        notifier.notify(customerEmail, "Pedido " + orderId + " criado!");
    }
}

public class OrderServiceAfter {
    public static void main(String[] args) {
        // Combinações diferentes
        OrderService service1 = new OrderService(
            new OrderRepository(), 
            new EmailNotifier()
        );
        
        OrderService service2 = new OrderService(
            new FileRepository(), 
            new SmsNotifier()
        );
        
        OrderService service3 = new OrderService(
            new CacheRepository(), 
            new PushNotifier()
        );
        
        service1.createOrder("PED001", 250.00, "cliente@email.com");
        service2.createOrder("PED002", 150.00, "11999999999");
    }
}
