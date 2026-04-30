package solid.lsp;

/**
 * EXEMPLO 7: Sistema de Armazenamento
 * 
 * VIOLAÇÃO DO LSP: A classe CloudStorage quebra o comportamento esperado de Storage
 * quando métodos de arquivo local são chamados
 */
class Storage {
    public void save(String filePath, String content) {
        System.out.println("Salvando em: " + filePath);
        System.out.println("Conteúdo: " + content);
    }
    
    public String load(String filePath) {
        System.out.println("Carregando de: " + filePath);
        return "Conteúdo do arquivo";
    }
    
    public void delete(String filePath) {
        System.out.println("Deletando: " + filePath);
    }
}

class LocalStorage extends Storage {
    @Override
    public void save(String filePath, String content) {
        System.out.println("Salvando localmente em: " + filePath);
        System.out.println("Conteúdo: " + content);
    }
    
    @Override
    public String load(String filePath) {
        System.out.println("Carregando localmente de: " + filePath);
        return "Conteúdo local";
    }
    
    @Override
    public void delete(String filePath) {
        System.out.println("Deletando localmente: " + filePath);
    }
}

class CloudStorage extends Storage {
    @Override
    public void save(String filePath, String content) {
        System.out.println("Salvando na nuvem: " + filePath);
        System.out.println("Conteúdo: " + content);
    }
    
    @Override
    public String load(String filePath) {
        System.out.println("Carregando da nuvem: " + filePath);
        return "Conteúdo da nuvem";
    }
    
    @Override
    public void delete(String filePath) {
        // VIOLAÇÃO: CloudStorage não permite deletar arquivos (política da empresa)
        throw new UnsupportedOperationException("Cannot delete files from cloud storage!");
    }
}

public class StorageExampleBefore {
    public static void main(String[] args) {
        Storage local = new LocalStorage();
        Storage cloud = new CloudStorage();
        
        local.save("arquivo.txt", "dados");
        local.delete("arquivo.txt"); // Funciona
        
        cloud.save("arquivo.txt", "dados");
        
        // VIOLAÇÃO DO LSP: Substituir LocalStorage por CloudStorage quebra o programa
        try {
            cloud.delete("arquivo.txt"); // Lança exceção!
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
