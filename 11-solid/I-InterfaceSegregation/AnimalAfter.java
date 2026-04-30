package solid.isp;

/**
 * EXEMPLO 5: Sistema de Animais - APLICANDO ISP
 * 
 * SOLUÇÃO: Separar interfaces por tipo de movimento
 */

// Interfaces específicas de movimento
interface Walker {
    void walk();
}

interface Swimmer {
    void swim();
}

interface Flyer {
    void fly();
}

// Interface para animais que fazem som
interface SoundMaker {
    void makeSound();
}

// Classe base comum
abstract class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
}

// Cachorro implementa Walker, Swimmer e SoundMaker
class Dog extends Animal implements Walker, Swimmer, SoundMaker {
    public Dog() {
        super("Cachorro");
    }
    
    public void walk() {
        System.out.println("Cachorro andando...");
    }
    
    public void swim() {
        System.out.println("Cachorro nadando...");
    }
    
    public void makeSound() {
        System.out.println("Au au!");
    }
}

// Peixe implementa apenas Swimmer e SoundMaker
class Fish extends Animal implements Swimmer, SoundMaker {
    public Fish() {
        super("Peixe");
    }
    
    public void swim() {
        System.out.println("Peixe nadando...");
    }
    
    public void makeSound() {
        System.out.println("...");
    }
}

// Águia implementa Flyer e SoundMaker
class Eagle extends Animal implements Flyer, SoundMaker {
    public Eagle() {
        super("Águia");
    }
    
    public void fly() {
        System.out.println("Águia voando...");
    }
    
    public void makeSound() {
        System.out.println("Cri cri!");
    }
}

// Pato implementa todas as interfaces
class Duck extends Animal implements Walker, Swimmer, Flyer, SoundMaker {
    public Duck() {
        super("Pato");
    }
    
    public void walk() {
        System.out.println("Pato andando...");
    }
    
    public void swim() {
        System.out.println("Pato nadando...");
    }
    
    public void fly() {
        System.out.println("Pato voando...");
    }
    
    public void makeSound() {
        System.out.println("Quack quack!");
    }
}

public class AnimalExampleAfter {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal fish = new Fish();
        Animal eagle = new Eagle();
        Animal duck = new Duck();
        
        System.out.println(dog.getName());
        if (dog instanceof Walker) {
            ((Walker) dog).walk();
        }
        if (dog instanceof Swimmer) {
            ((Swimmer) dog).swim();
        }
        if (dog instanceof SoundMaker) {
            ((SoundMaker) dog).makeSound();
        }
        
        System.out.println("\n" + fish.getName());
        if (fish instanceof Swimmer) {
            ((Swimmer) fish).swim();
        }
        if (fish instanceof SoundMaker) {
            ((SoundMaker) fish).makeSound();
        }
        
        System.out.println("\n" + eagle.getName());
        if (eagle instanceof Flyer) {
            ((Flyer) eagle).fly();
        }
        if (eagle instanceof SoundMaker) {
            ((SoundMaker) eagle).makeSound();
        }
        
        System.out.println("\n" + duck.getName());
        if (duck instanceof Walker) {
            ((Walker) duck).walk();
        }
        if (duck instanceof Swimmer) {
            ((Swimmer) duck).swim();
        }
        if (duck instanceof Flyer) {
            ((Flyer) duck).fly();
        }
        if (duck instanceof SoundMaker) {
            ((SoundMaker) duck).makeSound();
        }
    }
}
