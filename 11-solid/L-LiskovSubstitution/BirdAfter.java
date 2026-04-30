package solid.lsp;

/**
 * EXEMPLO 4: Sistema de Aves - APLICANDO LSP
 * 
 * SOLUÇÃO: Separar aves que voam das que não voam usando interfaces
 */

// Interface para aves que voam
interface FlyingBird {
    void fly();
}

// Interface para aves que não voam
interface NonFlyingBird {
    void walk();
}

// Classe base comum
abstract class Bird {
    protected String name;
    
    public Bird(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
}

// Águia implementa FlyingBird
class Eagle extends Bird implements FlyingBird {
    public Eagle() {
        super("Eagle");
    }
    
    public void fly() {
        System.out.println("Águia voando alto...");
    }
}

// Pinguim implementa NonFlyingBird
class Penguin extends Bird implements NonFlyingBird {
    public Penguin() {
        super("Penguin");
    }
    
    public void walk() {
        System.out.println("Pinguim andando...");
    }
}

// Pato implementa FlyingBird
class Duck extends Bird implements FlyingBird {
    public Duck() {
        super("Duck");
    }
    
    public void fly() {
        System.out.println("Pato voando baixo...");
    }
}

public class BirdExampleAfter {
    public static void main(String[] args) {
        Bird eagle = new Eagle();
        Bird penguin = new Penguin();
        Bird duck = new Duck();
        
        System.out.println(eagle.getName());
        if (eagle instanceof FlyingBird) {
            ((FlyingBird) eagle).fly();
        }
        
        System.out.println(penguin.getName());
        if (penguin instanceof NonFlyingBird) {
            ((NonFlyingBird) penguin).walk();
        }
        
        System.out.println(duck.getName());
        if (duck instanceof FlyingBird) {
            ((FlyingBird) duck).fly();
        }
    }
}
