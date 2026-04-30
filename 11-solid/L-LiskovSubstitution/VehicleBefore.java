package solid.lsp;

/**
 * EXEMPLO 5: Sistema de Veículos
 * 
 * VIOLAÇÃO DO LSP: A classe Motorcycle quebra o comportamento esperado de Vehicle
 * quando métodos específicos de carro são chamados
 */
class Vehicle {
    public void startEngine() {
        System.out.println("Ligando motor...");
    }
    
    public void openTrunk() {
        System.out.println("Abrindo porta-malas...");
    }
}

class Car extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Carro: Ligando motor V8...");
    }
    
    @Override
    public void openTrunk() {
        System.out.println("Carro: Abrindo porta-malas...");
    }
}

class Motorcycle extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Moto: Ligando motor...");
    }
    
    @Override
    public void openTrunk() {
        // VIOLAÇÃO: Moto não tem porta-malas
        throw new UnsupportedOperationException("Motorcycle has no trunk!");
    }
}

public class VehicleExampleBefore {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle motorcycle = new Motorcycle();
        
        car.startEngine();
        car.openTrunk(); // Funciona
        
        motorcycle.startEngine();
        
        // VIOLAÇÃO DO LSP: Substituir Car por Motorcycle quebra o programa
        try {
            motorcycle.openTrunk(); // Lança exceção!
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
