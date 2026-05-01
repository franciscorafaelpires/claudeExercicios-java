/**
 * Exemplo: Sistema de Notas Escolares - Encapsulamento com validações
 *
 * Conceitos ensinados:
 * - Atributos private com validação rigorosa nos setters
 * - Getters que retornam dados calculados (não apenas o atributo direto)
 * - Imutabilidade parcial (atributos que não podem ser alterados após a criação)
 *
 * CENÁRIO: Sistema que gerencia notas de alunos com regras de validação.
 */
public class SistemaNotas {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE NOTAS ESCOLARES ===\n");

        // Criando aluno
        Aluno aluno1 = new Aluno("Francisco", "2024001");
        System.out.println("Aluno: " + aluno1.getNome());
        System.out.println("Matrícula: " + aluno1.getMatricula());

        // Adicionando notas com validação
        System.out.println("\n--- Adicionando notas ---");
        aluno1.adicionarNota(8.5);
        aluno1.adicionarNota(7.0);
        aluno1.adicionarNota(9.2);
        aluno1.adicionarNota(-2.0);   // Inválida!
        aluno1.adicionarNota(11.0);   // Inválida!
        aluno1.adicionarNota(6.8);

        // Consultando resultados (getters calculados)
        System.out.println("\n--- Resultados ---");
        System.out.printf("Média: %.2f%n", aluno1.getMedia());
        System.out.printf("Maior nota: %.2f%n", aluno1.getMaiorNota());
        System.out.printf("Menor nota: %.2f%n", aluno1.getMenorNota());
        System.out.println("Situação: " + aluno1.getSituacao());
        System.out.println("Total de notas: " + aluno1.getTotalNotas());

        // Tentando alterar matrícula (imutável!)
        System.out.println("\n--- Tentando alterar matrícula ---");
        // aluno1.setMatricula("NOVA"); // NÃO EXISTE setter para matrícula!
        System.out.println("Matrícula é imutável após criação: " + aluno1.getMatricula());

        // Exibindo boletim
        System.out.println("\n--- Boletim ---");
        aluno1.exibirBoletim();
    }
}

class Aluno {
    private String nome;
    private final String matricula;  // final = não pode mudar após o construtor
    private double[] notas;
    private int totalNotas;

    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.notas = new double[20];
        this.totalNotas = 0;
    }

    // Setter com validação rigorosa
    public void setNome(String nome) {
        if (nome != null && nome.trim().length() >= 2) {
            this.nome = nome;
        } else {
            System.out.println("ERRO: Nome deve ter pelo menos 2 caracteres.");
        }
    }

    // Adicionar nota com validação (0 a 10)
    public void adicionarNota(double nota) {
        if (nota < 0 || nota > 10) {
            System.out.println("  ✘ Nota " + nota + " inválida! Deve ser entre 0 e 10.");
            return;
        }
        if (totalNotas >= 20) {
            System.out.println("  ✘ Limite de notas atingido!");
            return;
        }
        notas[totalNotas] = nota;
        totalNotas++;
        System.out.println("  ✔ Nota " + nota + " adicionada.");
    }

    // Getter CALCULADO: não retorna um atributo, mas um cálculo
    public double getMedia() {
        if (totalNotas == 0) return 0;
        double soma = 0;
        for (int i = 0; i < totalNotas; i++) soma += notas[i];
        return soma / totalNotas;
    }

    public double getMaiorNota() {
        if (totalNotas == 0) return 0;
        double maior = notas[0];
        for (int i = 1; i < totalNotas; i++) {
            if (notas[i] > maior) maior = notas[i];
        }
        return maior;
    }

    public double getMenorNota() {
        if (totalNotas == 0) return 0;
        double menor = notas[0];
        for (int i = 1; i < totalNotas; i++) {
            if (notas[i] < menor) menor = notas[i];
        }
        return menor;
    }

    public String getSituacao() {
        double media = getMedia();
        if (media >= 7.0) return "APROVADO ✅";
        if (media >= 5.0) return "RECUPERAÇÃO ⚠️";
        return "REPROVADO ❌";
    }

    // Getters simples
    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }
    public int getTotalNotas() { return totalNotas; }

    public void exibirBoletim() {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("  BOLETIM ESCOLAR");
        System.out.println("  Aluno: " + nome);
        System.out.println("  Matrícula: " + matricula);
        System.out.println("╠══════════════════════════════════╣");
        for (int i = 0; i < totalNotas; i++) {
            System.out.printf("  Nota %d: %.1f%n", (i + 1), notas[i]);
        }
        System.out.println("╠══════════════════════════════════╣");
        System.out.printf("  Média: %.2f - %s%n", getMedia(), getSituacao());
        System.out.println("╚══════════════════════════════════╝");
    }
}
