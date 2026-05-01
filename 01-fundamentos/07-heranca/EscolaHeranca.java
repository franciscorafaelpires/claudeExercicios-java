/**
 * Exemplo: Escola - Herança com protected vs private
 *
 * Conceitos ensinados:
 * - Diferença prática entre protected e private na herança
 * - protected: subclasse PODE acessar
 * - private: subclasse NÃO PODE acessar (usa getters)
 *
 * CENÁRIO: Pessoas em uma escola (Pessoa → Aluno / Professor / Diretor).
 */
public class EscolaHeranca {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA ESCOLAR ===\n");

        AlunoEscola aluno = new AlunoEscola("Pedro", 16, "2024-A001", 8);
        ProfessorEscola prof = new ProfessorEscola("Dra. Maria", 45, "Matemática", 8500.0);
        DiretorEscola diretor = new DiretorEscola("Sr. Carlos", 55, 15000.0, 10);

        // Exibindo informações
        System.out.println("--- Pessoas na Escola ---\n");
        PessoaEscola[] pessoas = { aluno, prof, diretor };
        for (PessoaEscola p : pessoas) {
            p.apresentar();
            System.out.println();
        }

        // Ações específicas
        System.out.println("--- Ações do dia ---");
        aluno.estudar();
        aluno.fazerProva(9.5);
        prof.darAula();
        prof.corrigirProvas();
        diretor.fazerReuniao();

        // Verificando tipos
        System.out.println("\n--- Verificação de tipos ---");
        for (PessoaEscola p : pessoas) {
            System.out.print(p.getNome() + " → ");
            if (p instanceof DiretorEscola) {
                System.out.println("É Diretor (e também é Pessoa)");
            } else if (p instanceof ProfessorEscola) {
                System.out.println("É Professor (e também é Pessoa)");
            } else if (p instanceof AlunoEscola) {
                System.out.println("É Aluno (e também é Pessoa)");
            }
        }
    }
}

class PessoaEscola {
    // PROTECTED: acessível por subclasses e mesmo pacote
    protected String nome;
    protected int idade;

    // PRIVATE: NÃO acessível por subclasses (só por getters)
    private String id;

    public PessoaEscola(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.id = "P-" + (int)(Math.random() * 10000);
    }

    public void apresentar() {
        System.out.println("  Nome: " + nome);  // Acessa direto (protected na própria classe)
        System.out.println("  Idade: " + idade);
        System.out.println("  ID: " + id);       // Acessa direto (private na própria classe)
    }

    // Getters (único jeito de subclasses acessarem 'id')
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getId() { return id; }
}

class AlunoEscola extends PessoaEscola {
    private String matricula;
    private int serie;

    public AlunoEscola(String nome, int idade, String matricula, int serie) {
        super(nome, idade);
        this.matricula = matricula;
        this.serie = serie;
    }

    @Override
    public void apresentar() {
        super.apresentar();
        // this.nome → OK! É protected, subclasse pode acessar
        // this.id → ERRO! É private, precisa usar getId()
        System.out.println("  Matrícula: " + matricula);
        System.out.println("  Série: " + serie + "º ano");
        System.out.println("  Tipo: Aluno");
    }

    public void estudar() {
        // 'nome' é acessível direto (protected)
        System.out.println("  📚 " + nome + " está estudando.");
    }

    public void fazerProva(double nota) {
        System.out.printf("  📝 %s fez prova e tirou %.1f%n", nome, nota);
    }
}

class ProfessorEscola extends PessoaEscola {
    private String disciplina;
    private double salario;  // private: só Professor acessa

    public ProfessorEscola(String nome, int idade, String disciplina, double salario) {
        super(nome, idade);
        this.disciplina = disciplina;
        this.salario = salario;
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("  Disciplina: " + disciplina);
        System.out.printf("  Salário: R$ %.2f%n", salario);
        System.out.println("  Tipo: Professor");
    }

    public void darAula() {
        System.out.println("  🏫 Prof. " + nome + " está dando aula de " + disciplina + ".");
    }

    public void corrigirProvas() {
        System.out.println("  ✏️ Prof. " + nome + " está corrigindo provas.");
    }
}

class DiretorEscola extends PessoaEscola {
    private double salario;
    private int anosExperiencia;

    public DiretorEscola(String nome, int idade, double salario, int anosExperiencia) {
        super(nome, idade);
        this.salario = salario;
        this.anosExperiencia = anosExperiencia;
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.printf("  Salário: R$ %.2f%n", salario);
        System.out.println("  Experiência: " + anosExperiencia + " anos");
        System.out.println("  Tipo: Diretor");
    }

    public void fazerReuniao() {
        System.out.println("  📋 " + nome + " está em reunião de diretoria.");
    }
}
