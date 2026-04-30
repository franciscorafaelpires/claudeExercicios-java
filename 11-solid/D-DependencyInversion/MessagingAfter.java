package solid.dip;

/**
 * EXEMPLO 4: Sistema de Mensagens - APLICANDO DIP
 * 
 * SOLUÇÃO: MessageService depende de uma abstração (MessageSender)
 * e não de implementações concretas
 */

// Abstração
interface MessageSender {
    void send(String to, String message);
}

// Implementações concretas
class EmailSender implements MessageSender {
    public void send(String to, String message) {
        System.out.println("Enviando email para: " + to);
        System.out.println("Mensagem: " + message);
    }
}

class SmsSender implements MessageSender {
    public void send(String to, String message) {
        System.out.println("Enviando SMS para: " + to);
        System.out.println("Mensagem: " + message);
    }
}

class WhatsAppSender implements MessageSender {
    public void send(String to, String message) {
        System.out.println("Enviando WhatsApp para: " + to);
        System.out.println("Mensagem: " + message);
    }
}

// Classe de alto nível
class MessageService {
    private MessageSender sender;
    
    // DIP: Injeção de dependência via construtor
    public MessageService(MessageSender sender) {
        this.sender = sender;
    }
    
    public void sendMessage(String to, String message) {
        sender.send(to, message);
    }
}

public class MessagingAfter {
    public static void main(String[] args) {
        // Pode usar qualquer implementação de MessageSender
        MessageService emailService = new MessageService(new EmailSender());
        MessageService smsService = new MessageService(new SmsSender());
        MessageService whatsappService = new MessageService(new WhatsAppSender());
        
        emailService.sendMessage("usuario@email.com", "Olá por email!");
        smsService.sendMessage("11999999999", "Olá por SMS!");
        whatsappService.sendMessage("11999999999", "Olá por WhatsApp!");
    }
}
