/**
 * Exemplo: Sobrecarga de Métodos - Polimorfismo em tempo de compilação
 *
 * Conceitos ensinados:
 * - Sobrecarga (overloading): mesmo nome, parâmetros diferentes
 * - Diferença entre sobrecarga e sobrescrita
 * - Sobrecarga de construtores
 *
 * CENÁRIO: Classe utilitária com métodos sobrecarregados.
 */
public class SobrecargaMetodos {
    public static void main(String[] args) {
        System.out.println("=== SOBRECARGA DE MÉTODOS ===\n");

        // -------- EXEMPLO 1: Formatador --------
        System.out.println("--- Formatador de Texto ---");
        Formatador fmt = new Formatador();

        // Mesmo método "formatar", mas com parâmetros diferentes
        System.out.println(fmt.formatar("Olá Mundo"));
        System.out.println(fmt.formatar("Olá Mundo", true));
        System.out.println(fmt.formatar("Olá Mundo", '*', 5));
        System.out.println(fmt.formatar(42));
        System.out.println(fmt.formatar(3.14159, 2));

        // -------- EXEMPLO 2: Conversor --------
        System.out.println("\n--- Conversor ---");
        Conversor conv = new Conversor();

        // converter() aceita diferentes tipos
        System.out.println("int → String: " + conv.converter(42));
        System.out.println("double → String: " + conv.converter(3.14));
        System.out.println("boolean → String: " + conv.converter(true));
        System.out.println("int[] → String: " + conv.converter(new int[]{1, 2, 3, 4, 5}));

        // -------- EXEMPLO 3: Pedido com construtores sobrecarregados --------
        System.out.println("\n--- Pedidos (construtores sobrecarregados) ---");

        Pedido p1 = new Pedido("Pizza", 35.0, 2);         // Produto, preço, quantidade
        Pedido p2 = new Pedido("Refrigerante", 8.0);       // Sem quantidade (assume 1)
        Pedido p3 = new Pedido("Combo Especial");           // Só nome (preço e qtd padrão)

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        // -------- RESUMO: Sobrecarga vs Sobrescrita --------
        System.out.println("\n--- Sobrecarga vs Sobrescrita ---");
        System.out.println("┌──────────────┬─────────────────────────┬────────────────────────┐");
        System.out.println("│ Aspecto      │ Sobrecarga (Overload)   │ Sobrescrita (Override) │");
        System.out.println("├──────────────┼─────────────────────────┼────────────────────────┤");
        System.out.println("│ Onde         │ MESMA classe            │ Classe FILHA           │");
        System.out.println("│ Nome método  │ IGUAL                   │ IGUAL                  │");
        System.out.println("│ Parâmetros   │ DIFERENTES              │ IGUAIS                 │");
        System.out.println("│ Retorno      │ Pode variar             │ Mesmo ou covariante    │");
        System.out.println("│ Quando       │ Compilação (estático)   │ Execução (dinâmico)    │");
        System.out.println("└──────────────┴─────────────────────────┴────────────────────────┘");
    }
}

class Formatador {
    // formatar(String) - apenas capitaliza
    public String formatar(String texto) {
        return texto.toUpperCase();
    }

    // formatar(String, boolean) - capitaliza ou minúscula
    public String formatar(String texto, boolean maiuscula) {
        return maiuscula ? texto.toUpperCase() : texto.toLowerCase();
    }

    // formatar(String, char, int) - com decoração
    public String formatar(String texto, char decoracao, int quantidade) {
        String borda = String.valueOf(decoracao).repeat(quantidade);
        return borda + " " + texto + " " + borda;
    }

    // formatar(int) - formata número inteiro
    public String formatar(int numero) {
        return String.format("Número: %,d", numero);
    }

    // formatar(double, int) - formata decimal com casas
    public String formatar(double numero, int casasDecimais) {
        return String.format("Número: %." + casasDecimais + "f", numero);
    }
}

class Conversor {
    public String converter(int valor) {
        return String.valueOf(valor);
    }

    public String converter(double valor) {
        return String.format("%.2f", valor);
    }

    public String converter(boolean valor) {
        return valor ? "Verdadeiro" : "Falso";
    }

    public String converter(int[] valores) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < valores.length; i++) {
            sb.append(valores[i]);
            if (i < valores.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}

class Pedido {
    private String produto;
    private double preco;
    private int quantidade;

    // Construtor completo
    public Pedido(String produto, double preco, int quantidade) {
        this.produto = produto;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Construtor sem quantidade (assume 1)
    public Pedido(String produto, double preco) {
        this(produto, preco, 1);
    }

    // Construtor mínimo (valores padrão)
    public Pedido(String produto) {
        this(produto, 0.0, 1);
    }

    public String toString() {
        return String.format("  Pedido: %dx %s = R$ %.2f", quantidade, produto, preco * quantidade);
    }
}
