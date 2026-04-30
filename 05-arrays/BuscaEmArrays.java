/**
 * Exercício: Busca em Arrays
 *
 * CONCEITOS APRENDIDOS:
 * - Busca linear em arrays
 * - Arrays.sort() + binarySearch()
 * - Verificar se elemento existe
 * - Encontrar todas as ocorrências
 *
 * INSTRUCOES:
 * 1. Compile: javac BuscaEmArrays.java
 * 2. Execute: java BuscaEmArrays
 */

import java.util.Arrays;

public class BuscaEmArrays {
    public static void main(String[] args) {
        int[] numeros = {25, 12, 3, 87, 45, 92, 17, 54, 8, 33};
        String[] nomes = {"Ana", "Bruno", "Carlos", "Diana", "Eduardo"};

        System.out.println("=== Busca em Arrays ===\n");

        // ================================================
        // BUSCA LINEAR
        // ================================================
        System.out.println("--- Busca Linear ---");
        System.out.println("Array: " + Arrays.toString(numeros));

        System.out.println("Buscar 87: " + buscarLinear(numeros, 87));
        System.out.println("Buscar 50: " + buscarLinear(numeros, 50));

        // ================================================
        // BUSCA EM ARRAY ORDENADO
        // ================================================
        System.out.println("\n--- Busca Binária (requer ordenação) ---");
        int[] ordenado = {3, 8, 12, 17, 25, 33, 45, 54, 87, 92};
        System.out.println("Array: " + Arrays.toString(ordenado));

        // Importante: deve ordenar ANTES de buscar
        Arrays.sort(numeros);
        System.out.println("Array ordenado: " + Arrays.toString(numeros));

        int resultado = Arrays.binarySearch(numeros, 87);
        System.out.println("Binary search por 87: posição " + resultado);

        resultado = Arrays.binarySearch(numeros, 50);
        System.out.println("Binary search por 50: posição " + resultado);

        // ================================================
        // VERIFICAR SE EXISTE
        // ================================================
        System.out.println("\n--- Verificar Existência ---");
        System.out.println("Contém 87? " + contem(numeros, 87));
        System.out.println("Contém 50? " + contem(numeros, 50));

        // ================================================
        // BUSCA EM STRINGS
        // ================================================
        System.out.println("\n--- Busca em Strings ---");
        System.out.println("Nomes: " + Arrays.toString(nomes));

        int pos = Arrays.binarySearch(nomes, "Carlos");
        System.out.println("'Carlos' está na posição: " + pos);

        int posNome = buscarLinear(nomes, "Diana");
        System.out.println("'Diana' (linear) está na posição: " + posNome);

        // ================================================
        // ENCONTRAR ÚLTIMA OCORRÊNCIA
        // ================================================
        System.out.println("\n--- Última Ocorrência ---");
        int[] comDuplicados = {5, 3, 8, 5, 2, 5, 9, 5, 1};
        System.out.println("Array: " + Arrays.toString(comDuplicados));
        System.out.println("Última posição do 5: " + ultimaOcorrencia(comDuplicados, 5));
        System.out.println("Primeira posição do 5: " + primeiraOcorrencia(comDuplicados, 5));
    }

    public static int buscarLinear(int[] array, int valor) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == valor) {
                return i;
            }
        }
        return -1;
    }

    public static int buscarLinear(String[] array, String valor) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].equals(valor)) {
                return i;
            }
        }
        return -1;
    }

    public static boolean contem(int[] array, int valor) {
        return buscarLinear(array, valor) != -1;
    }

    public static int primeiraOcorrencia(int[] array, int valor) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == valor) {
                return i;
            }
        }
        return -1;
    }

    public static int ultimaOcorrencia(int[] array, int valor) {
        for (int i = array.length - 1; i >= 0; i--) {
            if (array[i] == valor) {
                return i;
            }
        }
        return -1;
    }
}

/**
 * SAÍDA ESPERADA:
 * === Busca em Arrays ===
 *
 * --- Busca Linear ---
 * Array: [25, 12, 3, 87, 45, 92, 17, 54, 8, 33]
 * Buscar 87: 3
 * Buscar 50: -1
 *
 * --- Busca Binária (requer ordenação) ---
 * Array: [3, 8, 12, 17, 25, 33, 45, 54, 87, 92]
 * Binary search por 87: 8
 * Binary search por 50: -9
 *
 * --- Verificar Existência ---
 * Contém 87? true
 * Contém 50? false
 *
 * --- Busca em Strings ---
 * Nomes: [Ana, Bruno, Carlos, Diana, Eduardo]
 * 'Carlos' está na posição: 2
 * 'Diana' (linear) está na posição: 3
 *
 * --- Última Ocorrência ---
 * Array: [5, 3, 8, 5, 2, 5, 9, 5, 1]
 * Última posição do 5: 7
 * Primeira posição do 5: 0
 */
