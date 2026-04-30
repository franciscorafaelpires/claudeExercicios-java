package solid.isp;

/**
 * EXEMPLO 6: Sistema de Veículos
 * 
 * VIOLAÇÃO DO ISP: A interface Vehicle força classes a implementarem
 * métodos que não usam (como navegar para carros)
 */
interface Vehicle {
    void start();
    void stop();
    void navigate();
    void honk();
}

class Car implements Vehicle {
    public void start() {
        System.out.println("Carro ligando...");
    }
    
    public void stop() {
        System.out.println("Carro parando...");
    }
    
    // VIOLAÇÃO: Carros não navegam (no sentido marítimo)
    public void navigate() {
        throw new UnsupportedOperationException("Cars cannot navigate!");
    }
    
    public void honk() {
        System.out.println("Bi bi!");
    }
}

class Boat implements Vehicle {
    public void start() {
        System.out.println("Barco ligando...");
    }
    
    public void stop() {
        System.out.println("Barco parando...");
    }
    
    public void navigate() {
        System.out.println("Barco navegando...");
    }
    
    // VIOLAÇÃO: Barcos não buzinam como carros
    public void honk() {
        throw new UnsupportedOperationException("Boats don't honk!");
    }
}

class Motorcycle implements Vehicle {
    public void start() {
        System.out.println("Moto ligando...");
    }
    
    public void stop() {
        System.out.println("Moto parando...");
    }
    
    // VIOLAÇÃO: Motos não navegam
    public void navigate() {
        throw new UnsupportedOperationException("Motorcycles cannot navigate!");
    }
    
    public void honk() {
        System.out.println("Beep beep!");
    }
}

public class VehicleIspBefore {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle boat = new Boat();
        Vehicle motorcycle = new Motorcycle();
        
        car.start();
        car.honk();
        
        boat.start();
        boat.navigate();
        
        motorcycle.start();
        
        // VIOLAÇÃO DO ISP: Métodos não suportados
        try {
            car.navigate();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        try {
            boat.honk();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
