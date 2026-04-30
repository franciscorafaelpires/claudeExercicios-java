package solid.isp;

/**
 * EXEMPLO 9: Sistema de Eletrodomésticos
 * 
 * VIOLAÇÃO DO ISP: A interface Appliance força classes a implementarem
 * métodos que não usam (como congelar para microondas)
 */
interface Appliance {
    void turnOn();
    void turnOff();
    void setTemperature(int temp);
    void freeze();
    void heat();
    void blend();
}

class Refrigerator implements Appliance {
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
    
    // VIOLAÇÃO: Geladeira não esquenta
    public void heat() {
        throw new UnsupportedOperationException("Refrigerator cannot heat!");
    }
    
    // VIOLAÇÃO: Geladeira não bate
    public void blend() {
        throw new UnsupportedOperationException("Refrigerator cannot blend!");
    }
}

class Microwave implements Appliance {
    public void turnOn() {
        System.out.println("Microondas ligando...");
    }
    
    public void turnOff() {
        System.out.println("Microondas desligando...");
    }
    
    public void setTemperature(int temp) {
        System.out.println("Ajustando potência: " + temp + "%");
    }
    
    // VIOLAÇÃO: Microondas não congela
    public void freeze() {
        throw new UnsupportedOperationException("Microwave cannot freeze!");
    }
    
    public void heat() {
        System.out.println("Esquentando...");
    }
    
    // VIOLAÇÃO: Microondas não bate
    public void blend() {
        throw new UnsupportedOperationException("Microwave cannot blend!");
    }
}

class Blender implements Appliance {
    public void turnOn() {
        System.out.println("Liquidificador ligando...");
    }
    
    public void turnOff() {
        System.out.println("Liquidificador desligando...");
    }
    
    // VIOLAÇÃO: Liquidificador não tem controle de temperatura
    public void setTemperature(int temp) {
        throw new UnsupportedOperationException("Blender has no temperature control!");
    }
    
    // VIOLAÇÃO: Liquidificador não congela
    public void freeze() {
        throw new UnsupportedOperationException("Blender cannot freeze!");
    }
    
    // VIOLAÇÃO: Liquidificador não esquenta
    public void heat() {
        throw new UnsupportedOperationException("Blender cannot heat!");
    }
    
    public void blend() {
        System.out.println("Batendo...");
    }
}

public class ApplianceExampleBefore {
    public static void main(String[] args) {
        Appliance refrigerator = new Refrigerator();
        Appliance microwave = new Microwave();
        Appliance blender = new Blender();
        
        refrigerator.turnOn();
        refrigerator.freeze();
        
        microwave.turnOn();
        microwave.heat();
        
        blender.turnOn();
        
        // VIOLAÇÃO DO ISP: Métodos não suportados
        try {
            refrigerator.heat();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        try {
            blender.freeze();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
