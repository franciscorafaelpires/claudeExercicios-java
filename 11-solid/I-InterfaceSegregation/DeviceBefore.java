package solid.isp;

/**
 * EXEMPLO 4: Sistema de Dispositivos
 * 
 * VIOLAÇÃO DO ISP: A interface SmartDevice força classes a implementarem
 * métodos que não usam (como fax para dispositivos simples)
 */
interface SmartDevice {
    void print(String document);
    void scan(String document);
    void fax(String document);
    void wifiConnect();
}

class MultiFunctionPrinter implements SmartDevice {
    public void print(String document) {
        System.out.println("Imprimindo: " + document);
    }
    
    public void scan(String document) {
        System.out.println("Escaneando: " + document);
    }
    
    public void fax(String document) {
        System.out.println("Enviando fax: " + document);
    }
    
    public void wifiConnect() {
        System.out.println("Conectando WiFi...");
    }
}

class SimplePrinter implements SmartDevice {
    public void print(String document) {
        System.out.println("Imprimindo: " + document);
    }
    
    // VIOLAÇÃO: Impressora simples não escaneia
    public void scan(String document) {
        throw new UnsupportedOperationException("Simple printer cannot scan!");
    }
    
    // VIOLAÇÃO: Impressora simples não envia fax
    public void fax(String document) {
        throw new UnsupportedOperationException("Simple printer cannot fax!");
    }
    
    // VIOLAÇÃO: Impressora simples não tem WiFi
    public void wifiConnect() {
        throw new UnsupportedOperationException("Simple printer has no WiFi!");
    }
}

public class DeviceExampleBefore {
    public static void main(String[] args) {
        SmartDevice mfp = new MultiFunctionPrinter();
        SmartDevice simple = new SimplePrinter();
        
        mfp.print("doc.pdf");
        mfp.scan("doc.pdf");
        
        simple.print("doc.pdf");
        
        // VIOLAÇÃO DO ISP: Métodos não suportados
        try {
            simple.scan("doc.pdf");
        } catch (Exception e) {
            System.out.println("Erro scan: " + e.getMessage());
        }
        
        try {
            simple.fax("doc.pdf");
        } catch (Exception e) {
            System.out.println("Erro fax: " + e.getMessage());
        }
    }
}
