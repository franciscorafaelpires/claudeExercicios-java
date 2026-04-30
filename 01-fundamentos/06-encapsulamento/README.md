# Encapsulamento

## O que você vai aprender
- Modificadores de acesso (private, public, protected)
- Para que servem getters e setters
- Validação através de métodos

## Conceitos Fundamentais

### 1. Modificadores de Acesso

| Modificador | Mesma Classe | Mesmo Pacote | Subclasse | Outro Pacote |
|-------------|--------------|---------------|-----------|--------------|
| **private** | ✅ | ❌ | ❌ | ❌ |
| **default** (sem nada) | ✅ | ✅ | ❌ | ❌ |
| **protected** | ✅ | ✅ | ✅ | ❌ |
| **public** | ✅ | ✅ | ✅ | ✅ |

### 2. Por que usar encapsulamento?

**SEM encapsulamento (ruim):**
```java
class ContaBancaria {
    public double saldo;  // QUALQUER um pode modificar!
}
// ...
conta.saldo = -1000000;  // Saldo negativo? Agora é possível!
```

**COM encapsulamento (bom):**
```java
class ContaBancaria {
    private double saldo;  // Só a própria classe modifica

    public void depositar(double valor) {
        if (valor > 0) {  // Validação!
            saldo += valor;
        }
    }
}
// ...
conta.depositar(-100);  // Não faz nada (valor inválido)
```

### 3. Getters e Setters

```java
class Produto {
    private String nome;
    private double preco;

    // GETTER - Para LER o valor
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    // SETTER - Para MODIFICAR o valor (com validação)
    public void setNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        }
    }
}
```

### 4. Benefícios do Encapsulamento

1. **Proteção de dados** - Não permite valores inválidos
2. **Ocultação de implementação** - Detalhes internos ficam escondidos
3. **Flexibilidade** - Pode mudar como algo funciona internamente sem afetar o código que usa
4. **Manutenção** - Validações em um único lugar

## Exercício
Crie uma classe `Aluno` com:
- Atributos: nome, nota1, nota2 (privados)
- Getters e setters (com validação: nota entre 0 e 10)
- Método `calcularMedia()` que retorna a média das notas
