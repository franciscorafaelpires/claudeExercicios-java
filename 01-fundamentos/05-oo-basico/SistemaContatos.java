/**
 * Exemplo: Sistema de Contatos - Construtores e Sobrecarga
 *
 * Conceitos ensinados:
 * - Sobrecarga de construtores (vários construtores na mesma classe)
 * - Uso do this() para chamar um construtor a partir de outro
 * - Métodos com retorno String (toString)
 * - Contadores estáticos (static) para contar instâncias
 *
 * CENÁRIO: Uma agenda de contatos onde cada contato pode ser criado
 * com diferentes quantidades de informação.
 */
public class SistemaContatos {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CONTATOS ===\n");

        // -------- USANDO DIFERENTES CONSTRUTORES --------
        System.out.println("--- Criando contatos de formas diferentes ---\n");

        // Construtor completo (nome, telefone, email)
        Contato c1 = new Contato("Ana Silva", "(11) 99999-0001", "ana@email.com");
        System.out.println(c1);

        // Construtor parcial (nome, telefone - sem email)
        Contato c2 = new Contato("Bruno Costa", "(21) 98888-0002");
        System.out.println(c2);

        // Construtor mínimo (só nome)
        Contato c3 = new Contato("Carlos Oliveira");
        System.out.println(c3);

        // Construtor padrão (sem parâmetros)
        Contato c4 = new Contato();
        System.out.println(c4);

        // -------- MODIFICANDO CONTATOS --------
        System.out.println("\n--- Atualizando contato sem dados ---");
        c4.setNome("Diana Souza");
        c4.setTelefone("(31) 97777-0004");
        c4.setEmail("diana@email.com");
        System.out.println("Atualizado: " + c4);

        // -------- COMPARANDO CONTATOS --------
        System.out.println("\n--- Comparando contatos ---");
        Contato c5 = new Contato("Ana Silva", "(11) 99999-0001", "ana@email.com");
        System.out.println("c1 e c5 são iguais? " + c1.mesmoContato(c5));
        System.out.println("c1 e c2 são iguais? " + c1.mesmoContato(c2));

        // -------- CONTADOR ESTÁTICO --------
        System.out.println("\n--- Total de contatos criados ---");
        System.out.println("Total: " + Contato.getTotalContatos() + " contatos");
    }
}

/**
 * CLASSE CONTATO
 * Demonstra sobrecarga de construtores e o uso de this().
 */
class Contato {
    // Atributos de instância
    private String nome;
    private String telefone;
    private String email;

    // Atributo estático (pertence à CLASSE, não ao objeto)
    // É compartilhado entre todas as instâncias
    private static int totalContatos = 0;

    // ===== CONSTRUTORES SOBRECARREGADOS =====

    // Construtor COMPLETO (3 parâmetros)
    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        totalContatos++;  // Incrementa o contador global
        System.out.println("[Construtor completo] Contato #" + totalContatos + " criado: " + nome);
    }

    // Construtor PARCIAL (2 parâmetros) - chama o construtor completo
    public Contato(String nome, String telefone) {
        this(nome, telefone, "não informado");  // this() chama outro construtor
        // OBS: this() DEVE ser a primeira instrução do construtor!
    }

    // Construtor MÍNIMO (1 parâmetro)
    public Contato(String nome) {
        this(nome, "não informado", "não informado");
    }

    // Construtor PADRÃO (sem parâmetros)
    public Contato() {
        this("Sem nome", "não informado", "não informado");
    }

    // ===== MÉTODOS =====

    // Verifica se dois contatos são a mesma pessoa (comparação por nome)
    public boolean mesmoContato(Contato outro) {
        return this.nome.equalsIgnoreCase(outro.nome);
    }

    // Representação textual do objeto
    public String toString() {
        return String.format("📇 %-20s | ☎ %-18s | ✉ %s", nome, telefone, email);
    }

    // ===== GETTERS e SETTERS =====
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }

    public void setNome(String nome) { this.nome = nome; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setEmail(String email) { this.email = email; }

    // Getter ESTÁTICO - acessa o atributo estático
    public static int getTotalContatos() { return totalContatos; }
}
