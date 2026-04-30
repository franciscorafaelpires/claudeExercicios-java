/**
 * Exercício: Min, Max e Média em Arrays
 *
 * CONCEITOS APRENDIDOS:
 * - Encontrar menor e maior elemento
 * - Calcular média e mediana
 * - Usar Integer.MAX_VALUE e MIN_VALUE
 * - Evitar divisão por zero
 *
 * INSTRUCOES:
 * 1. Compile: javac MinMaxMedia.java
 * 2. Execute: java MinMaxMedia
 */

import java.util.Arrays;

public class MinMaxMedia {
    public static void main(String[] args) {
        int[] numeros = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("=== Min, Max e Média ===\n");
        System.out.println("Array: " + Arrays.toString(numeros));

        // ================================================
        // ENCONTRAR MÍNIMO
        // ================================================
        System.out.println("\n--- Mínimo ---");
        System.out.println("Menor elemento: " + encontrarMinimo(numeros));
        System.out.println("Posição do menor: " + encontrarPosicaoMinimo(numeros));

        // ================================================
        // ENCONTRAR MÁXIMO
        // ================================================
        System.out.println("\n--- Máximo ---");
        System.out.println("Maior elemento: " + encontrarMaximo(numeros));
        System.out.println("Posição do maior: " + encontrarPosicaoMaximo(numeros));

        // ================================================
        // CALCULAR MÉDIA
        // ================================================
        System.out.println("\n--- Média ---");
        System.out.printf("Média: %.2f%n", calcularMedia(numeros));

        // ================================================
        // MEDIANA
        // ================================================
        System.out.println("\n--- Mediana ---");
        System.out.println("Mediana: " + calcularMediana(numeros));

        // ================================================
        // ARRAY VAZIO E EDGE CASES
        // ================================================
        System.out.println("\n--- Casos Especiais ---");
        int[] vazio = {};
        int[] umElemento = {42};

        System.out.println("Array vazio - Min: " + encontrarMinimo(vazio));
        System.out.println("Array vazio - Max: " + encontrarMaximo(vazio));
        System.out.println("Um elemento - Min: " + encontrarMinimo(umElemento));
        System.out.println("Um elemento - Max: " + encontrarMaximo(umElemento));

        // ================================================
        // DOUBLE COM PRECISÃO
        // ================================================
        System.out.println("\n--- Números Decimais ---");
        double[] decimais = {10.5, 20.3, 15.7, 30.2, 25.0};
        System.out.println("Array: " + Arrays.toString(decimais));
        System.out.printf("Média: %.2f%n", calcularMediaDouble(decimais));
    }

    public static int encontrarMinimo(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array não pode ser vazio");
        }

        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }

    public static int encontrarMaximo(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array não pode ser vazio");
        }

        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    public static int encontrarPosicaoMinimo(int[] array) {
        if (array == null || array.length == 0) {
            return -1;
        }

        int posMin = 0;
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
                posMin = i;
            }
        }
        return posMin;
    }

    public static int encontrarPosicaoMaximo(int[] array) {
        if (array == null || array.length == 0) {
            return -1;
        }

        int posMax = 0;
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
                posMax = i;
            }
        }
        return posMax;
    }

    public static double calcularMedia(int[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }

        long soma = 0;
        for (int num : array) {
            soma += num;
        }
        return (double) soma / array.length;
    }

    public static double calcularMediaDouble(double[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }

        double soma = 0;
        for (double num : array) {
            soma += num;
        }
        return soma / array.length;
    }

    public static double calcularMediana(int[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }

        int[] sorted = array.clone();
        Arrays.sort(sorted);

        int n = sorted.length;
        if (n % 2 == 0) {
            return (sorted[n / 2 - 1] + sorted[n / 2]) / 2.0;
        } else {
            return sorted[n / 2];
        }
    }
}

/**
 * SAÍDA ESPERADA:
 * === Min, Max e Média ===
 *
 * Array: [64, 34, 25, 12, 22, 11, 90]
 *
 * --- Mínimo ---
 * Menor elemento: 11
 * Posição do menor: 5
 *
 * --- Máximo ---
 * Maior elemento: 90
 * Posição do maior: 6
 *
 * --- Média ---
 * Média: 36.86
 *
 * --- Mediana ---
 * Mediana: 25.0
 *
 * --- Casos Especiais ---
 * Array vazio - Min: Exception
 * Array vazio - Max: Exception
 * Um elemento - Min: 42
 * Um elemento - Max: 42
 *
 * --- Números Decimais ---
 * Array: [10.5, 20.3, 15.7, 30.2, 25.0]
 * Média: 20.34
 */
