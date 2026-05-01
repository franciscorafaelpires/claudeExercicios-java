/**
 * EXEMPLO 2: Diferentes Tipos de Arrays
 * =====================================
 * Java permite criar arrays de qualquer tipo de dados.
 * Este exemplo mostra arrays com tipos primitivos e objetos.
 */
public class Exemplo02_TiposDeArrays {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 2: Diferentes Tipos de Arrays ===\n");

        // === ARRAY DE INTEIROS ===
        System.out.println("--- Array de int ---");
        int[] notas = {85, 90, 78, 92, 88};
        System.out.println("Nota do aluno 1: " + notas[0]);
        System.out.println("Nota do aluno 3: " + notas[2]);

        // === ARRAY DE DOUBLE ===
        System.out.println("\n--- Array de double ---");
        double[] temperaturas = {22.5, 23.1, 21.8, 24.0, 20.5};
        System.out.println("Temperatura média: " + temperaturas[0]);

        // === ARRAY DE BOOLEAN ===
        System.out.println("\n--- Array de boolean ---");
        boolean[] presencas = {true, true, false, true, true};
        System.out.println("Aluno presente na aula 1: " + presencas[0]);
        System.out.println("Aluno presente na aula 3: " + presencas[2]);

        // === ARRAY DE CHAR ===
        System.out.println("\n--- Array de char ---");
        char[] vogais = {'a', 'e', 'i', 'o', 'u'};
        System.out.println("Terceira vogal: " + vogais[2]);

        // === ARRAY DE STRING ===
        System.out.println("\n--- Array de String ---");
        String[] diasSemana = {"Domingo", "Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado"};
        System.out.println("Primeiro dia: " + diasSemana[0]);
        System.out.println("Quinto dia: " + diasSemana[4]);

        // === ARRAY DE OBJETOS (Pessoa) ===
        System.out.println("\n--- Array de Objetos ---");
        // Observe: cada posição do array pode ser null inicialmente
        Pessoa[] pessoas = new Pessoa[3];

        // Criando objetos e atribuindo ao array
        pessoas[0] = new Pessoa("Ana", 25);
        pessoas[1] = new Pessoa("Bruno", 30);
        pessoas[2] = new Pessoa("Carla", 22);

        // Acessando métodos dos objetos
        System.out.println("Nome: " + pessoas[0].getNome());
        System.out.println("Idade: " + pessoas[1].getIdade());

        // === ARRAY DE STRINGS (nomes de arquivos) ===
        System.out.println("\n--- Array de nomes de arquivos ---");
        String[] arquivos = {"foto.jpg", "documento.pdf", "video.mp4", "musica.mp3"};
        for (String arquivo : arquivos) {
            System.out.println("Arquivo: " + arquivo);
        }

        // === COMPARANDO ARRAYS DIFERENTES ===
        System.out.println("\n--- Comparando tipos ---");
        System.out.println("int[] pode armazenar: apenas inteiros");
        System.out.println("double[] pode armazenar: números decimais");
        System.out.println("String[] pode armazenar: textos (objetos)");
        System.out.println("Pessoa[] pode armazenar: objetos Pessoa");
    }
}

// Classe auxiliar para o exemplo de array de objetos
class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}

/*
 * RESUMO DOS CONCEITOS APRENDIDOS:
 * ================================
 *
 * Tipos primitivos (usam minúsculas):
 * - int[]    → inteiros (0, 1, -5, 1000)
 * - double[] → decimais (3.14, -2.5)
 * - boolean[] → true/false
 * - char[]   → caracteres ('a', 'A', '@')
 *
 * Tipos de objeto (começam com maiúscula):
 * - String[] → textos
 * - Pessoa[] → objetos personalizados
 *
 * DIFERENÇA IMPORTANTE:
 * - Arrays de primitivos armazenam VALORES diretamente
 * - Arrays de objetos armazenam REFERÊNCIAS (endereços de memória)
 */