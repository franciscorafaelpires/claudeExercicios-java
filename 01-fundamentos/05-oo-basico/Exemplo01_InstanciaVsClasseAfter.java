package poo.basico.example01;

public class InstanciaVsClasseAfter {
    public static void main(String[] args) {
        System.out.println("=== Depois (Instância) ===");
        // Criando instâncias da classe
        CalcHelper calc1 = new CalcHelper();
        CalcHelper calc2 = new CalcHelper();
        
        int resultado1 = calc1.sumInstance(5, 3);
        int resultado2 = calc2.sumInstance(2, 8);
        
        System.out.println("calc1: 5 + 3 = " + resultado1); // 8
        System.out.println("calc2: 2 + 8 = " + resultado2); // 10
    }
}

class CalcHelper {
    // Atributo de instância - cada objeto tem seu próprio
    private int lastResult;
    
    // Método de instância - cada instância tem seu estado
    public int sumInstance(int a, int b) {
        lastResult = a + b;
        return lastResult;
    }
    
    // Método estático - compartilhado entre todas as instâncias
    public static int sumStatic(int a, int b) {
        return a + b;
    }
}