package solid.isp;

/**
 * EXEMPLO 4: Sistema de Dispositivos - APLICANDO ISP
 * 
 * SOLUÇÃO: Separar interfaces por funcionalidade específica
 */

// Interfaces específicas
interface Printable {
    void print(String document);
}

interface Scannable {
    void scan(String document);
}

interface Faxable {
    void fax(String document);
}

interface WiFiEnabled {
    void wifiConnect();
}

// Impressora Multifuncional implementa todas as interfaces
class MultiFunctionPrinter implements Printable, Scannable, Faxable, WiFiEnabled {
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

// Impressora Simples implementa apenas Printable
class SimplePrinter implements Printable {
    public void print(String document) {
        System.out.println("Imprimindo: " + document);
    }
}

// Scanner implementa apenas Scannable
class Scanner implements Scannable {
    public void scan(String document) {
        System.out.println("Escaneando: " + document);
    }
}

// Impressora com WiFi implementa Printable e WiFiEnabled
class WiFiPrinter implements Printable, WiFiEnabled {
    public void print(String document) {
        System.out.println("Imprimindo: " + document);
    }
    
    public void wifiConnect() {
        System.out.println("Conectando WiFi...");
    }
}

public class DeviceExampleAfter {
    public static void main(String[] args) {
        Printable simple = new SimplePrinter();
        simple.print("doc.pdf");
        
        Scannable scanner = new Scanner();
        scanner.scan("doc.pdf");
        
        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        mfp.print("doc.pdf");
        mfp.scan("doc.pdf");
        mfp.fax("doc.pdf");
        mfp.wifiConnect();
        
        WiFiPrinter wifiPrinter = new WiFiPrinter();
        wifiPrinter.print("doc.pdf");
        wifiPrinter.wifiConnect();
    }
}
