package poo.basico.example01;

public class InstanciaVsClasseBefore {
    public static void main(String[] args) {
        System.out.println("=== Antes (Estático) ===");
        // Chamando método estático diretamente na classe
        int resultado = CalcHelper.sumStatic(5, 3);
        System.out.println("5 + 3 = " + resultado); // 8
    }
}

class CalcHelper {
    // Método estático - pertence à classe, não precisa de instância
    public static int sumStatic(int a, int b) {
        return a + b;
    }
}