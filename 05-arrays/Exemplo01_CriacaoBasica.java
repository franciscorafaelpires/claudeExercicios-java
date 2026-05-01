/**
 * EXEMPLO 1: Criação Básica de Arrays
 * =====================================
 * Este exemplo ensina os conceitos fundamentais de arrays:
 * - Declaração do array
 * - Instanciação (criação do array)
 * - Atribuição de valores
 * - Acesso aos elementos pelo índice
 */
public class Exemplo01_CriacaoBasica {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 1: Criação Básica de Arrays ===\n");

        // FORMA 1: Declaração e instância分开
        // Primeiro declaramos o array, depois criamos ele
        int[] numeros;
        numeros = new int[5]; // Cria array com 5 posições

        // FORMA 2: Declaração e instância juntos (mais comum)
        int[] idades = new int[4];

        // FORMA 3: Inicialização direta com valores
        double[] precos = {19.99, 29.99, 9.99, 49.99};

        // FORMA 4: Criando array de String
        String[] nomes = new String[3];

        // === ATRIBUINDO VALORES ===
        System.out.println("--- Atribuindo valores ---");
        numeros[0] = 10;  // Primeiro elemento (índice 0)
        numeros[1] = 20;  // Segundo elemento (índice 1)
        numeros[2] = 30;  // Terceiro elemento (índice 2)
        numeros[3] = 40;
        numeros[4] = 50;

        nomes[0] = "Maria";
        nomes[1] = "João";
        nomes[2] = "Pedro";

        // === ACESSANDO ELEMENTOS ===
        System.out.println("\n--- Acessando elementos pelo índice ---");
        System.out.println("numeros[0] = " + numeros[0]);
        System.out.println("numeros[2] = " + numeros[2]);
        System.out.println("nomes[1] = " + nomes[1]);

        // === PROPRIEDADE LENGTH ===
        System.out.println("\n--- Tamanho do array ---");
        System.out.println("Tamanho de numeros: " + numeros.length);
        System.out.println("Tamanho de nomes: " + nomes.length);
        System.out.println("Tamanho de precos: " + precos.length);

        // === ACESSANDO TODOS OS ELEMENTOS COM LOOP ===
        System.out.println("\n--- Todos os números ---");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("numeros[" + i + "] = " + numeros[i]);
        }

        // === VALORES PADRÃO ===
        System.out.println("\n--- Valores padrão (antes de atribuir) ---");
        int[] novoArray = new int[3];
        System.out.println("novoArray[0] sem atribuir = " + novoArray[0]); // Imprime 0
        System.out.println("novoArray[1] sem atribuir = " + novoArray[1]); // Imprime 0
    }
}

/*
 * RESUMO DOS CONCEITOS APRENDIDOS:
 * ================================
 *
 * 1. Declaração: tipo[] nome = new tipo[tamanho]
 *    - tipo: int, double, String, etc.
 *    - [] indica que é um array
 *    - new cria o espaço na memória
 *
 * 2. Índice: começa em 0, não em 1
 *    - Primeiro elemento: array[0]
 *    - Segundo elemento: array[1]
 *    - Último elemento: array[array.length - 1]
 *
 * 3. Length: propriedade que retorna o tamanho do array
 *    - Use sempre .length, nunca hardcode o tamanho
 *
 * 4. Valores padrão:
 *    - int, short, byte, long: 0
 *    - float, double: 0.0
 *    - boolean: false
 *    - Objetos (String, etc): null
 */