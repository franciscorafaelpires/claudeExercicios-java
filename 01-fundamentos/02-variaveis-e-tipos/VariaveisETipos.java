/**
 * Variáveis e Tipos de Dados em Java
 *
 * Conceitos ensinados:
 * - Tipos primitivos (int, double, char, boolean)
 * - Tipo String (referência)
 * - Inferência de tipo com var (Java 10+)
 * - Constantes com final
 */
public class VariaveisETipos {
    public static void main(String[] args) {
        // ========== NÚMEROS INTEIROS ==========
        int idade = 25;
        long populacaoBrasil = 213000000L;  // Sufixo L para long
        short ano = 2024;
        byte idadeMinima = 18;

        System.out.println("=== Números Inteiros ===");
        System.out.println("Idade: " + idade);
        System.out.println("População: " + populacaoBrasil);
        System.out.println("Ano: " + ano);
        System.out.println("Idade mínima: " + idadeMinima);

        // ========== NÚMEROS DECIMAIS ==========
        double altura = 1.75;
        float peso = 70.5f;         // Sufixo f para float
        double pi = 3.141592653589793;

        System.out.println("\n=== Números Decimais ===");
        System.out.println("Altura: " + altura + " m");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("PI: " + pi);

        // ========== CARACTERES ==========
        char inicial = 'J';
        char simbolo = '#';
        char emoji = '❤';      // Unicode para coração

        System.out.println("\n=== Caracteres ===");
        System.out.println("Inicial: " + inicial);
        System.out.println("Símbolo: " + simbolo);
        System.out.println("Emoji (código Unicode): " + emoji);

        // ========== BOOLEAN ==========
        boolean ehMaiorDeIdade = true;
        boolean temCarteiraMotorista = false;

        System.out.println("\n=== Boolean ===");
        System.out.println("É maior de idade: " + ehMaiorDeIdade);
        System.out.println("Tem carteira: " + temCarteiraMotorista);

        // ========== STRING ==========
        String nome = "João Silva";
        String cidade = "São Paulo";

        System.out.println("\n=== String (Texto) ===");
        System.out.println("Nome: " + nome);
        System.out.println("Cidade: " + cidade);

        // ========== INFERÊNCIA DE TIPO (var) ==========
        System.out.println("\n=== Inferência de Tipo (var) ===");
        var contador = 0;           // Java infere int
        var preco = 19.99;         // Java infere double
        var saudacao = "Olá!";     // Java infere String

        System.out.println("Contador: " + contador + " (tipo: int)");
        System.out.println("Preço: " + preco + " (tipo: double)");
        System.out.println("Saudação: " + saudacao + " (tipo: String)");

        // ========== CONSTANTES ==========
        final double TAXA_JUROS = 0.05;  // Não pode mudar o valor
        final int QUANTIDADE_MAXIMA = 100;

        System.out.println("\n=== Constantes (final) ===");
        System.out.println("Taxa de juros: " + (TAXA_JUROS * 100) + "%");
        System.out.println("Quantidade máxima: " + QUANTIDADE_MAXIMA);

        // ========== CONVERSÃO DE TIPOS ==========
        System.out.println("\n=== Conversão de Tipos ===");

        // Casting (conversão explícita)
        double temperatura = 37.5;
        int tempInteiro = (int) temperatura;  // Perde a parte decimal
        System.out.println("37.5 convertido para int: " + tempInteiro);

        // Conversão implícita (int para double)
        int numeroInteiro = 10;
        double numeroDecimal = numeroInteiro;  // Automático
        System.out.println("int 10 convertido para double: " + numeroDecimal);
    }
}
