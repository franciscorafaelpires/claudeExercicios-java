package solid.lsp;

/**
 * EXEMPLO 8: Sistema de Impressão - APLICANDO LSP
 * 
 * SOLUÇÃO: Usar interfaces específicas para diferentes capacidades de impressão
 */

// Interface básica de impressão
interface Printable {
    void print(String document);
}

// Interface para impressão colorida
interface ColorPrintable {
    void printColor(String document);
}

// Interface para escaneamento
interface Scannable {
    void scan(String document);
}

// Impressora Colorida implementa todas as interfaces
class ColorPrinter implements Printable, ColorPrintable, Scannable {
    public void print(String document) {
        System.out.println("Imprimindo P&B: " + document);
    }
    
    public void printColor(String document) {
        System.out.println("Imprimindo COLORIDO: " + document);
    }
    
    public void scan(String document) {
        System.out.println("Escaneando: " + document);
    }
}

// Impressora P&B implementa apenas Printable e Scannable
class BlackAndWhitePrinter implements Printable, Scannable {
    public void print(String document) {
        System.out.println("Imprimindo P&B: " + document);
    }
    
    public void scan(String document) {
        System.out.println("Escaneando P&B: " + document);
    }
}

// Scanner implementa apenas Scannable
class Scanner implements Scannable {
    public void scan(String document) {
        System.out.println("Escaneando profissional: " + document);
    }
}

// Multifuncional implementa todas as interfaces
class MultiFunctionPrinter implements Printable, ColorPrintable, Scannable {
    public void print(String document) {
        System.out.println("Multifuncional P&B: " + document);
    }
    
    public void printColor(String document) {
        System.out.println("Multifuncional COLORIDO: " + document);
    }
    
    public void scan(String document) {
        System.out.println("Multifuncional Escaneando: " + document);
    }
}

public class PrinterExampleAfter {
    public static void main(String[] args) {
        Printable color = new ColorPrinter();
        Printable bw = new BlackAndWhitePrinter();
        
        color.print("documento.pdf");
        bw.print("documento.pdf");
        
        // Usa interfaces específicas quando necessário
        if (color instanceof ColorPrintable) {
            ((ColorPrintable) color).printColor("documento.pdf");
        }
        
        if (color instanceof Scannable) {
            ((Scannable) color).scan("documento.pdf");
        }
        
        if (bw instanceof Scannable) {
            ((Scannable) bw).scan("documento.pdf");
        }
        
        // BW não implementa ColorPrintable, então não tem printColor()
        System.out.println("Impressora P&B não imprime colorido");
    }
}
