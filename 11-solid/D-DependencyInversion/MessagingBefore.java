package solid.dip;

/**
 * EXEMPLO 4: Sistema de Mensagens
 * 
 * VIOLAÇÃO DO DIP: A classe MessageService depende diretamente de EmailService
 * em vez de depender de uma abstração
 */
class EmailService {
    public void sendEmail(String to, String message) {
        System.out.println("Enviando email para: " + to);
        System.out.println("Mensagem: " + message);
    }
}

class MessageService {
    private EmailService emailService;
    
    public MessageService() {
        // VIOLAÇÃO: Depende diretamente de classe concreta
        this.emailService = new EmailService();
    }
    
    public void sendMessage(String to, String message) {
        emailService.sendEmail(to, message);
    }
}

public class MessagingBefore {
    public static void main(String[] args) {
        MessageService service = new MessageService();
        service.sendMessage("usuario@email.com", "Olá!");
    }
}
