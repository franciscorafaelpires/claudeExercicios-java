# Princípio da Responsabilidade Única (SRP - Single Responsibility Principle)

## O que é?

> **"Uma classe deve ter apenas uma razão para mudar."**

Isso significa que cada classe deve ter **apenas uma responsabilidade** ou motivo para ser modificada. Se uma classe faz múltiplas coisas, ela se torna:
- Difícil de manter
- Difícil de testar
- Frágil a mudanças
- Difícil de reutilizar

---

## Exemplo 1: Sistema de Usuário

### ❌ ANTES (Violando SRP)

```java
public class UserBefore {
    private String name;
    private String email;
    
    // Métodos de acesso aos dados ✓
    public String getName() { return name; }
    public String getEmail() { return email; }
    
    // ❌ VIOLAÇÃO: Persistência não é responsabilidade da entidade User
    public void saveToDatabase() {
        System.out.println("Saving user " + name + " to database...");
    }
}
```

**Problemas:**
- A classe `User` tem 2 responsabilidades: gerenciar dados do usuário E persistir no banco
- Se mudar o banco de dados, precisa modificar a classe `User`
- Se mudar a estrutura do usuário, também precisa modificar
- Difícil de testar isoladamente

### ✅ DEPOIS (Aplicando SRP)

```java
class User {
    private String name;
    private String email;
    
    // Apenas gerencia dados do usuário
    public String getName() { return name; }
    public String getEmail() { return email; }
}

class UserRepository {
    // Única responsabilidade: persistência
    public void save(User user) {
        System.out.println("Saving user " + user.getName() + " to database...");
    }
}
```

**Benefícios:**
- `User` só muda se a estrutura dos dados mudar
- `UserRepository` só muda se a persistência mudar
- Cada classe é mais fácil de testar
- Código mais organizado e manutenível

---

## Exemplo 2: Sistema de Relatórios

### ❌ ANTES (Violando SRP)

A classe `ReportBefore` faz TUDO:
1. Gerar conteúdo
2. Formatador PDF
3. Formatador HTML
4. Salvar em arquivo
5. Enviar por email
6. Imprimir

```java
public class ReportBefore {
    // 6 responsabilidades diferentes = 6 motivos para mudar!
    public String generateContent() { ... }
    public String formatToPDF() { ... }
    public String formatToHTML() { ... }
    public void saveToFile(String filename) { ... }
    public void sendEmail(String recipient) { ... }
    public void print() { ... }
}
```

### ✅ DEPOIS (Aplicando SRP)

Cada responsabilidade em sua própria classe:

```java
class Report { /* Apenas dados */ }
class ReportContentGenerator { /* Gera conteúdo */ }
class PdfFormatter { /* Formata para PDF */ }
class HtmlFormatter { /* Formata para HTML */ }
class ReportRepository { /* Salva em arquivo */ }
class EmailService { /* Envia email */ }
class PrinterService { /* Imprime */ }
```

**Benefícios:**
- Posso trocar o formatador PDF sem afetar o HTML
- Posso adicionar novo formato (JSON, XML) sem mexer nas outras classes
- Cada classe é pequena e focada
- Fácil de testar cada componente isoladamente

---

## Exemplo 3: E-commerce

### ❌ ANTES (Violando SRP)

```java
public class OrderBefore {
    // 8 responsabilidades = 8 motivos para mudar!
    public void addItem() { ... }           // Gerencia itens
    public double calculateTax() { ... }    // Calcula impostos
    public double calculateDiscount() { ... }// Calcula descontos
    public boolean validate() { ... }       // Valida regras
    public boolean processPayment() { ... } // Processa pagamento
    public void generateInvoice() { ... }   // Gera nota fiscal
    public void sendConfirmationEmail() { ... } // Envia email
    public void updateStock() { ... }       // Atualiza estoque
}
```

### ✅ DEPOIS (Aplicando SRP)

```java
class Order { /* Dados do pedido */ }
class TaxCalculator { /* Calcula impostos */ }
class DiscountCalculator { /* Calcula descontos */ }
class OrderValidator { /* Valida regras */ }
class PaymentProcessor { /* Processa pagamento */ }
class InvoiceGenerator { /* Gera nota fiscal */ }
class NotificationService { /* Envia notificações */ }
class StockManager { /* Gerencia estoque */ }
```

---

## Como Identificar Violações do SRP?

Faça estas perguntas sobre sua classe:

1. **A classe tem mais de um "verbo" no nome?**
   - ❌ `UserManagerAndRepository`
   - ✅ `UserManager` ou `UserRepository`

2. **Existem métodos que poderiam estar em classes separadas?**
   - ❌ `save()`, `sendEmail()`, `print()` na mesma classe de dados
   - ✅ Cada um em sua própria classe

3. **Diferentes partes da equipe modificam a classe por motivos diferentes?**
   - Se o time de banco de dados e o time de regras de negócio mexem na mesma classe, é sinal de violação

4. **A classe tem muitas dependências?**
   - Muitas imports podem indicar muitas responsabilidades

---

## Vantagens do SRP

✅ **Código mais fácil de entender** - Classes pequenas e focadas  
✅ **Mais fácil de testar** - Testes unitários específicos  
✅ **Menos acoplamento** - Mudanças em uma área não afetam outras  
✅ **Mais reutilizável** - Classes específicas podem ser usadas em outros contextos  
✅ **Manutenção simplificada** - Sabemos exatamente onde mexer  

---

## Exercício Prático

Analise o código abaixo e identifique as violações do SRP:

```java
public class CustomerService {
    private List<Customer> customers;
    
    public void addCustomer(Customer c) { ... }
    public Customer findCustomer(int id) { ... }
    public void saveToDatabase() { ... }
    public void sendWelcomeEmail(Customer c) { ... }
    public double calculateTotalSales(Customer c) { ... }
    public void generateReport() { ... }
    public void printInvoice(Customer c) { ... }
}
```

**Quantas responsabilidades você identificou?**  
**Como refatoraria?**

---

## Próximos Passos

Depois de dominar o SRP, continue com os outros princípios SOLID:
- **O** - Open/Closed Principle (Aberto/Fechado)
- **L** - Liskov Substitution Principle (Substituição de Liskov)
- **I** - Interface Segregation Principle (Segregação de Interfaces)
- **D** - Dependency Inversion Principle (Inversão de Dependência)
