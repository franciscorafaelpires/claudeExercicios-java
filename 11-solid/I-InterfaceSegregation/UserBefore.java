package solid.isp;

/**
 * EXEMPLO 7: Sistema de Usuários
 * 
 * VIOLAÇÃO DO ISP: A interface User força classes a implementarem
 * métodos que não usam (como admin para usuários comuns)
 */
interface User {
    void login();
    void logout();
    void editProfile();
    void deleteUser(String userId);
    void grantPermission(String userId, String permission);
    void viewReports();
}

class Admin implements User {
    public void login() {
        System.out.println("Admin logando...");
    }
    
    public void logout() {
        System.out.println("Admin deslogando...");
    }
    
    public void editProfile() {
        System.out.println("Admin editando perfil...");
    }
    
    public void deleteUser(String userId) {
        System.out.println("Admin deletando usuário: " + userId);
    }
    
    public void grantPermission(String userId, String permission) {
        System.out.println("Admin concedendo permissão: " + permission);
    }
    
    public void viewReports() {
        System.out.println("Admin visualizando relatórios...");
    }
}

class RegularUser implements User {
    public void login() {
        System.out.println("Usuário logando...");
    }
    
    public void logout() {
        System.out.println("Usuário deslogando...");
    }
    
    public void editProfile() {
        System.out.println("Usuário editando perfil...");
    }
    
    // VIOLAÇÃO: Usuário comum não pode deletar outros
    public void deleteUser(String userId) {
        throw new UnsupportedOperationException("Regular users cannot delete users!");
    }
    
    // VIOLAÇÃO: Usuário comum não pode conceder permissões
    public void grantPermission(String userId, String permission) {
        throw new UnsupportedOperationException("Regular users cannot grant permissions!");
    }
    
    // VIOLAÇÃO: Usuário comum não pode ver relatórios
    public void viewReports() {
        throw new UnsupportedOperationException("Regular users cannot view reports!");
    }
}

class Guest implements User {
    public void login() {
        System.out.println("Guest logando...");
    }
    
    public void logout() {
        System.out.println("Guest deslogando...");
    }
    
    // VIOLAÇÃO: Guest não pode editar perfil
    public void editProfile() {
        throw new UnsupportedOperationException("Guests cannot edit profile!");
    }
    
    public void deleteUser(String userId) {
        throw new UnsupportedOperationException("Guests cannot delete users!");
    }
    
    public void grantPermission(String userId, String permission) {
        throw new UnsupportedOperationException("Guests cannot grant permissions!");
    }
    
    public void viewReports() {
        throw new UnsupportedOperationException("Guests cannot view reports!");
    }
}

public class UserExampleBefore {
    public static void main(String[] args) {
        User admin = new Admin();
        User regular = new RegularUser();
        User guest = new Guest();
        
        admin.login();
        admin.viewReports();
        
        regular.login();
        regular.editProfile();
        
        guest.login();
        
        // VIOLAÇÃO DO ISP: Métodos não suportados
        try {
            regular.deleteUser("123");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        try {
            guest.editProfile();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
