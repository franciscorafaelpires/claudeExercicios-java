package solid.lsp;

/**
 * EXEMPLO 7: Sistema de Armazenamento - APLICANDO LSP
 * 
 * SOLUÇÃO: Usar interfaces específicas para diferentes capacidades de armazenamento
 */

// Interface básica de armazenamento
interface Storage {
    void save(String path, String content);
    String load(String path);
}

// Interface para armazenamento que permite deletar
interface DeletableStorage {
    void delete(String path);
}

// Interface para armazenamento que permite listar
interface ListableStorage {
    void list();
}

// Armazenamento Local implementa todas as interfaces
class LocalStorage implements Storage, DeletableStorage, ListableStorage {
    public void save(String path, String content) {
        System.out.println("Salvando localmente em: " + path);
        System.out.println("Conteúdo: " + content);
    }
    
    public String load(String path) {
        System.out.println("Carregando localmente de: " + path);
        return "Conteúdo local";
    }
    
    public void delete(String path) {
        System.out.println("Deletando localmente: " + path);
    }
    
    public void list() {
        System.out.println("Listando arquivos locais...");
    }
}

// Armazenamento em Nuvem implementa apenas Storage e ListableStorage
class CloudStorage implements Storage, ListableStorage {
    public void save(String path, String content) {
        System.out.println("Salvando na nuvem: " + path);
        System.out.println("Conteúdo: " + content);
    }
    
    public String load(String path) {
        System.out.println("Carregando da nuvem: " + path);
        return "Conteúdo da nuvem";
    }
    
    public void list() {
        System.out.println("Listando arquivos na nuvem...");
    }
}

// Armazenamento Temporário (somente escrita)
class TemporaryStorage implements Storage {
    public void save(String path, String content) {
        System.out.println("Salvando temporariamente: " + path);
    }
    
    public String load(String path) {
        System.out.println("Carregando temporário: " + path);
        return "Conteúdo temporário";
    }
}

public class StorageExampleAfter {
    public static void main(String[] args) {
        Storage local = new LocalStorage();
        Storage cloud = new CloudStorage();
        Storage temp = new TemporaryStorage();
        
        local.save("arquivo.txt", "dados");
        cloud.save("arquivo.txt", "dados");
        temp.save("arquivo.txt", "dados");
        
        // Usa interfaces específicas quando necessário
        if (local instanceof DeletableStorage) {
            ((DeletableStorage) local).delete("arquivo.txt");
        }
        
        if (local instanceof ListableStorage) {
            ((ListableStorage) local).list();
        }
        
        if (cloud instanceof ListableStorage) {
            ((ListableStorage) cloud).list();
        }
        
        // Cloud e Temp não implementam DeletableStorage
        System.out.println("Cloud e Temp não permitem deletar");
    }
}
