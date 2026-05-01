/**
 * EXEMPLO 1: Criação de Strings
 * ==============================
 * Java oferece várias formas de criar strings.
 * Este exemplo mostra as principais.
 */
public class Exemplo01_CriacaoString {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 1: Criação de Strings ===\n");

        // === FORMA 1: Literal (mais comum) ===
        String nome = "Maria";
        System.out.println("Forma literal: " + nome);

        // === FORMA 2: Usando construtor ===
        String sobrenome = new String("Silva");
        System.out.println("Com construtor: " + sobrenome);

        // === FORMA 3: A partir de array de chars ===
        char[] letras = {'H', 'e', 'l', 'l', 'o'};
        String palavra = new String(letras);
        System.out.println("De char array: " + palavra);

        // === FORMA 4: String vazia ===
        String vazia = "";
        System.out.println("String vazia: '" + vazia + "'");

        // === FORMA 5: De parte de array ===
        char[] alfabeto = {'A', 'B', 'C', 'D', 'E'};
        String parte = new String(alfabeto, 1, 3); // Começa no índice 1, pega 3 chars
        System.out.println("Parte do array (1,3): " + parte); // "BCD"

        // === STRINGS ESPECIAIS ===
        String comEspacos = "  Texto com espaços  ";
        System.out.println("Com espaços: '" + comEspacos + "'");

        // === CARACTERES DE ESCAPE ===
        System.out.println("\n--- Caracteres de escape ---");
        System.out.println("Aspas duplas: \"texto\"");
        System.out.println("Tab: texto1\ttexto2");
        System.out.println("Nova linha: linha1\nlinha2");
        System.out.println("Barra: C:\\pasta\\arquivo");
        System.out.println("Aspas simples: \'a\'");

        // === LENGTH ===
        System.out.println("\n--- Length ---");
        String exemplo = "Java";
        System.out.println("'Java' tem " + exemplo.length() + " caracteres");

        // === ACESSAR CARACTERES ===
        System.out.println("\n--- Acessar caracteres ---");
        String texto = "Programação";
        System.out.println("Primeiro char: " + texto.charAt(0)); // P
        System.out.println("Último char: " + texto.charAt(texto.length() - 1)); // o
        System.out.println("Char na posição 5: " + texto.charAt(5)); // m
    }
}

/*
 * RESUMO:
 * =======
 * - String literal: String s = "texto";
 * - Construtor: String s = new String("texto");
 * - De char[]: String s = new String(charArray);
 * - .length() → número de caracteres
 * - .charAt(i) → caractere na posição i
 * - Strings são indexes a partir de 0
 */