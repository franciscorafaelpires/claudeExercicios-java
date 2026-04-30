/**
 * Exercício: Varargs - Parâmetros Variáveis
 *
 * CONCEITOS APRENDIDOS:
 * - O que é varargs (...)
 * - Como usar parâmetros variáveis
 * - Simplificar chamada de métodos
 * - Compatibilidade com arrays
 *
 * O QUE É VARARGS?
 * Varargs permite passar qualquer número de argumentos para um método.
 * É uma sintaxe simplificada para arrays.
 *
 * SINTAXE:
 * public void metodo(int... numeros) { }
 *
 * FUNCIONAMENTO:
 * O compilador Java transforma varargs em array automaticamente.
 * método(1, 2, 3) -> método(new int[]{1, 2, 3})
 *
 * INSTRUCOES:
 * 1. Compile: javac Varargs.java
 * 2. Execute: java Varargs
 */

public class Varargs {
    public static void main(String[] args) {
        System.out.println("=== Varargs (Parâmetros Variáveis) ===\n");

        Calculadora calc = new Calculadora();

        // ================================================
        // SOMAR COM DIFERENTES QUANTIDADES
        // ================================================
        System.out.println("--- Soma com Varargs ---");
        System.out.println("Soma(1, 2) = " + calc.somar(1, 2));
        System.out.println("Soma(1, 2, 3) = " + calc.somar(1, 2, 3));
        System.out.println("Soma(1, 2, 3, 4, 5) = " + calc.somar(1, 2, 3, 4, 5));
        System.out.println("Soma() = " + calc.somar());

        // ================================================
        // MÉDIA COM VARARGS
        // ================================================
        System.out.println("\n--- Média com Varargs ---");
        System.out.println("Média(10, 20) = " + calc.media(10, 20));
        System.out.println("Média(10, 20, 30) = " + calc.media(10, 20, 30));
        System.out.println("Média(5, 10, 15, 20, 25) = " + calc.media(5, 10, 15, 20, 25));

        // ================================================
        // ENCONTRAR MÁXIMO/MÍNIMO
        // ================================================
        System.out.println("\n--- Máximo e Mínimo ---");
        System.out.println("Máximo(3, 7, 2, 9, 1) = " + calc.maximo(3, 7, 2, 9, 1));
        System.out.println("Mínimo(3, 7, 2, 9, 1) = " + calc.minimo(3, 7, 2, 9, 1));

        // ================================================
        // IMPRIMIR TODOS
        // ================================================
        System.out.println("\n--- Imprimir Valores ---");
        calc.imprimirTodos("Numéricos:", 1, 2, 3, 4, 5);
        calc.imprimirTodos("Strings:", "a", "b", "c");
        calc.imprimirTodos("Misturados:", 1, "dois", 3.0);

        // ================================================
        // COMBINAR VARARGS COM PARÂMETROS NORMAIS
        // ================================================
        System.out.println("\n--- Combinação de Parâmetros ---");
        System.out.println(calc.formatar("Total:", 10, 20, 30));
        System.out.println(calc.formatar("Média:", 15.5, 25.0, 35.0));

        // ================================================
        // VARARGS COM ARRAY
        // ================================================
        System.out.println("\n--- Varargs com Array ---");
        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println("Array como varargs: " + calc.somar(numeros));
    }
}

class Calculadora {
    // ================================================
    // SOMAR - aceita qualquer quantidade de números
    // ================================================
    public int somar(int... numeros) {
        int soma = 0;
        for (int numero : numeros) {
            soma += numero;
        }
        return soma;
    }

    // ================================================
    // MÉDIA - calcula a média dos números
    // ================================================
    public double media(double... numeros) {
        if (numeros.length == 0) {
            return 0;
        }
        double soma = 0;
        for (double numero : numeros) {
            soma += numero;
        }
        return soma / numeros.length;
    }

    // ================================================
    // MÁXIMO - encontra o maior valor
    // ================================================
    public int maximo(int... numeros) {
        if (numeros.length == 0) {
            throw new IllegalArgumentException("Deve haver pelo menos um número");
        }
        int max = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > max) {
                max = numeros[i];
            }
        }
        return max;
    }

    // ================================================
    // MÍNIMO - encontra o menor valor
    // ================================================
    public int minimo(int... numeros) {
        if (numeros.length == 0) {
            throw new IllegalArgumentException("Deve haver pelo menos um número");
        }
        int min = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < min) {
                min = numeros[i];
            }
        }
        return min;
    }

    // ================================================
    // IMPRIMIR TODOS - funciona com qualquer tipo (Object)
    // ================================================
    public void imprimirTodos(Object... valores) {
        System.out.print("[");
        for (int i = 0; i < valores.length; i++) {
            System.out.print(valores[i]);
            if (i < valores.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // ================================================
    // FORMATAR - combina String com varargs
    // ================================================
    public String formatar(String prefixo, double... valores) {
        StringBuilder sb = new StringBuilder(prefixo + " ");
        for (int i = 0; i < valores.length; i++) {
            sb.append(valores[i]);
            if (i < valores.length - 1) {
                sb.append(" + ");
            }
        }
        sb.append(" = ");
        sb.append(media(valores) * valores.length);
        return sb.toString();
    }
}

/**
 * SAÍDA ESPERADA:
 * === Varargs (Parâmetros Variáveis) ===
 *
 * --- Soma com Varargs ---
 * Soma(1, 2) = 3
 * Soma(1, 2, 3) = 6
 * Soma(1, 2, 3, 4, 5) = 15
 * Soma() = 0
 *
 * --- Média com Varargs ---
 * Média(10, 20) = 15.0
 * Média(10, 20, 30) = 20.0
 * Média(5, 10, 15, 20, 25) = 15.0
 *
 * --- Máximo e Mínimo ---
 * Máximo(3, 7, 2, 9, 1) = 9
 * Mínimo(3, 7, 2, 9, 1) = 1
 *
 * --- Imprimir Valores ---
 * [Numéricos:, 1, 2, 3, 4, 5]
 * [Strings:, a, b, c]
 * [Misturados:, 1, dois, 3.0]
 *
 * --- Combinação de Parâmetros ---
 * Total: 10 + 20 + 30 = 60.0
 * Média: 15.5 + 25.0 + 35.0 = 75.0
 *
 * --- Varargs com Array ---
 * Array como varargs: 15
 */
