package solid.srp;

import java.util.List;
import java.util.ArrayList;

/**
 * EXEMPLO 7: Sistema de Catálogo de Produtos - APLICANDO SRP
 * 
 * SOLUÇÃO: Cada classe tem uma única responsabilidade bem definida
 */

// Classe 1: Modelo de dados do produto
class Product {
    private String id;
    private String name;
    private double price;
    private int stock;
    private String category;
    
    public Product(String id, String name, double price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }
    
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getCategory() { return category; }
    public void setStock(int stock) { this.stock = stock; }
}

// Classe 2: Calculadora de Preços (única responsabilidade)
class PriceCalculator {
    public double calculateDiscount(Product product, int discountPercent) {
        return product.getPrice() - (product.getPrice() * discountPercent / 100);
    }
}

// Classe 3: Validador de Estoque (única responsabilidade)
class StockValidator {
    public boolean isAvailable(Product product, int quantity) {
        return product.getStock() >= quantity;
    }
}

// Classe 4: Gerenciador de Estoque (única responsabilidade)
class StockManager {
    public void update(Product product, int quantity) {
        if (quantity > 0 && quantity <= product.getStock()) {
            product.setStock(product.getStock() - quantity);
            System.out.println("Estoque atualizado: " + product.getStock() + " unidades");
        }
    }
}

// Classe 5: Serializador JSON (única responsabilidade)
class JsonSerializer {
    public String serialize(Product product) {
        return "{\"id\":\"" + product.getId() + "\",\"name\":\"" + product.getName() + 
               "\",\"price\":" + product.getPrice() + ",\"stock\":" + product.getStock() + "}";
    }
}

// Classe 6: Serializador XML (única responsabilidade)
class XmlSerializer {
    public String serialize(Product product) {
        return "<product><id>" + product.getId() + "</id><name>" + product.getName() + 
               "</name><price>" + product.getPrice() + "</price><stock>" + product.getStock() + "</stock></product>";
    }
}

// Classe 7: Cache Service (única responsabilidade)
class CacheService {
    public void save(Product product) {
        System.out.println("Salvando produto " + product.getName() + " em cache...");
    }
}

// Classe principal orquestrando tudo
public class ProductAfter {
    public static void main(String[] args) {
        // Criando produto
        Product product = new Product("P001", "Notebook Dell", 3500.00, 10, "ELETRONICOS");
        
        // Calculando preço com desconto
        PriceCalculator priceCalculator = new PriceCalculator();
        double discountedPrice = priceCalculator.calculateDiscount(product, 15);
        System.out.println("Preço com desconto: R$ " + discountedPrice);
        
        // Validando estoque
        StockValidator stockValidator = new StockValidator();
        if (stockValidator.isAvailable(product, 2)) {
            System.out.println("Produto disponível para venda!");
            
            // Atualizando estoque
            StockManager stockManager = new StockManager();
            stockManager.update(product, 2);
        }
        
        // Serializando
        JsonSerializer jsonSerializer = new JsonSerializer();
        XmlSerializer xmlSerializer = new XmlSerializer();
        System.out.println("JSON: " + jsonSerializer.serialize(product));
        System.out.println("XML: " + xmlSerializer.serialize(product));
        
        // Salvando em cache
        CacheService cacheService = new CacheService();
        cacheService.save(product);
        
        System.out.println("\nOperações concluídas!");
    }
}
