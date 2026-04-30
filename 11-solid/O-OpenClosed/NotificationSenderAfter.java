package solid.ocp;

/**
 * EXEMPLO 6: Sistema de Notificações - APLICANDO OCP
 * 
 * SOLUÇÃO: Usa polimorfismo para permitir novos canais sem modificar a classe principal
 */

// Interface para canais de notificação
interface NotificationChannel {
    void send(String message, String recipient);
}

// Canal Email
class EmailChannel implements NotificationChannel {
    public void send(String message, String recipient) {
        System.out.println("Enviando EMAIL para: " + recipient);
        System.out.println("Mensagem: " + message);
    }
}

// Canal SMS
class SmsChannel implements NotificationChannel {
    public void send(String message, String recipient) {
        System.out.println("Enviando SMS para: " + recipient);
        System.out.println("Mensagem: " + message);
    }
}

// Canal Push
class PushChannel implements NotificationChannel {
    public void send(String message, String recipient) {
        System.out.println("Enviando PUSH para: " + recipient);
        System.out.println("Mensagem: " + message);
    }
}

// Canal WhatsApp
class WhatsAppChannel implements NotificationChannel {
    public void send(String message, String recipient) {
        System.out.println("Enviando WHATSAPP para: " + recipient);
        System.out.println("Mensagem: " + message);
    }
}

// Novo canal Telegram - SEM MODIFICAR O CÓDIGO EXISTENTE!
class TelegramChannel implements NotificationChannel {
    public void send(String message, String recipient) {
        System.out.println("Enviando TELEGRAM para: " + recipient);
        System.out.println("Mensagem: " + message);
    }
}

// Classe principal que envia notificações
class NotificationSender {
    public void send(NotificationChannel channel, String message, String recipient) {
        channel.send(message, recipient);
    }
}

public class NotificationSenderAfter {
    public static void main(String[] args) {
        NotificationSender sender = new NotificationSender();
        
        sender.send(new EmailChannel(), "Bem-vindo!", "usuario@email.com");
        sender.send(new SmsChannel(), "Bem-vindo!", "11999999999");
        sender.send(new TelegramChannel(), "Bem-vindo!", "@usuario");
        
        // Pode adicionar novos canais sem modificar NotificationSender!
    }
}
