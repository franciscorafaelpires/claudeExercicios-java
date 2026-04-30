package solid.isp;

/**
 * EXEMPLO 5: Sistema de Animais
 * 
 * VIOLAÇÃO DO ISP: A interface Animal força classes a implementarem
 * métodos que não usam (como voar para animais terrestres)
 */
interface Animal {
    void walk();
    void swim();
    void fly();
    void makeSound();
}

class Dog implements Animal {
    public void walk() {
        System.out.println("Cachorro andando...");
    }
    
    public void swim() {
        System.out.println("Cachorro nadando...");
    }
    
    // VIOLAÇÃO: Cachorros não voam
    public void fly() {
        throw new UnsupportedOperationException("Dogs cannot fly!");
    }
    
    public void makeSound() {
        System.out.println("Au au!");
    }
}

class Fish implements Animal {
    // VIOLAÇÃO: Peixes não andam
    public void walk() {
        throw new UnsupportedOperationException("Fish cannot walk!");
    }
    
    public void swim() {
        System.out.println("Peixe nadando...");
    }
    
    // VIOLAÇÃO: Peixes não voam
    public void fly() {
        throw new UnsupportedOperationException("Fish cannot fly!");
    }
    
    public void makeSound() {
        System.out.println("...");
    }
}

class Eagle implements Animal {
    // VIOLAÇÃO: Águias não andam (não da forma típica)
    public void walk() {
        throw new UnsupportedOperationException("Eagles don't walk!");
    }
    
    // VIOLAÇÃO: Águias não nadam
    public void swim() {
        throw new UnsupportedOperationException("Eagles cannot swim!");
    }
    
    public void fly() {
        System.out.println("Águia voando...");
    }
    
    public void makeSound() {
        System.out.println("Cri cri!");
    }
}

public class AnimalExampleBefore {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal fish = new Fish();
        Animal eagle = new Eagle();
        
        dog.walk();
        dog.makeSound();
        
        fish.swim();
        
        eagle.fly();
        
        // VIOLAÇÃO DO ISP: Métodos não suportados
        try {
            dog.fly();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        try {
            fish.walk();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
