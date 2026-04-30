/**
 * EXEMPLO 5: Processador de Arquivos CSV
 * 
 * Cenário: Uma classe que processa arquivos CSV fazendo tudo:
 * - Lê arquivo do disco
 * - Parseia o conteúdo CSV
 * - Valida dados
 * - Transforma em objetos
 * - Salva no banco de dados
 * - Gera relatórios
 * - Envia notificações
 * - E assim por diante...
 */

import java.io.*;
import java.util.*;

// ❌ ANTES: Violação do SRP - Classe "Deus" que faz tudo
class CSVProcessorBefore {
    
    public void processFile(String filePath) throws IOException {
        // 1. Ler arquivo do disco
        List<String> lines = readFile(filePath);
        
        // 2. Parsear CSV
        List<String[]> parsedData = parseCSV(lines);
        
        // 3. Validar dados
        validateData(parsedData);
        
        // 4. Transformar em objetos
        List<Customer> customers = transformToObjects(parsedData);
        
        // 5. Salvar no banco
        saveToDatabase(customers);
        
        // 6. Gerar relatório
        generateReport(customers);
        
        // 7. Enviar notificação
        sendNotification(customers.size());
    }
    
    private List<String> readFile(String filePath) throws IOException {
        List<String> lines = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = reader.readLine()) != null) {
            lines.add(line);
        }
        reader.close();
        System.out.println("📄 Arquivo lido: " + filePath);
        return lines;
    }
    
    private List<String[]> parseCSV(List<String> lines) {
        List<String[]> result = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) { // Pula header
            String[] columns = lines.get(i).split(",");
            result.add(columns);
        }
        System.out.println("🔧 CSV parseado: " + result.size() + " linhas");
        return result;
    }
    
    private void validateData(List<String[]> data) {
        for (String[] row : data) {
            if (row.length < 3) {
                throw new IllegalArgumentException("Linha inválida: " + Arrays.toString(row));
            }
            if (row[0].isEmpty()) {
                throw new IllegalArgumentException("Nome não pode ser vazio");
            }
            try {
                Integer.parseInt(row[2]); // Idade
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Idade deve ser número");
            }
        }
        System.out.println("✅ Dados validados");
    }
    
    private List<Customer> transformToObjects(List<String[]> data) {
        List<Customer> customers = new ArrayList<>();
        for (String[] row : data) {
            Customer customer = new Customer();
            customer.setName(row[0]);
            customer.setEmail(row[1]);
            customer.setAge(Integer.parseInt(row[2]));
            customers.add(customer);
        }
        System.out.println("🔄 Transformado em " + customers.size() + " objetos");
        return customers;
    }
    
    private void saveToDatabase(List<Customer> customers) {
        for (Customer customer : customers) {
            System.out.println("💾 Salvando no banco: " + customer.getName());
            // Simulação de INSERT no banco
        }
    }
    
    private void generateReport(List<Customer> customers) {
        System.out.println("📊 Gerando relatório...");
        System.out.println("   Total de clientes: " + customers.size());
        double avgAge = customers.stream().mapToInt(Customer::getAge).average().orElse(0);
        System.out.println("   Idade média: " + avgAge);
    }
    
    private void sendNotification(int count) {
        System.out.println("📧 Enviando email: " + count + " clientes processados com sucesso!");
    }
}

// Classe simples de Customer
class Customer {
    private String name;
    private String email;
    private int age;
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}

// ✅ DEPOIS: Aplicando SRP - Cada classe com uma responsabilidade

// Responsabilidade 1: Leitura de arquivos
class FileReaderService {
    public List<String> read(String filePath) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        System.out.println("📄 Arquivo lido: " + filePath);
        return lines;
    }
}

// Responsabilidade 2: Parse de CSV
class CSVParser {
    public List<String[]> parse(List<String> lines) {
        List<String[]> result = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) { // Pula header
            String[] columns = lines.get(i).split(",");
            result.add(columns);
        }
        System.out.println("🔧 CSV parseado: " + result.size() + " linhas");
        return result;
    }
}

// Responsabilidade 3: Validação de dados
class DataValidator {
    public void validate(List<String[]> data) {
        for (String[] row : data) {
            if (row.length < 3) {
                throw new IllegalArgumentException("Linha inválida: " + Arrays.toString(row));
            }
            if (row[0].isEmpty()) {
                throw new IllegalArgumentException("Nome não pode ser vazio");
            }
            try {
                Integer.parseInt(row[2]); // Idade
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Idade deve ser número");
            }
        }
        System.out.println("✅ Dados validados");
    }
}

// Responsabilidade 4: Transformação de dados
class ObjectTransformer {
    public List<Customer> transform(List<String[]> data) {
        List<Customer> customers = new ArrayList<>();
        for (String[] row : data) {
            Customer customer = new Customer();
            customer.setName(row[0]);
            customer.setEmail(row[1]);
            customer.setAge(Integer.parseInt(row[2]));
            customers.add(customer);
        }
        System.out.println("🔄 Transformado em " + customers.size() + " objetos");
        return customers;
    }
}

// Responsabilidade 5: Persistência em banco de dados
class CustomerRepository {
    public void saveAll(List<Customer> customers) {
        for (Customer customer : customers) {
            System.out.println("💾 Salvando no banco: " + customer.getName());
            // Simulação de INSERT no banco
        }
    }
}

// Responsabilidade 6: Geração de relatórios
class ReportGenerator {
    public void generate(List<Customer> customers) {
        System.out.println("📊 Gerando relatório...");
        System.out.println("   Total de clientes: " + customers.size());
        double avgAge = customers.stream().mapToInt(Customer::getAge).average().orElse(0);
        System.out.println("   Idade média: " + avgAge);
    }
}

// Responsabilidade 7: Notificações
class NotificationService {
    public void sendProcessingComplete(int count) {
        System.out.println("📧 Enviando email: " + count + " clientes processados com sucesso!");
    }
}

// Classe principal que ORQUESTRA (não implementa!)
class CSVProcessorAfter {
    private FileReaderService fileReader;
    private CSVParser parser;
    private DataValidator validator;
    private ObjectTransformer transformer;
    private CustomerRepository repository;
    private ReportGenerator reportGenerator;
    private NotificationService notifier;
    
    public CSVProcessorAfter() {
        this.fileReader = new FileReaderService();
        this.parser = new CSVParser();
        this.validator = new DataValidator();
        this.transformer = new ObjectTransformer();
        this.repository = new CustomerRepository();
        this.reportGenerator = new ReportGenerator();
        this.notifier = new NotificationService();
    }
    
    public void processFile(String filePath) throws IOException {
        List<String> lines = fileReader.read(filePath);
        List<String[]> parsedData = parser.parse(lines);
        validator.validate(parsedData);
        List<Customer> customers = transformer.transform(parsedData);
        repository.saveAll(customers);
        reportGenerator.generate(customers);
        notifier.sendProcessingComplete(customers.size());
    }
}

// Classe de teste
public class CSVProcessorExample {
    public static void main(String[] args) throws IOException {
        System.out.println("=== Exemplo 5: Processador de Arquivos CSV ===\n");
        
        // Criar arquivo CSV de exemplo
        String testFile = "/tmp/test_customers.csv";
        try (PrintWriter writer = new PrintWriter(testFile)) {
            writer.println("name,email,age");
            writer.println("João,joao@email.com,30");
            writer.println("Maria,maria@email.com,25");
            writer.println("Pedro,pedro@email.com,35");
        }
        
        System.out.println("--- ANTES (Violação SRP) ---");
        CSVProcessorBefore before = new CSVProcessorBefore();
        before.processFile(testFile);
        
        System.out.println("\n--- DEPOIS (Com SRP) ---");
        CSVProcessorAfter after = new CSVProcessorAfter();
        after.processFile(testFile);
        
        System.out.println("\n✅ Benefícios:");
        System.out.println("- FileReaderService pode ser usado para ler QUALQUER arquivo");
        System.out.println("- CSVParser pode ser testado isoladamente com dados mock");
        System.out.println("- DataValidator é reutilizável em outros imports");
        System.out.println("- CustomerRepository pode mudar de SQL para NoSQL sem afetar o resto");
        System.out.println("- ReportGenerator pode gerar PDF, Excel, etc. independentemente");
        System.out.println("- Fácil adicionar novos formatos (JSON, XML) criando novos parsers");
    }
}
