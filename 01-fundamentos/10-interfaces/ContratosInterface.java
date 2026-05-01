/**
 * Exemplo: Contrato de Interface - Conceito Fundamental
 *
 * Conceitos ensinados:
 * - O que é uma interface (contrato)
 * - implements: a classe "assina" o contrato
 * - Uma classe pode implementar VÁRIAS interfaces
 * - Interface como tipo (polimorfismo)
 *
 * CENÁRIO: Diferentes objetos que podem ser impressos, salvos ou comparados.
 */
public class ContratosInterface {
    public static void main(String[] args) {
        System.out.println("=== INTERFACES - CONTRATOS ===\n");

        // Criando objetos que implementam a interface Imprimivel
        Relatorio relatorio = new Relatorio("Vendas Q1", "Vendas totais: R$ 150.000");
        NotaFiscal nota = new NotaFiscal(12345, "Maria", 299.90);
        Curriculo cv = new Curriculo("João Silva", "Java, Python, SQL");

        // Todos podem ser impressos (todos implementam Imprimivel)
        System.out.println("--- Imprimindo documentos ---\n");
        Imprimivel[] documentos = { relatorio, nota, cv };
        for (Imprimivel doc : documentos) {
            doc.imprimir();
            System.out.println();
        }

        // Nota Fiscal também é Salvavel
        System.out.println("--- Salvando ---");
        Salvavel[] salvaveis = { nota, relatorio };  // Ambos implementam Salvavel
        for (Salvavel s : salvaveis) {
            s.salvar("disco");
        }

        // Currículo implementa DUAS interfaces: Imprimivel e Enviavel
        System.out.println("\n--- Enviando currículo ---");
        cv.enviar("empresa@email.com");

        // Verificando interfaces com instanceof
        System.out.println("\n--- Verificando interfaces ---");
        System.out.println("Relatório é Imprimivel? " + (relatorio instanceof Imprimivel));
        System.out.println("Relatório é Salvavel? " + (relatorio instanceof Salvavel));
        System.out.println("CV é Enviavel? " + (cv instanceof Enviavel));
        System.out.println("Nota é Enviavel? " + (nota instanceof Enviavel));
    }
}

// ===== INTERFACES (CONTRATOS) =====

/**
 * Interface = Contrato
 * Qualquer classe que "implements Imprimivel" DEVE ter o método imprimir().
 * A interface não diz COMO imprimir, só que DEVE ser possível imprimir.
 */
interface Imprimivel {
    void imprimir();  // Sem corpo! Quem implementa decide o "como".
}

interface Salvavel {
    void salvar(String destino);
}

interface Enviavel {
    void enviar(String destinatario);
}

// ===== CLASSES QUE IMPLEMENTAM =====

// Relatório: implementa Imprimivel + Salvavel
class Relatorio implements Imprimivel, Salvavel {
    private String titulo;
    private String conteudo;

    public Relatorio(String titulo, String conteudo) {
        this.titulo = titulo;
        this.conteudo = conteudo;
    }

    @Override
    public void imprimir() {
        System.out.println("  🖨️ [RELATÓRIO]");
        System.out.println("  Título: " + titulo);
        System.out.println("  Conteúdo: " + conteudo);
    }

    @Override
    public void salvar(String destino) {
        System.out.println("  💾 Relatório \"" + titulo + "\" salvo em " + destino);
    }
}

// Nota Fiscal: implementa Imprimivel + Salvavel
class NotaFiscal implements Imprimivel, Salvavel {
    private int numero;
    private String cliente;
    private double valor;

    public NotaFiscal(int numero, String cliente, double valor) {
        this.numero = numero;
        this.cliente = cliente;
        this.valor = valor;
    }

    @Override
    public void imprimir() {
        System.out.println("  🧾 [NOTA FISCAL]");
        System.out.println("  NF nº " + numero);
        System.out.println("  Cliente: " + cliente);
        System.out.printf("  Valor: R$ %.2f%n", valor);
    }

    @Override
    public void salvar(String destino) {
        System.out.println("  💾 NF #" + numero + " salva em " + destino);
    }
}

// Currículo: implementa Imprimivel + Enviavel (MÚLTIPLAS interfaces!)
class Curriculo implements Imprimivel, Enviavel {
    private String nome;
    private String habilidades;

    public Curriculo(String nome, String habilidades) {
        this.nome = nome;
        this.habilidades = habilidades;
    }

    @Override
    public void imprimir() {
        System.out.println("  📄 [CURRÍCULO]");
        System.out.println("  Nome: " + nome);
        System.out.println("  Habilidades: " + habilidades);
    }

    @Override
    public void enviar(String destinatario) {
        System.out.println("  📨 CV de " + nome + " enviado para " + destinatario);
    }
}
