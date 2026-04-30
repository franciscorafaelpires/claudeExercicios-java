package solid.ocp;

/**
 * EXEMPLO 6: Sistema de Notificações
 * 
 * VIOLAÇÃO DO OCP: A classe NotificationSender precisa ser modificada
 * sempre que um novo canal de notificação é adicionado
 */
public class NotificationSenderBefore {
    
    public void sendNotification(String channel, String message, String recipient) {
        // VIOLAÇÃO: Precisa modificar esta classe para adicionar novos canais
        if (channel.equals("EMAIL")) {
            System.out.println("Enviando EMAIL para: " + recipient);
            System.out.println("Mensagem: " + message);
        } else if (channel.equals("SMS")) {
            System.out.println("Enviando SMS para: " + recipient);
            System.out.println("Mensagem: " + message);
        } else if (channel.equals("PUSH")) {
            System.out.println("Enviando PUSH para: " + recipient);
            System.out.println("Mensagem: " + message);
        } else if (channel.equals("WHATSAPP")) {
            System.out.println("Enviando WHATSAPP para: " + recipient);
            System.out.println("Mensagem: " + message);
        }
        // Para adicionar Telegram, Slack, Discord, preciso modificar esta classe!
    }
    
    public static void main(String[] args) {
        NotificationSenderBefore sender = new NotificationSenderBefore();
        sender.sendNotification("EMAIL", "Bem-vindo!", "usuario@email.com");
        sender.sendNotification("SMS", "Bem-vindo!", "11999999999");
    }
}
