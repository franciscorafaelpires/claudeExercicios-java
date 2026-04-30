# Princípios SOLID - Guia Completo com Exemplos

Bem-vindo ao módulo de **SOLID**! Este diretório contém exemplos práticos e detalhados de cada um dos 5 princípios da orientação a objetos.

---

## O que é SOLID?

**SOLID** é um acrônimo para 5 princípios de design de software que ajudam a criar código mais:
- ✅ **Manutenível** - Fácil de entender e modificar
- ✅ **Escalável** - Cresce sem se tornar caótico
- ✅ **Testável** - Fácil de escrever testes unitários
- ✅ **Reutilizável** - Componentes podem ser usados em outros contextos

Os princípios foram introduzidos por **Robert C. Martin (Uncle Bob)** e popularizados por Michael Feathers.

---

## 📚 Os 5 Princípios

| Princípio | Letra | Significado | Diretório |
|-----------|-------|-------------|-----------|
| **SRP** | S | Single Responsibility Principle | `S-SingleResponsibility/` |
| **OCP** | O | Open/Closed Principle | `O-OpenClosed/` |
| **LSP** | L | Liskov Substitution Principle | `L-LiskovSubstitution/` |
| **ISP** | I | Interface Segregation Principle | `I-InterfaceSegregation/` |
| **DIP** | D | Dependency Inversion Principle | `D-DependencyInversion/` |

---

## 📋 Resumo dos Princípios

### 1. SRP - Single Responsibility Principle

> **"Uma classe deve ter apenas uma razão para mudar."**

Cada classe deve ter **uma única responsabilidade**. Se uma classe faz múltiplas coisas, ela se torna difícil de manter, testar e reutilizar.

**Exemplos incluídos:**
- Sistema de Usuário (User)
- Sistema de Relatórios (Report)
- E-commerce (Order)
- Funcionários (Employee)
- Biblioteca (Library)
- Conta Bancária (BankAccount)
- Produtos (Product)
- Faturamento (Invoice)

📁 **Arquivos:** `S-SingleResponsibility/`

---

### 2. OCP - Open/Closed Principle

> **"Entidades de software devem estar abertas para extensão, mas fechadas para modificação."**

Você deve poder adicionar **novas funcionalidades** sem precisar modificar o código existente. Use polimorfismo e interfaces para alcançar isso.

**Exemplos incluídos:**
- Sistema de Pagamentos (Payment)
- Sistema de Relatórios (ReportGenerator)
- Sistema de Seguros (InsuranceCalculator)
- Sistema de Notificações (NotificationSender)
- Sistema de Descontos (DiscountCalculator)
- Sistema de Fretes (ShippingCalculator)

📁 **Arquivos:** `O-OpenClosed/`

---

### 3. LSP - Liskov Substitution Principle

> **"Objetos de uma classe derivada devem ser substituíveis por objetos da classe base sem quebrar o programa."**

Se uma classe `B` herda de `A`, você deve poder usar `B` no lugar de `A` sem que o programa se comporte de maneira inesperada.

**Exemplos incluídos:**
- Formas Geométricas (Rectangle/Square)
- Sistema de Aves (Bird/Eagle/Penguin)
- Sistema de Veículos (Car/Motorcycle)
- Sistema de Funcionários (Employee/Manager/Intern)
- Sistema de Armazenamento (Storage)
- Sistema de Impressão (Printer)

📁 **Arquivos:** `L-LiskovSubstitution/`

---

### 4. ISP - Interface Segregation Principle

> **"Clientes não devem ser forçados a depender de interfaces que não usam."**

Em vez de uma interface "gorda", prefira **múltiplas interfaces específicas**. Classes devem implementar apenas os métodos que realmente usam.

**Exemplos incluídos:**
- Trabalhadores (Worker)
- Dispositivos (SmartDevice)
- Animais (Animal)
- Veículos (Vehicle)
- Usuários (User)
- Pagamentos (PaymentProcessor)
- Eletrodomésticos (Appliance)

📁 **Arquivos:** `I-InterfaceSegregation/`

---

### 5. DIP - Dependency Inversion Principle

> **"Módulos de alto nível não devem depender de módulos de baixo nível. Ambos devem depender de abstrações."**

Dependa de **interfaces**, não de classes concretas. Use **injeção de dependência** para alcançar isso.

**Exemplos incluídos:**
- Conexão de Banco de Dados (DbConnection)
- Sistema de Mensagens (MessageService)
- Sistema de Autenticação (AuthenticationManager)
- Sistema de Pedidos (OrderService)
- Sistema de Relatórios (ReportGenerator)
- Sistema de Cache (CacheService)
- Sistema de Logging (LoggerManager)

📁 **Arquivos:** `D-DependencyInversion/`

---

## 🎯 Como Usar Este Material

### Estrutura de Cada Exemplo

Cada princípio tem múltiplos exemplos no formato **Before/After**:

```
ExemploBefore.java   → ❌ Código violando o princípio
ExemploAfter.java    → ✅ Código aplicando o princípio
```

### Passo a Passo para Estudo

1. **Leia o código "Before"** - Entenda o problema
2. **Identifique a violação** - Por que este código é ruim?
3. **Leia o código "After"** - Veja a solução
4. **Compare as diferenças** - O que mudou?
5. **Execute os exemplos** - Compile e rode ambos
6. **Reflexão** - Como aplicar no seu código?

### Compilando e Executando

```bash
# Navegue até o diretório do princípio
cd 11-solid/S-SingleResponsibility/

# Compile
javac OrderAfter.java

# Execute
java OrderAfter
```

---

## 📊 Comparação Rápida

| Antes (Violação) | Depois (Aplicado) |
|------------------|-------------------|
| Classes grandes e complexas | Classes pequenas e focadas |
| Dificil de testar | Fácil de testar |
| Acoplamento forte | Baixo acoplamento |
| Frágil a mudanças | Resiliente a mudanças |
| Difícil reutilização | Alta reutilização |
| Muitas dependências | Dependências mínimas |

---

## 🧠 Dicas de Aprendizado

### Para Identificar Violações

1. **Classes com muitos métodos** (> 10-15 métodos)
2. **Muitos imports** em um arquivo
3. **Nomes compostos** como `UserManagerAndRepository`
4. **Comentários explicando múltiplas funcionalidades**
5. **Diferentes times modificam o mesmo arquivo**

### Para Aplicar SOLID

1. **Comece pequeno** - Refatore uma classe de cada vez
2. **Use testes** - Garanta que o comportamento não mudou
3. **Extraia interfaces** - Separe comportamentos
4. **Injeta dependências** - Não crie dependências dentro da classe
5. **Pense em responsabilidades** - Cada classe faz UMA coisa

---

## 📖 Recursos Adicionais

### Livros Recomendados
- **Clean Code** - Robert C. Martin
- **Head First Design Patterns** - Eric Freeman
- **Refactoring** - Martin Fowler

### Links Úteis
- [SOLID Principles by Robert C. Martin](https://www.youtube.com/watch?v=TMuno5RZNeE)
- [SOLID: The First 5 Principles of Object Oriented Design](https://www.digitalocean.com/community/conceptual_articles/s-o-l-i-d-the-first-five-principles-of-object-oriented-design)

---

## 🚀 Próximos Passos

Depois de dominar SOLID, explore:

1. **Design Patterns** - Veja a pasta `12-design-patterns/`
2. **Refatoração** - Pratique em código legado
3. **Code Reviews** - Identifique violações em PRs
4. **Projetos Reais** - Aplique em seus projetos

---

## 📝 Exercícios Práticos

Para cada princípio, tente:

1. **Identificar** violações no seu código atual
2. **Refatorar** um exemplo antes de olhar a solução
3. **Criar** seus próprios exemplos
4. **Explicar** o princípio para outra pessoa

---

## ✅ Checklist de Aprendizado

Marque quando dominar cada princípio:

- [ ] **SRP** - Consigo identificar classes com múltiplas responsabilidades
- [ ] **OCP** - Consigo estender código sem modificar o existente
- [ ] **LSP** - Consigo criar hierarquias de herança corretas
- [ ] **ISP** - Consigo criar interfaces específicas e coesas
- [ ] **DIP** - Consigo inverter dependências usando interfaces

---

**Bons estudos! 🎉**
