/**
 * Exemplo: Cofre Digital - Demonstra por que encapsulamento é necessário
 *
 * Conceitos ensinados:
 * - Comparação: classe SEM encapsulamento vs classe COM encapsulamento
 * - Perigos do acesso direto a atributos
 * - Como encapsulamento protege a integridade dos dados
 *
 * CENÁRIO: Um cofre que só abre com a senha correta.
 * Primeiro mostramos o problema, depois a solução.
 */
public class CofreDigital {
    public static void main(String[] args) {
        System.out.println("=== COFRE DIGITAL ===\n");

        // ======== PROBLEMA: SEM ENCAPSULAMENTO ========
        System.out.println("--- ❌ SEM Encapsulamento (INSEGURO) ---");
        CofreInseguro cofreRuim = new CofreInseguro();
        cofreRuim.senha = "1234";
        cofreRuim.saldo = 10000.0;
        cofreRuim.estaAberto = false;

        System.out.println("Saldo original: R$ " + cofreRuim.saldo);

        // Qualquer código pode alterar diretamente!
        cofreRuim.saldo = 0;        // Roubaram o saldo!
        cofreRuim.estaAberto = true; // Abriram sem senha!
        cofreRuim.senha = "hack";    // Trocaram a senha!

        System.out.println("Saldo após hack: R$ " + cofreRuim.saldo);
        System.out.println("Cofre aberto sem senha? " + cofreRuim.estaAberto);
        System.out.println("Senha alterada para: " + cofreRuim.senha);

        // ======== SOLUÇÃO: COM ENCAPSULAMENTO ========
        System.out.println("\n--- ✅ COM Encapsulamento (SEGURO) ---");
        CofreSeguro cofre = new CofreSeguro("1234", 10000.0);

        // Tentando abrir com senha errada
        cofre.abrir("0000");
        System.out.println("Cofre aberto? " + cofre.estaAberto());

        // Abrindo com senha correta
        cofre.abrir("1234");
        System.out.println("Cofre aberto? " + cofre.estaAberto());

        // Depositando e sacando
        cofre.depositar(5000.0);
        System.out.println("Saldo: R$ " + cofre.getSaldo());

        cofre.sacar(3000.0);
        System.out.println("Saldo: R$ " + cofre.getSaldo());

        // Fechando o cofre e tentando sacar
        cofre.fechar();
        System.out.println("\nCofre fechado. Tentando sacar...");
        cofre.sacar(1000.0);  // Não vai funcionar!

        // Trocando senha (precisa da senha atual)
        System.out.println("\n--- Trocando senha ---");
        cofre.abrir("1234");
        cofre.trocarSenha("1234", "nova5678");
        cofre.fechar();

        // Testando nova senha
        cofre.abrir("1234");         // Não funciona mais
        cofre.abrir("nova5678");     // Agora sim!
    }
}

/**
 * ❌ CLASSE INSEGURA - Tudo é público, qualquer um altera
 */
class CofreInseguro {
    public String senha;        // Qualquer um vê e altera!
    public double saldo;        // Qualquer um rouba!
    public boolean estaAberto;  // Qualquer um abre!
}

/**
 * ✅ CLASSE SEGURA - Encapsulamento protege os dados
 */
class CofreSeguro {
    private String senha;       // Ninguém acessa diretamente
    private double saldo;       // Protegido
    private boolean aberto;     // Controlado por métodos

    public CofreSeguro(String senha, double saldoInicial) {
        this.senha = senha;
        this.saldo = (saldoInicial >= 0) ? saldoInicial : 0;
        this.aberto = false;
    }

    // Abrir o cofre (requer senha)
    public boolean abrir(String tentativaSenha) {
        if (tentativaSenha.equals(this.senha)) {
            this.aberto = true;
            System.out.println("  🔓 Cofre aberto com sucesso!");
            return true;
        }
        System.out.println("  🔒 Senha incorreta! Cofre permanece fechado.");
        return false;
    }

    public void fechar() {
        this.aberto = false;
        System.out.println("  🔒 Cofre fechado.");
    }

    // Só pode depositar/sacar se o cofre estiver aberto
    public void depositar(double valor) {
        if (!aberto) { System.out.println("  ERRO: Abra o cofre primeiro!"); return; }
        if (valor <= 0) { System.out.println("  ERRO: Valor inválido!"); return; }
        saldo += valor;
        System.out.println("  💰 Depósito de R$ " + valor + " realizado.");
    }

    public boolean sacar(double valor) {
        if (!aberto) { System.out.println("  ERRO: Abra o cofre primeiro!"); return false; }
        if (valor <= 0 || valor > saldo) { System.out.println("  ERRO: Valor inválido ou insuficiente!"); return false; }
        saldo -= valor;
        System.out.println("  💸 Saque de R$ " + valor + " realizado.");
        return true;
    }

    // Trocar senha (requer senha atual + cofre aberto)
    public boolean trocarSenha(String senhaAtual, String novaSenha) {
        if (!aberto) { System.out.println("  ERRO: Abra o cofre primeiro!"); return false; }
        if (!senhaAtual.equals(this.senha)) { System.out.println("  ERRO: Senha atual incorreta!"); return false; }
        if (novaSenha.length() < 4) { System.out.println("  ERRO: Nova senha deve ter pelo menos 4 caracteres!"); return false; }
        this.senha = novaSenha;
        System.out.println("  ✔ Senha alterada com sucesso!");
        return true;
    }

    // Getters controlados
    public double getSaldo() {
        if (!aberto) { System.out.println("  ERRO: Abra o cofre para ver o saldo!"); return -1; }
        return saldo;
    }

    public boolean estaAberto() { return aberto; }
    // OBS: Não tem getSenha() de propósito! Ninguém pode ver a senha.
}
