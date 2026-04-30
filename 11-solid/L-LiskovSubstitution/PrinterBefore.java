package solid.lsp;

/**
 * EXEMPLO 8: Sistema de Impressão
 * 
 * VIOLAÇÃO DO LSP: A classe BlackAndWhitePrinter quebra o comportamento esperado de Printer
 * quando métodos de impressão colorida são chamados
 */
class Printer {
    public void print(String document) {
        System.out.println("Imprimindo: " + document);
    }
    
    public void printColor(String document) {
        System.out.println("Imprimindo colorido: " + document);
    }
    
    public void scan(String document) {
        System.out.println("Escaneando: " + document);
    }
}

class ColorPrinter extends Printer {
    @Override
    public void print(String document) {
        System.out.println("Imprimindo P&B: " + document);
    }
    
    @Override
    public void printColor(String document) {
        System.out.println("Imprimindo COLORIDO: " + document);
    }
    
    @Override
    public void scan(String document) {
        System.out.println("Escaneando: " + document);
    }
}

class BlackAndWhitePrinter extends Printer {
    @Override
    public void print(String document) {
        System.out.println("Imprimindo P&B: " + document);
    }
    
    @Override
    public void printColor(String document) {
        // VIOLAÇÃO: Impressora P&B não pode imprimir colorido
        throw new UnsupportedOperationException("Black and white printer cannot print in color!");
    }
    
    @Override
    public void scan(String document) {
        System.out.println("Escaneando P&B: " + document);
    }
}

public class PrinterExampleBefore {
    public static void main(String[] args) {
        Printer color = new ColorPrinter();
        Printer bw = new BlackAndWhitePrinter();
        
        color.print("documento.pdf");
        color.printColor("documento.pdf"); // Funciona
        
        bw.print("documento.pdf");
        
        // VIOLAÇÃO DO LSP: Substituir ColorPrinter por BlackAndWhitePrinter quebra o programa
        try {
            bw.printColor("documento.pdf"); // Lança exceção!
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
