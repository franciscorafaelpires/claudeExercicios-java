package poo.basico;

/**
 * EXEMPLO 4: Sistema de Escola - Relacionamento entre Classes
 * 
 * Este exemplo demonstra:
 * - Composição (um objeto contém outro)
 * - Agregação (um objeto usa outro)
 * - Cardinalidade (1 para muitos, muitos para muitos)
 */
public class EscolaExemplo {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Escola ===\n");

        // Criando alunos
        Aluno aluno1 = new Aluno("João Silva", 18, 8.5);
        Aluno aluno2 = new Aluno("Maria Santos", 17, 9.2);
        Aluno aluno3 = new Aluno("Pedro Oliveira", 19, 7.8);

        // Criando professores
        Professor prof1 = new Professor("Carlos Souza", "Matemática", 5000.0);
        Professor prof2 = new Professor("Ana Lima", "Português", 4500.0);

        // Criando disciplinas
        Disciplina disciplina1 = new Disciplina("Matemática Avançada", 60);
        Disciplina disciplina2 = new Disciplina("Literatura Brasileira", 45);

        // Matriculando alunos em disciplinas
        disciplina1.matricularAluno(aluno1);
        disciplina1.matricularAluno(aluno2);
        disciplina2.matricularAluno(aluno2);
        disciplina2.matricularAluno(aluno3);

        // Atribuindo professores às disciplinas
        disciplina1.setProfessor(prof1);
        disciplina2.setProfessor(prof2);

        // Exibindo informações
        System.out.println("--- Disciplina 1 ---");
        disciplina1.exibirInfo();

        System.out.println("\n--- Disciplina 2 ---");
        disciplina2.exibirInfo();

        // Criando turma
        System.out.println("\n--- Criando Turma ---");
        Turma turma = new Turma("3º Ano A", 2024);
        turma.adicionarAluno(aluno1);
        turma.adicionarAluno(aluno2);
        turma.adicionarAluno(aluno3);

        turma.listarAlunos();
        System.out.println("Média da turma: " + turma.calcularMediaGeral());
    }
}

// ===============================
// CLASSE: Aluno
// ===============================
class Aluno {
    private String nome;
    private int idade;
    private double media;

    public Aluno(String nome, int idade, double media) {
        this.nome = nome;
        this.idade = idade;
        this.media = media;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }

    public boolean isAprovado() {
        return media >= 7.0;
    }

    public void exibirSituacao() {
        System.out.println(nome + " - Média: " + media + 
                          " - " + (isAprovado() ? "APROVADO" : "REPROVADO"));
    }
}

// ===============================
// CLASSE: Professor
// ===============================
class Professor {
    private String nome;
    private String materia;
    private double salario;

    public Professor(String nome, String materia, double salario) {
        this.nome = nome;
        this.materia = materia;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public String getMateria() {
        return materia;
    }

    public double getSalario() {
        return salario;
    }

    public void darAumento(double percentual) {
        salario += salario * percentual / 100;
        System.out.println("Salário de " + nome + " aumentou para R$ " + salario);
    }

    public void exibirInfo() {
        System.out.println("Professor: " + nome);
        System.out.println("Matéria: " + materia);
        System.out.println("Salário: R$ " + salario);
    }
}

// ===============================
// CLASSE: Disciplina
// ===============================
class Disciplina {
    private String nome;
    private int cargaHoraria;
    private Professor professor;
    private Aluno[] alunosMatriculados;
    private int quantidadeAlunos;

    public Disciplina(String nome, int cargaHoraria) {
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.alunosMatriculados = new Aluno[50];
        this.quantidadeAlunos = 0;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public boolean matricularAluno(Aluno aluno) {
        if (quantidadeAlunos < alunosMatriculados.length) {
            alunosMatriculados[quantidadeAlunos] = aluno;
            quantidadeAlunos++;
            System.out.println(aluno.getNome() + " matriculado em " + nome);
            return true;
        }
        return false;
    }

    public void exibirInfo() {
        System.out.println("Disciplina: " + nome);
        System.out.println("Carga Horária: " + cargaHoraria + " horas");
        if (professor != null) {
            System.out.println("Professor: " + professor.getNome());
        }
        System.out.println("Alunos matriculados: " + quantidadeAlunos);
    }

    public void listarAlunos() {
        System.out.println("\n=== Alunos de " + nome + " ===");
        for (int i = 0; i < quantidadeAlunos; i++) {
            alunosMatriculados[i].exibirSituacao();
        }
    }
}

// ===============================
// CLASSE: Turma
// ===============================
class Turma {
    private String nome;
    private int ano;
    private Aluno[] alunos;
    private int quantidadeAlunos;

    public Turma(String nome, int ano) {
        this.nome = nome;
        this.ano = ano;
        this.alunos = new Aluno[40];
        this.quantidadeAlunos = 0;
    }

    public boolean adicionarAluno(Aluno aluno) {
        if (quantidadeAlunos < alunos.length) {
            alunos[quantidadeAlunos] = aluno;
            quantidadeAlunos++;
            return true;
        }
        return false;
    }

    public void listarAlunos() {
        System.out.println("\n=== Turma: " + nome + " (" + ano + ") ===");
        for (int i = 0; i < quantidadeAlunos; i++) {
            System.out.println((i + 1) + ". " + alunos[i].getNome() + 
                             " - Média: " + alunos[i].getMedia());
        }
    }

    public double calcularMediaGeral() {
        double soma = 0;
        for (int i = 0; i < quantidadeAlunos; i++) {
            soma += alunos[i].getMedia();
        }
        return soma / quantidadeAlunos;
    }

    public int getQuantidadeAlunos() {
        return quantidadeAlunos;
    }
}
