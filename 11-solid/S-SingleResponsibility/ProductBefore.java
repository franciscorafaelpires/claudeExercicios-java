package solid.srp;

import java.util.List;
import java.util.ArrayList;

/**
 * EXEMPLO 7: Sistema de Catálogo de Produtos
 * 
 * VIOLAÇÃO DO SRP: A classe Product faz tudo:
 * 1. Gerencia dados do produto
 * 2. Calcula preço com desconto
 * 3. Valida estoque
 * 4. Converte para JSON/XML
 * 5. Salva em cache
 */
public class ProductBefore {
    
    private String id;
    private String name;
    private double price;
    private int stock;
    private String category;
    
    public ProductBefore(String id, String name, double price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }
    
    // Responsabilidade 1: Aplicar desconto
    public double getDiscountedPrice(int discountPercent) {
        return price - (price * discountPercent / 100);
    }
    
    // Responsabilidade 2: Validar estoque (deveria estar em outra classe)
    public boolean isInStock(int quantity) {
        return stock >= quantity;
    }
    
    // Responsabilidade 3: Atualizar estoque (deveria estar em outra classe)
    public void updateStock(int quantity) {
        if (quantity > 0) {
            stock -= quantity;
            System.out.println("Estoque atualizado: " + stock + " unidades");
        }
    }
    
    // Responsabilidade 4: Converter para JSON (deveria estar em outra classe)
    public String toJson() {
        return "{\"id\":\"" + id + "\",\"name\":\"" + name + "\",\"price\":" + price + ",\"stock\":" + stock + "}";
    }
    
    // Responsabilidade 5: Converter para XML (deveria estar em outra classe)
    public String toXml() {
        return "<product><id>" + id + "</id><name>" + name + "</name><price>" + price + "</price><stock>" + stock + "</stock></product>";
    }
    
    // Responsabilidade 6: Salvar em cache (deveria estar em outra classe)
    public void saveToCache() {
        System.out.println("Salvando produto " + name + " em cache...");
    }
}
