package solid.isp;

/**
 * EXEMPLO 6: Sistema de Veículos - APLICANDO ISP
 * 
 * SOLUÇÃO: Separar interfaces por tipo de veículo e capacidade
 */

// Interfaces específicas
interface Startable {
    void start();
}

interface Stoppable {
    void stop();
}

interface Navigable {
    void navigate();
}

interface Honkable {
    void honk();
}

// Classe base comum
abstract class Vehicle {
    protected String name;
    
    public Vehicle(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
}

// Carro implementa Startable, Stoppable e Honkable
class Car extends Vehicle implements Startable, Stoppable, Honkable {
    public Car() {
        super("Carro");
    }
    
    public void start() {
        System.out.println("Carro ligando...");
    }
    
    public void stop() {
        System.out.println("Carro parando...");
    }
    
    public void honk() {
        System.out.println("Bi bi!");
    }
}

// Barco implementa Startable, Stoppable e Navigable
class Boat extends Vehicle implements Startable, Stoppable, Navigable {
    public Boat() {
        super("Barco");
    }
    
    public void start() {
        System.out.println("Barco ligando...");
    }
    
    public void stop() {
        System.out.println("Barco parando...");
    }
    
    public void navigate() {
        System.out.println("Barco navegando...");
    }
}

// Moto implementa Startable, Stoppable e Honkable
class Motorcycle extends Vehicle implements Startable, Stoppable, Honkable {
    public Motorcycle() {
        super("Moto");
    }
    
    public void start() {
        System.out.println("Moto ligando...");
    }
    
    public void stop() {
        System.out.println("Moto parando...");
    }
    
    public void honk() {
        System.out.println("Beep beep!");
    }
}

// Submarino implementa todas as interfaces
class Submarine extends Vehicle implements Startable, Stoppable, Navigable, Honkable {
    public Submarine() {
        super("Submarino");
    }
    
    public void start() {
        System.out.println("Submarino ligando...");
    }
    
    public void stop() {
        System.out.println("Submarino parando...");
    }
    
    public void navigate() {
        System.out.println("Submarino navegando submerso...");
    }
    
    public void honk() {
        System.out.println("Som de sonar!");
    }
}

public class VehicleIspAfter {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle boat = new Boat();
        Vehicle motorcycle = new Motorcycle();
        Vehicle submarine = new Submarine();
        
        System.out.println(car.getName());
        if (car instanceof Startable) {
            ((Startable) car).start();
        }
        if (car instanceof Honkable) {
            ((Honkable) car).honk();
        }
        
        System.out.println("\n" + boat.getName());
        if (boat instanceof Startable) {
            ((Startable) boat).start();
        }
        if (boat instanceof Navigable) {
            ((Navigable) boat).navigate();
        }
        
        System.out.println("\n" + motorcycle.getName());
        if (motorcycle instanceof Startable) {
            ((Startable) motorcycle).start();
        }
        if (motorcycle instanceof Honkable) {
            ((Honkable) motorcycle).honk();
        }
        
        System.out.println("\n" + submarine.getName());
        if (submarine instanceof Startable) {
            ((Startable) submarine).start();
        }
        if (submarine instanceof Navigable) {
            ((Navigable) submarine).navigate();
        }
        if (submarine instanceof Honkable) {
            ((Honkable) submarine).honk();
        }
    }
}
