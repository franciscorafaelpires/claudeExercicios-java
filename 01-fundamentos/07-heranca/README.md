# Herança em Java

## O que você vai aprender
- O que é herança e por que usar
- Como criar classes filhas (subclasses)
- A palavra-chave `extends`
- O método `super()` para chamar o construtor pai
- Sobrescrita de métodos (@Override)
- Classificação: extends vs implements

## Conceitos Fundamentais

### 1. O que é Herança?
Herança permite que uma classe herde atributos e métodos de outra classe. Isso promove **reutilização de código** e **hierarquia**.

```
    Animal (classe pai/superclasse)
       │
       ├── Cachorro (filho/subclasse)
       ├── Gato (filho/subclasse)
       └── Pássaro (filho/subclasse)
```

### 2. Sintaxe Básica
```java
// Classe pai
class Animal {
    String nome;
    void comer() { }
}

// Classe filha - usa "extends"
class Cachorro extends Animal {
    void latir() { }  // Método específico do Cachorro
}
```

### 3. A palavra-chave `super`
- `super()` - chama o construtor da classe pai
- `super.atributo` - acessa atributo do pai
- `super.metodo()` - chama método do pai

### 4. Sobrescrita de Métodos (@Override)
A classe filha pode redefinir um método do pai:
```java
class Animal {
    void emitirSom() {
        System.out.println("Som genérico");
    }
}

class Cachorro extends Animal {
    @Override
    void emitirSom() {
        System.out.println("Au Au!");
    }
}
```

### 5. Regras Importantes
- Java **não permite herança múltipla** (uma classe só pode ter um pai)
- Campos `static` não são herdados
- Construtores não são herdados, mas podem ser chamados com `super()`
- Classe final (`final class`) não pode ser estendida

## Analogia do Mundo Real
```
         Veículo
        /       \
    Carro      Moto
      |
   Esportivo
```
- `Veiculo` tem o que é comum a todos (cor, velocidade)
- `Carro` herda de `Veiculo`, adiciona nº de portas
- `Esportivo` herda de `Carro`, adiciona turbo

## Exercícios Propostos
1. Crie uma hierarquia: `Funcionario` → `Gerente` → `GerenteDeProjetos`
2. Crie uma hierarquia: `FormaGeometrica` → `Circulo` e `Retangulo`
3. Practice: implemente o exercício do arquivo `Heranca.java`
