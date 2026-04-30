package solid.lsp;

/**
 * EXEMPLO 5: Sistema de Veículos - APLICANDO LSP
 * 
 * SOLUÇÃO: Usar interfaces específicas para diferentes tipos de veículos
 */

// Interface básica para veículos
interface Vehicle {
    void start();
}

// Interface para veículos com porta-malas
interface TrunkVehicle {
    void openTrunk();
}

// Interface para veículos com rodas
interface WheeledVehicle {
    void accelerate();
}

// Carro implementa múltiplas interfaces
class Car implements Vehicle, TrunkVehicle, WheeledVehicle {
    public void start() {
        System.out.println("Carro: Ligando motor V8...");
    }
    
    public void openTrunk() {
        System.out.println("Carro: Abrindo porta-malas...");
    }
    
    public void accelerate() {
        System.out.println("Carro: Acelerando...");
    }
}

// Moto implementa apenas interfaces relevantes
class Motorcycle implements Vehicle, WheeledVehicle {
    public void start() {
        System.out.println("Moto: Ligando motor...");
    }
    
    public void accelerate() {
        System.out.println("Moto: Acelerando...");
    }
}

// Caminhão implementa múltiplas interfaces
class Truck implements Vehicle, TrunkVehicle, WheeledVehicle {
    public void start() {
        System.out.println("Caminhão: Ligando motor diesel...");
    }
    
    public void openTrunk() {
        System.out.println("Caminhão: Abrindo compartimento de carga...");
    }
    
    public void accelerate() {
        System.out.println("Caminhão: Acelerando...");
    }
}

public class VehicleExampleAfter {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle motorcycle = new Motorcycle();
        
        car.start();
        motorcycle.start();
        
        // Usa interfaces específicas quando necessário
        if (car instanceof TrunkVehicle) {
            ((TrunkVehicle) car).openTrunk();
        }
        
        if (car instanceof WheeledVehicle) {
            ((WheeledVehicle) car).accelerate();
        }
        
        if (motorcycle instanceof WheeledVehicle) {
            ((WheeledVehicle) motorcycle).accelerate();
        }
        
        // Moto não implementa TrunkVehicle, então não tem openTrunk()
    }
}
