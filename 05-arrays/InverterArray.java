/**
 * Exercício: Inverter Array
 *
 * CONCEITOS APRENDIDOS:
 * - Inverter um array
 * - Usar índice simétrico
 * - Criar novo array vs inverter in-place
 * - Reverter com Collections.reverse()
 *
 * INSTRUCOES:
 * 1. Compile: javac InverterArray.java
 * 2. Execute: java InverterArray
 */

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class InverterArray {
    public static void main(String[] args) {
        System.out.println("=== Inverter Arrays ===\n");

        // ================================================
        // INVERTER ARRAY DE INTEIROS
        // ================================================
        System.out.println("--- Inteiros ---");
        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println("Antes: " + Arrays.toString(numeros));

        inverterInPlace(numeros);
        System.out.println("Depois (in-place): " + Arrays.toString(numeros));

        // ================================================
        // INVERTER SEM MODIFICAR ORIGINAL
        // ================================================
        System.out.println("\n--- Sem Modificar Original ---");
        int[] original = {1, 2, 3, 4, 5};
        int[] invertido = inverterNovoArray(original);
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Invertido: " + Arrays.toString(invertido));

        // ================================================
        // INVERTER ARRAY DE STRINGS
        // ================================================
        System.out.println("\n--- Strings ---");
        String[] nomes = {"Ana", "Bruno", "Carlos", "Diana"};
        System.out.println("Antes: " + Arrays.toString(nomes));

        inverterInPlace(nomes);
        System.out.println("Depois: " + Arrays.toString(nomes));

        // ================================================
        // USAR COLLECTIONS (para Object arrays)
        // ================================================
        System.out.println("\n--- Usando Collections.reverse() ---");
        String[] frutas = {"Maçã", "Banana", "Laranja", "Uva"};
        System.out.println("Antes: " + Arrays.toString(frutas));

        List<String> lista = Arrays.asList(frutas);
        Collections.reverse(lista);
        System.out.println("Depois: " + Arrays.toString(frutas));

        // ================================================
        // REVERTER PARCIALMENTE
        // ================================================
        System.out.println("\n--- Reverter Parcialmente ---");
        int[] parcial = {1, 2, 3, 4, 5, 6, 7, 8};
        System.out.println("Array: " + Arrays.toString(parcial));
        inverterParcial(parcial, 2, 6);
        System.out.println("Invertido posições 2 a 6: " + Arrays.toString(parcial));
    }

    public static void inverterInPlace(int[] array) {
        int esquerda = 0;
        int direita = array.length - 1;

        while (esquerda < direita) {
            int temp = array[esquerda];
            array[esquerda] = array[direita];
            array[direita] = temp;
            esquerda++;
            direita--;
        }
    }

    public static void inverterInPlace(String[] array) {
        int esquerda = 0;
        int direita = array.length - 1;

        while (esquerda < direita) {
            String temp = array[esquerda];
            array[esquerda] = array[direita];
            array[direita] = temp;
            esquerda++;
            direita--;
        }
    }

    public static int[] inverterNovoArray(int[] original) {
        int[] invertido = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            invertido[i] = original[original.length - 1 - i];
        }
        return invertido;
    }

    public static void inverterParcial(int[] array, int inicio, int fim) {
        while (inicio < fim) {
            int temp = array[inicio];
            array[inicio] = array[fim];
            array[fim] = temp;
            inicio++;
            fim--;
        }
    }
}

/**
 * SAÍDA ESPERADA:
 * === Inverter Arrays ===
 *
 * --- Inteiros ---
 * Antes: [1, 2, 3, 4, 5]
 * Depois (in-place): [5, 4, 3, 2, 1]
 *
 * --- Sem Modificar Original ---
 * Original: [1, 2, 3, 4, 5]
 * Invertido: [5, 4, 3, 2, 1]
 *
 * --- Strings ---
 * Antes: [Ana, Bruno, Carlos, Diana]
 * Depois: [Diana, Carlos, Bruno, Ana]
 *
 * --- Usando Collections.reverse() ---
 * Antes: [Maçã, Banana, Laranja, Uva]
 * Depois: [Uva, Laranja, Banana, Maçã]
 *
 * --- Reverter Parcialmente ---
 * Array: [1, 2, 3, 4, 5, 6, 7, 8]
 * Invertido posições 2 a 6: [1, 2, 7, 6, 5, 4, 3, 8]
 */
