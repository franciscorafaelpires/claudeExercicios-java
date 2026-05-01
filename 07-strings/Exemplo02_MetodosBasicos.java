/**
 * EXEMPLO 2: Métodos Básicos de String
 * =====================================
 * Os métodos mais utilizados para manipular strings.
 */
public class Exemplo02_MetodosBasicos {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 2: Métodos Básicos ===\n");

        String texto = "  Olá, Mundo!  ";

        // === toUpperCase e toLowerCase ===
        System.out.println("--- Maiúsculas/Minúsculas ---");
        System.out.println("Original: '" + texto + "'");
        System.out.println("Upper: '" + texto.toUpperCase() + "'");
        System.out.println("Lower: '" + texto.toLowerCase() + "'");

        // === trim (remove espaços das pontas) ===
        System.out.println("\n--- trim ---");
        System.out.println("Sem trim: '" + texto + "'");
        System.out.println("Com trim: '" + texto.trim() + "'");

        // === length ===
        System.out.println("\n--- length ---");
        System.out.println("Tamanho: " + "Java".length());

        // === charAt ===
        System.out.println("\n--- charAt ---");
        String palavra = "Programação";
        System.out.println("Primeiro: " + palavra.charAt(0));
        System.out.println("Quinto: " + palavra.charAt(4));

        // === indexOf (buscar posição) ===
        System.out.println("\n--- indexOf ---");
        String frase = "Java é uma linguagem de programação";
        System.out.println("'Java' está na posição: " + frase.indexOf("Java"));
        System.out.println("'é' está na posição: " + frase.indexOf("é"));
        System.out.println("'X' retorna: " + frase.indexOf("X")); // -1 se não encontrar

        // === contains ===
        System.out.println("\n--- contains ---");
        System.out.println("Contém 'linguagem': " + frase.contains("linguagem"));
        System.out.println("Contém 'Python': " + frase.contains("Python"));

        // === startsWith e endsWith ===
        System.out.println("\n.startsWith e .endsWith ---");
        String arquivo = "documento.pdf";
        System.out.println("Starts with 'doc': " + arquivo.startsWith("doc"));
        System.out.println("Ends with '.pdf': " + arquivo.endsWith(".pdf"));

        // === isEmpty ===
        System.out.println("\n--- isEmpty ---");
        String vazia = "";
        System.out.println("'' está vazia: " + vazia.isEmpty());
        System.out.println("' ' está vazia: " + " ".isEmpty()); // false (espaço não é vazio)

        // === concat ===
        System.out.println("\n--- concat ---");
        String s1 = "Olá";
        String s2 = s1.concat(" Mundo");
        System.out.println(s2);
    }
}

/*
 * RESUMO:
 * =======
 * .toUpperCase() → tudo maiúsculo
 * .toLowerCase() → tudo minúsculo
 * .trim() → remove espaços das pontas
 * .length() → número de caracteres
 * .charAt(i) → caractere na posição i
 * .indexOf("texto") → posição ou -1
 * .contains("texto") → true/false
 * .startsWith("prefixo") → true/false
 * .endsWith("sufixo") → true/false
 * .isEmpty() → true se vazia
 * .concat("texto") → concatenar
 *
 * IMPORTANTE: Todos esses métodos (exceto charAt e length)
 * RETORNAM NOVAS STRINGS, não modificam a original!
 */