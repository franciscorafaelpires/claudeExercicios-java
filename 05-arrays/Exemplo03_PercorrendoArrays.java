/**
 * EXEMPLO 3: Percorrendo Arrays
 * ==============================
 * Este exemplo ensina diferentes formas de iterar sobre arrays:
 * - Loop for tradicional
 * - Loop while
 * - Loop for-each (enhanced for)
 */
public class Exemplo03_PercorrendoArrays {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 3: Percorrendo Arrays ===\n");

        // Array de exemplo
        int[] numeros = {10, 20, 30, 40, 50};

        // === MÉTODO 1: Loop for tradicional ===
        System.out.println("--- Método 1: for tradicional ---");
        System.out.print("Valores: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // === MÉTODO 2: For-each (enhanced for) ===
        System.out.println("\n--- Método 2: for-each ---");
        System.out.print("Valores: ");
        for (int numero : numeros) {
            System.out.print(numero + " ");
        }
        System.out.println();

        // === MÉTODO 3: While loop ===
        System.out.println("\n--- Método 3: while loop ---");
        int contador = 0;
        while (contador < numeros.length) {
            System.out.println("Posição " + contador + ": " + numeros[contador]);
            contador++;
        }

        // === EXEMPLO PRÁTICO: Calcular média ===
        System.out.println("\n--- Exemplo prático: Calcular média ---");
        double[] notas = {8.5, 7.0, 9.2, 6.8, 8.0};
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        double media = soma / notas.length;
        System.out.println("Notas: 8.5, 7.0, 9.2, 6.8, 8.0");
        System.out.println("Média: " + media);

        // === EXEMPLO PRÁTICO: Encontrar maior valor ===
        System.out.println("\n--- Exemplo prático: Encontrar maior valor ---");
        int[] valores = {15, 8, 25, 3, 42, 12};
        int maior = valores[0]; // Assume que o primeiro é o maior

        for (int i = 1; i < valores.length; i++) {
            if (valores[i] > maior) {
                maior = valores[i];
            }
        }
        System.out.println("Maior valor: " + maior);

        // === EXEMPLO PRÁTICO: Contar elementos ===
        System.out.println("\n--- Exemplo prático: Contar elementos específicos ---");
        String[] cores = {"azul", "vermelho", "azul", "verde", "azul", "amarelo"};
        int contadorAzul = 0;

        for (String cor : cores) {
            if (cor.equals("azul")) {
                contadorAzul++;
            }
        }
        System.out.println("Quantidade de 'azul': " + contadorAzul);

        // === MODIFICANDO ELEMENTOS ===
        System.out.println("\n--- Modificando elementos durante iteração ---");
        int[] nums = {1, 2, 3, 4, 5};

        // Dobrar cada valor
        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i] * 2;
        }

        System.out.print("Valores dobrados: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}

/*
 * RESUMO DOS CONCEITOS APRENDIDOS:
 * ================================
 *
 * 1. for tradicional (索引循环)
 *    - Controle total sobre o índice
 *    - Útil quando precisa do índice
 *    - Permite modificar elementos
 *
 * 2. for-each (增强for循环)
 *    - Sintaxe mais limpa
 *    - Não expõe o índice
 *    - Não permite modificar a coleção original
 *    - Use quando não precisa do índice
 *
 * 3. while loop
 *    - Útil quando o número de iterações é desconhecido
 *    - Requer controle manual do contador
 *
 * ESCOLHA O MÉTODO CERTO:
 * =======================
 * - Precisa do índice? → for tradicional
 * - Apenas ler valores? → for-each
 * - Condição de parada complexa? → while
 */