package solid.lsp;

/**
 * EXEMPLO 4: Sistema de Aves
 * 
 * VIOLAÇÃO DO LSP: A classe Penguin quebra o comportamento esperado de Bird
 * quando substituída, pois penguins não podem voar
 */
class Bird {
    public void fly() {
        System.out.println("Voando...");
    }
}

class Eagle extends Bird {
    @Override
    public void fly() {
        System.out.println("Águia voando alto...");
    }
}

class Penguin extends Bird {
    @Override
    public void fly() {
        // VIOLAÇÃO: Penguin não pode voar, mas é forçado a implementar o método
        throw new UnsupportedOperationException("Penguins cannot fly!");
    }
}

public class BirdExampleBefore {
    public static void main(String[] args) {
        Bird eagle = new Eagle();
        Bird penguin = new Penguin();
        
        eagle.fly(); // Funciona
        
        // VIOLAÇÃO DO LSP: Substituir Eagle por Penguin quebra o programa
        try {
            penguin.fly(); // Lança exceção!
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
