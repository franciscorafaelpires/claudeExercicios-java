package solid.isp;

/**
 * EXEMPLO 9: Sistema de Eletrodomésticos - APLICANDO ISP
 * 
 * SOLUÇÃO: Separar interfaces por funcionalidade específica
 */

// Interfaces básicas
interface Turnable {
    void turnOn();
    void turnOff();
}

interface TemperatureControllable {
    void setTemperature(int temp);
}

interface Freezable {
    void freeze();
}

interface Heatable {
    void heat();
}

interface Blendable {
    void blend();
}

// Geladeira implementa Turnable, TemperatureControllable e Freezable
class Refrigerator implements Turnable, TemperatureControllable, Freezable {
    public void turnOn() {
        System.out.println("Geladeira ligando...");
    }
    
    public void turnOff() {
        System.out.println("Geladeira desligando...");
    }
    
    public void setTemperature(int temp) {
        System.out.println("Ajustando temperatura: " + temp + "°C");
    }
    
    public void freeze() {
        System.out.println("Congelando...");
    }
}

// Microondas implementa Turnable, TemperatureControllable e Heatable
class Microwave implements Turnable, TemperatureControllable, Heatable {
    public void turnOn() {
        System.out.println("Microondas ligando...");
    }
    
    public void turnOff() {
        System.out.println("Microondas desligando...");
    }
    
    public void setTemperature(int temp) {
        System.out.println("Ajustando potência: " + temp + "%");
    }
    
    public void heat() {
        System.out.println("Esquentando...");
    }
}

// Liquidificador implementa apenas Turnable e Blendable
class Blender implements Turnable, Blendable {
    public void turnOn() {
        System.out.println("Liquidificador ligando...");
    }
    
    public void turnOff() {
        System.out.println("Liquidificador desligando...");
    }
    
    public void blend() {
        System.out.println("Batendo...");
    }
}

// Forno implementa Turnable, TemperatureControllable e Heatable
class Oven implements Turnable, TemperatureControllable, Heatable {
    public void turnOn() {
        System.out.println("Forno ligando...");
    }
    
    public void turnOff() {
        System.out.println("Forno desligando...");
    }
    
    public void setTemperature(int temp) {
        System.out.println("Ajustando temperatura: " + temp + "°C");
    }
    
    public void heat() {
        System.out.println("Assando...");
    }
}

// Air Fryer implementa todas as interfaces exceto Freezable e Blendable
class AirFryer implements Turnable, TemperatureControllable, Heatable {
    public void turnOn() {
        System.out.println("Air Fryer ligando...");
    }
    
    public void turnOff() {
        System.out.println("Air Fryer desligando...");
    }
    
    public void setTemperature(int temp) {
        System.out.println("Ajustando temperatura: " + temp + "°C");
    }
    
    public void heat() {
        System.out.println("Fritando com ar quente...");
    }
}

public class ApplianceExampleAfter {
    public static void main(String[] args) {
        Turnable refrigerator = new Refrigerator();
        Turnable microwave = new Microwave();
        Turnable blender = new Blender();
        
        refrigerator.turnOn();
        microwave.turnOn();
        blender.turnOn();
        
        // Usa interfaces específicas quando necessário
        if (refrigerator instanceof TemperatureControllable) {
            ((TemperatureControllable) refrigerator).setTemperature(5);
        }
        if (refrigerator instanceof Freezable) {
            ((Freezable) refrigerator).freeze();
        }
        
        if (microwave instanceof TemperatureControllable) {
            ((TemperatureControllable) microwave).setTemperature(80);
        }
        if (microwave instanceof Heatable) {
            ((Heatable) microwave).heat();
        }
        
        if (blender instanceof Blendable) {
            ((Blendable) blender).blend();
        }
        
        System.out.println("\nCada eletrodoméstico implementa apenas suas funcionalidades!");
    }
}
