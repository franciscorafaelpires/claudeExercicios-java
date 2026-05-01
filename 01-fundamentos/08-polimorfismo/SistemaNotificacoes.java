/**
 * Exemplo: Sistema de Notificações - Polimorfismo em ação
 *
 * Conceitos ensinados:
 * - Polimorfismo de sobrescrita (runtime): mesmo método, comportamento diferente
 * - Array de tipo base processando subclasses diferentes
 * - Desacoplamento: o código que usa não precisa saber o tipo exato
 *
 * CENÁRIO: Sistema que envia notificações por diferentes canais.
 */
public class SistemaNotificacoes {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE NOTIFICAÇÕES ===\n");

        // Criando diferentes tipos de notificação
        Notificacao[] notificacoes = new Notificacao[5];
        notificacoes[0] = new NotificacaoEmail("maria@email.com", "Bem-vinda!", "Sua conta foi criada.");
        notificacoes[1] = new NotificacaoSMS("(11) 99999-1234", "Seu código: 4829");
        notificacoes[2] = new NotificacaoPush("App Banco", "Transferência recebida: R$ 500");
        notificacoes[3] = new NotificacaoEmail("joao@email.com", "Promoção!", "50% off hoje.");
        notificacoes[4] = new NotificacaoSMS("(21) 88888-5678", "Consulta amanhã às 14h.");

        // POLIMORFISMO: O mesmo código processa TODOS os tipos!
        // Não importa se é Email, SMS ou Push - o enviar() correto é chamado.
        System.out.println("--- Enviando todas as notificações ---\n");
        int enviadas = 0;
        for (Notificacao n : notificacoes) {
            boolean sucesso = n.enviar();
            if (sucesso) enviadas++;
            System.out.println();
        }

        System.out.println("═══════════════════════════════");
        System.out.println("  Total enviadas: " + enviadas + "/" + notificacoes.length);
        System.out.println("═══════════════════════════════");
    }
}

// Classe base
class Notificacao {
    protected String destinatario;
    protected String mensagem;
    protected boolean enviada;

    public Notificacao(String destinatario, String mensagem) {
        this.destinatario = destinatario;
        this.mensagem = mensagem;
        this.enviada = false;
    }

    // Método que será SOBRESCRITO por cada canal
    public boolean enviar() {
        System.out.println("Enviando notificação genérica...");
        enviada = true;
        return true;
    }

    public boolean foiEnviada() { return enviada; }
}

// Email
class NotificacaoEmail extends Notificacao {
    private String assunto;

    public NotificacaoEmail(String email, String assunto, String corpo) {
        super(email, corpo);
        this.assunto = assunto;
    }

    @Override
    public boolean enviar() {
        System.out.println("  📧 Enviando EMAIL");
        System.out.println("     Para: " + destinatario);
        System.out.println("     Assunto: " + assunto);
        System.out.println("     Corpo: " + mensagem);
        System.out.println("     Status: ✅ Enviado!");
        enviada = true;
        return true;
    }
}

// SMS
class NotificacaoSMS extends Notificacao {
    public NotificacaoSMS(String telefone, String mensagem) {
        super(telefone, mensagem);
    }

    @Override
    public boolean enviar() {
        if (mensagem.length() > 160) {
            System.out.println("  📱 SMS FALHOU: mensagem excede 160 caracteres!");
            return false;
        }
        System.out.println("  📱 Enviando SMS");
        System.out.println("     Para: " + destinatario);
        System.out.println("     Texto: " + mensagem);
        System.out.println("     Status: ✅ Enviado!");
        enviada = true;
        return true;
    }
}

// Push notification
class NotificacaoPush extends Notificacao {
    public NotificacaoPush(String app, String mensagem) {
        super(app, mensagem);
    }

    @Override
    public boolean enviar() {
        System.out.println("  🔔 Enviando PUSH NOTIFICATION");
        System.out.println("     App: " + destinatario);
        System.out.println("     Alerta: " + mensagem);
        System.out.println("     Status: ✅ Enviado!");
        enviada = true;
        return true;
    }
}
