/**
 * EXEMPLO 4: Sistema de Notificações
 * 
 * Cenário: Uma classe de notificação que viola SRP fazendo tudo:
 * - Gerencia destinatários
 * - Formata mensagens (SMS, Email, Push)
 * - Conecta com APIs externas
 * - Loga envios
 * - Gerencia filas de retry
 */

// ❌ ANTES: Violação do SRP
class NotificationServiceBefore {
    private String apiKey;
    private String apiSecret;
    
    public void sendSMS(String phone, String message) {
        // Validar telefone
        if (!phone.matches("\\d{10,11}")) {
            throw new IllegalArgumentException("Telefone inválido");
        }
        
        // Format mensagem para SMS (max 160 chars)
        String formattedMessage = message.length() > 160 ? 
            message.substring(0, 157) + "..." : message;
        
        // Conectar com API de SMS
        System.out.println("Conectando à API de SMS...");
        System.out.println("Enviando SMS para " + phone + ": " + formattedMessage);
        
        // Log do envio
        logNotification("SMS", phone, message, true);
        
        // Gerenciar retry se falhar
        retryIfFailed("SMS", phone, message);
    }
    
    public void sendEmail(String email, String subject, String body) {
        // Validar email
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email inválido");
        }
        
        // Formatar HTML
        String htmlBody = "<html><body>" + body + "</body></html>";
        
        // Conectar com servidor SMTP
        System.out.println("Conectando ao servidor SMTP...");
        System.out.println("Enviando email para " + email + ": " + subject);
        
        // Log do envio
        logNotification("Email", email, subject + " - " + body, true);
        
        // Gerenciar retry se falhar
        retryIfFailed("Email", email, subject + " - " + body);
    }
    
    public void sendPush(String deviceId, String title, String content) {
        // Validar device
        if (deviceId == null || deviceId.isEmpty()) {
            throw new IllegalArgumentException("Device ID inválido");
        }
        
        // Formatar payload JSON
        String payload = "{\"title\":\"" + title + "\",\"body\":\"" + content + "\"}";
        
        // Conectar com Firebase/APNS
        System.out.println("Conectando ao serviço Push...");
        System.out.println("Enviando Push para " + deviceId + ": " + title);
        
        // Log do envio
        logNotification("Push", deviceId, title + " - " + content, true);
        
        // Gerenciar retry se falhar
        retryIfFailed("Push", deviceId, title + " - " + content);
    }
    
    private void logNotification(String type, String recipient, String content, boolean success) {
        System.out.println("[LOG] " + type + " para " + recipient + " - Success: " + success);
    }
    
    private void retryIfFailed(String type, String recipient, String content) {
        System.out.println("[RETRY] Verificando falhas para " + type + "...");
        // Lógica complexa de retry com backoff exponencial
    }
}

// ✅ DEPOIS: Aplicando SRP - Cada classe com uma responsabilidade

// Responsabilidade 1: Validação de dados
class NotificationValidator {
    public boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{10,11}");
    }
    
    public boolean isValidEmail(String email) {
        return email != null && email.contains("@");
    }
    
    public boolean isValidDeviceId(String deviceId) {
        return deviceId != null && !deviceId.isEmpty();
    }
}

// Responsabilidade 2: Formatação de mensagens
class MessageFormatter {
    public String formatForSMS(String message) {
        if (message == null) return "";
        return message.length() > 160 ? message.substring(0, 157) + "..." : message;
    }
    
    public String formatForEmail(String body) {
        return "<html><body>" + body + "</body></html>";
    }
    
    public String formatForPush(String title, String content) {
        return "{\"title\":\"" + title + "\",\"body\":\"" + content + "\"}";
    }
}

// Responsabilidade 3: Envio de SMS
class SMSSender {
    public void send(String phone, String message) {
        System.out.println("Conectando à API de SMS...");
        System.out.println("Enviando SMS para " + phone + ": " + message);
    }
}

// Responsabilidade 4: Envio de Email
class EmailSender {
    public void send(String email, String subject, String body) {
        System.out.println("Conectando ao servidor SMTP...");
        System.out.println("Enviando email para " + email + ": " + subject);
    }
}

// Responsabilidade 5: Envio de Push Notification
class PushSender {
    public void send(String deviceId, String payload) {
        System.out.println("Conectando ao serviço Push...");
        System.out.println("Enviando Push para " + deviceId);
    }
}

// Responsabilidade 6: Logging de notificações
class NotificationLogger {
    public void log(String type, String recipient, String content, boolean success) {
        System.out.println("[LOG] " + type + " para " + recipient + " - Success: " + success);
    }
}

// Responsabilidade 7: Gerenciamento de Retry
class RetryManager {
    public void handleRetry(String type, String recipient, String content) {
        System.out.println("[RETRY] Verificando falhas para " + type + "...");
        // Lógica complexa de retry com backoff exponencial
    }
}

// Classe principal que ORQUESTRA as responsabilidades (não implementa!)
class NotificationServiceAfter {
    private NotificationValidator validator;
    private MessageFormatter formatter;
    private SMSSender smsSender;
    private EmailSender emailSender;
    private PushSender pushSender;
    private NotificationLogger logger;
    private RetryManager retryManager;
    
    public NotificationServiceAfter() {
        this.validator = new NotificationValidator();
        this.formatter = new MessageFormatter();
        this.smsSender = new SMSSender();
        this.emailSender = new EmailSender();
        this.pushSender = new PushSender();
        this.logger = new NotificationLogger();
        this.retryManager = new RetryManager();
    }
    
    public void sendSMS(String phone, String message) {
        if (!validator.isValidPhone(phone)) {
            throw new IllegalArgumentException("Telefone inválido");
        }
        
        String formatted = formatter.formatForSMS(message);
        smsSender.send(phone, formatted);
        logger.log("SMS", phone, message, true);
        retryManager.handleRetry("SMS", phone, message);
    }
    
    public void sendEmail(String email, String subject, String body) {
        if (!validator.isValidEmail(email)) {
            throw new IllegalArgumentException("Email inválido");
        }
        
        String formattedBody = formatter.formatForEmail(body);
        emailSender.send(email, subject, formattedBody);
        logger.log("Email", email, subject + " - " + body, true);
        retryManager.handleRetry("Email", email, subject + " - " + body);
    }
    
    public void sendPush(String deviceId, String title, String content) {
        if (!validator.isValidDeviceId(deviceId)) {
            throw new IllegalArgumentException("Device ID inválido");
        }
        
        String payload = formatter.formatForPush(title, content);
        pushSender.send(deviceId, payload);
        logger.log("Push", deviceId, title + " - " + content, true);
        retryManager.handleRetry("Push", deviceId, title + " - " + content);
    }
}

// Classe de teste
public class NotificationExample {
    public static void main(String[] args) {
        System.out.println("=== Exemplo 4: Sistema de Notificações ===\n");
        
        System.out.println("--- ANTES (Violação SRP) ---");
        NotificationServiceBefore before = new NotificationServiceBefore();
        before.sendSMS("11999999999", "Olá! Esta é uma mensagem de teste.");
        before.sendEmail("teste@email.com", "Assunto", "Corpo do email");
        before.sendPush("device123", "Notificação", "Conteúdo push");
        
        System.out.println("\n--- DEPOIS (Com SRP) ---");
        NotificationServiceAfter after = new NotificationServiceAfter();
        after.sendSMS("11999999999", "Olá! Esta é uma mensagem de teste.");
        after.sendEmail("teste@email.com", "Assunto", "Corpo do email");
        after.sendPush("device123", "Notificação", "Conteúdo push");
        
        System.out.println("\n✅ Benefícios:");
        System.out.println("- Cada classe pode ser testada isoladamente");
        System.out.println("- Fácil substituir o provedor de SMS sem afetar email");
        System.out.println("- Validação reutilizável em outros contextos");
        System.out.println("- Logger pode ser usado por todo o sistema");
        System.out.println("- Retry manager centralizado e configurável");
    }
}
