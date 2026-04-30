package solid.isp;

/**
 * EXEMPLO 7: Sistema de Usuários - APLICANDO ISP
 * 
 * SOLUÇÃO: Separar interfaces por nível de acesso e permissão
 */

// Interfaces básicas
interface Authenticable {
    void login();
    void logout();
}

interface ProfileEditable {
    void editProfile();
}

// Interfaces de permissões administrativas
interface UserDeletable {
    void deleteUser(String userId);
}

interface PermissionGrantable {
    void grantPermission(String userId, String permission);
}

interface ReportViewable {
    void viewReports();
}

// Classe base comum
abstract class BaseUser {
    protected String username;
    
    public BaseUser(String username) {
        this.username = username;
    }
    
    public String getUsername() {
        return username;
    }
}

// Admin implementa todas as interfaces
class Admin extends BaseUser implements Authenticable, ProfileEditable, 
              UserDeletable, PermissionGrantable, ReportViewable {
    
    public Admin(String username) {
        super(username);
    }
    
    public void login() {
        System.out.println("Admin " + username + " logando...");
    }
    
    public void logout() {
        System.out.println("Admin " + username + " deslogando...");
    }
    
    public void editProfile() {
        System.out.println("Admin " + username + " editando perfil...");
    }
    
    public void deleteUser(String userId) {
        System.out.println("Admin " + username + " deletando usuário: " + userId);
    }
    
    public void grantPermission(String userId, String permission) {
        System.out.println("Admin " + username + " concedendo permissão: " + permission);
    }
    
    public void viewReports() {
        System.out.println("Admin " + username + " visualizando relatórios...");
    }
}

// Usuário Regular implementa apenas Authenticable e ProfileEditable
class RegularUser extends BaseUser implements Authenticable, ProfileEditable {
    
    public RegularUser(String username) {
        super(username);
    }
    
    public void login() {
        System.out.println("Usuário " + username + " logando...");
    }
    
    public void logout() {
        System.out.println("Usuário " + username + " deslogando...");
    }
    
    public void editProfile() {
        System.out.println("Usuário " + username + " editando perfil...");
    }
}

// Guest implementa apenas Authenticable
class Guest extends BaseUser implements Authenticable {
    
    public Guest(String username) {
        super(username);
    }
    
    public void login() {
        System.out.println("Guest " + username + " logando...");
    }
    
    public void logout() {
        System.out.println("Guest " + username + " deslogando...");
    }
}

// Moderator implementa interfaces intermediárias
class Moderator extends BaseUser implements Authenticable, ProfileEditable, ReportViewable {
    
    public Moderator(String username) {
        super(username);
    }
    
    public void login() {
        System.out.println("Moderador " + username + " logando...");
    }
    
    public void logout() {
        System.out.println("Moderador " + username + " deslogando...");
    }
    
    public void editProfile() {
        System.out.println("Moderador " + username + " editando perfil...");
    }
    
    public void viewReports() {
        System.out.println("Moderador " + username + " visualizando relatórios...");
    }
}

public class UserExampleAfter {
    public static void main(String[] args) {
        BaseUser admin = new Admin("admin1");
        BaseUser regular = new RegularUser("user1");
        BaseUser guest = new Guest("guest1");
        BaseUser moderator = new Moderator("mod1");
        
        System.out.println(admin.getUsername());
        if (admin instanceof Authenticable) {
            ((Authenticable) admin).login();
        }
        if (admin instanceof ReportViewable) {
            ((ReportViewable) admin).viewReports();
        }
        if (admin instanceof UserDeletable) {
            ((UserDeletable) admin).deleteUser("123");
        }
        
        System.out.println("\n" + regular.getUsername());
        if (regular instanceof Authenticable) {
            ((Authenticable) regular).login();
        }
        if (regular instanceof ProfileEditable) {
            ((ProfileEditable) regular).editProfile();
        }
        
        System.out.println("\n" + guest.getUsername());
        if (guest instanceof Authenticable) {
            ((Authenticable) guest).login();
        }
        
        System.out.println("\n" + moderator.getUsername());
        if (moderator instanceof Authenticable) {
            ((Authenticable) moderator).login();
        }
        if (moderator instanceof ReportViewable) {
            ((ReportViewable) moderator).viewReports();
        }
    }
}
