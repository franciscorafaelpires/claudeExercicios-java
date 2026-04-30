/**
 * Exercício: Parâmetros e Retornos de Métodos
 *
 * CONCEITOS APRENDIDOS:
 * - Passagem por valor vs referência
 * - Como返回值 pode mudar o fluxo
 * - Múltiplos返回值 com objetos
 * - Métodos que retornam boolean
 *
 * PASSAGEM POR VALOR:
 * - Tipos primitivos são copiados
 * - Alterar o parâmetro não afeta a variável original
 *
 * PASSAGEM POR REFERÊNCIA:
 * - Objetos passam a referência (endereço)
 * - Alterar o objeto AFETA a variável original
 *
 * INSTRUCOES:
 * 1. Compile: javac ParametrosRetornos.java
 * 2. Execute: java ParametrosRetornos
 */

public class ParametrosRetornos {
    public static void main(String[] args) {
        System.out.println("=== Parâmetros e Retornos ===\n");

        // ================================================
        // PASSAGEM POR VALOR (primitivos)
        // ================================================
        System.out.println("--- Passagem por Valor ---");
        int numero = 10;
        System.out.println("Antes: numero = " + numero);
        modificarPrimitivo(numero);
        System.out.println("Depois: numero = " + numero);

        // ================================================
        // PASSAGEM POR REFERÊNCIA (objetos)
        // ================================================
        System.out.println("\n--- Passagem por Referência ---");
        int[] array = {1, 2, 3};
        System.out.println("Antes: array[0] = " + array[0]);
        modificarArray(array);
        System.out.println("Depois: array[0] = " + array[0]);

        // ================================================
        // RETORNO MÚLTIPLO VIA OBJETO
        // ================================================
        System.out.println("\n--- Retorno Múltiplo ---");
        Resultado stats = calcularEstatisticas(new int[]{10, 20, 30, 40, 50});
        System.out.println("Média: " + stats.media);
        System.out.println("Maior: " + stats.maior);
        System.out.println("Menor: " + stats.menor);

        // ================================================
        // RETORNO BOOLEAN
        // ================================================
        System.out.println("\n--- Retorno Boolean ---");
        System.out.println("É válido? " + validarIdade(18));
        System.out.println("É válido? " + validarIdade(15));

        // ================================================
        // RETORNO COM ARRAY
        // ================================================
        System.out.println("\n--- Retorno com Array ---");
        int[] pares = gerarPares(5);
        System.out.print("Primeiros 5 pares: ");
        for (int p : pares) {
            System.out.print(p + " ");
        }
        System.out.println();

        // ================================================
        // ENCONTRAR E SUBSTITUIR
        // ================================================
        System.out.println("\n--- Encontrar e Substituir ---");
        String resultado = encontrarESubstituir("Olá Java!", "Java", "Mundo");
        System.out.println("Resultado: " + resultado);
    }

    // ================================================
    // PASSAGEM POR VALOR
    // ================================================
    public static void modificarPrimitivo(int x) {
        x = 999;
        System.out.println("  Dentro do método: x = " + x);
    }

    // ================================================
    // PASSAGEM POR REFERÊNCIA
    // ================================================
    public static void modificarArray(int[] arr) {
        arr[0] = 999;
        System.out.println("  Dentro do método: arr[0] = " + arr[0]);
    }

    // ================================================
    // RETORNO MÚLTIPLO VIA CLASSE
    // ================================================
    public static Resultado calcularEstatisticas(int[] numeros) {
        int maior = numeros[0];
        int menor = numeros[0];
        int soma = 0;

        for (int num : numeros) {
            soma += num;
            if (num > maior) maior = num;
            if (num < menor) menor = num;
        }

        Resultado res = new Resultado();
        res.media = (double) soma / numeros.length;
        res.maior = maior;
        res.menor = menor;
        return res;
    }

    // ================================================
    // RETORNO BOOLEAN
    // ================================================
    public static boolean validarIdade(int idade) {
        return idade >= 18;
    }

    public static boolean ehEmailValido(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    // ================================================
    // RETORNO COM ARRAY
    // ================================================
    public static int[] gerarPares(int quantidade) {
        int[] pares = new int[quantidade];
        for (int i = 0; i < quantidade; i++) {
            pares[i] = (i + 1) * 2;
        }
        return pares;
    }

    // ================================================
    // ENCONTRAR E SUBSTITUIR
    // ================================================
    public static String encontrarESubstituir(String texto, String buscar, String替换) {
        if (texto.contains(buscar)) {
            return texto.replace(buscar,替换);
        }
        return texto;
    }
}

// ================================================
// CLASSE PARA RETORNO MÚLTIPLO
// ================================================
class Resultado {
    double media;
    int maior;
    int menor;
}

/**
 * SAÍDA ESPERADA:
 * === Parâmetros e Retornos ===
 *
 * --- Passagem por Valor ---
 * Antes: numero = 10
 *   Dentro do método: x = 999
 * Depois: numero = 10
 *
 * --- Passagem por Referência ---
 * Antes: array[0] = 1
 *   Dentro do método: arr[0] = 999
 * Depois: array[0] = 999
 *
 * --- Retorno Múltiplo ---
 * Média: 30.0
 * Maior: 50
 * Menor: 10
 *
 * --- Retorno Boolean ---
 * É válido? true
 * É válido? false
 *
 * --- Retorno com Array ---
 * Primeiros 5 pares: 2 4 6 8 10
 *
 * --- Encontrar e Substituir ---
 * Resultado: Olá Mundo!
 */
