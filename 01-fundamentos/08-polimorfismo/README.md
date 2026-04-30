# Polimorfismo em Java

## O que você vai aprender
- O que é polimorfismo
- Polimorfismo em tempo de execução (override)
- Polimorfismo em tempo de compilação (overload)
- Como usar interfaces para polimorfismo
- instanceof e casting

## Conceitos Fundamentais

### 1. O que é Polimorfismo?
**Poli** = muitas | **Morfos** = formas

Uma mesma referência pode apontar para objetos de classes diferentes, e cada objeto executa seu próprio comportamento.

### 2. Tipos de Polimorfismo

| Tipo | Quando? | Como? | Exemplo |
|------|----------|-------|---------|
| **Runtime (sobrescrita)** | Execução | `@Override` | `animal.emitirSom()` |
| **Compile-time (sobrecarga)** | Compilação | Mesmo nome, parâmetros diferentes | `somar(int, int)` vs `somar(double, double)` |

### 3. Polimorfismo com Herança (Runtime)
```java
class Animal {
    void emitirSom() { }
}

class Cachorro extends Animal {
    @Override
    void emitirSom() { System.out.println("Au Au!"); }
}

class Gato extends Animal {
    @Override
    void emitirSom() { System.out.println("Miau!"); }
}

//同一 références pode指向不同对象
Animal[] animais = {new Cachorro(), new Gato()};
for (Animal a : animais) {
    a.emitirSom();  // Cada um faz o seu!
}
```

### 4. instanceof e Casting

```java
Funcionario f = new Gerente();

// Verificar tipo
if (f instanceof Gerente) {
    // Downcast: transformar Funcionario em Gerente
    Gerente g = (Gerente) f;
    g.gerenciar();  // Agora posso usar métodos de Gerente
}

// Casting direto (se tiver certeza do tipo)
// Gerente g = (Gerente) f;
```

### 5. Regras Importantes
- **instanceof** retorna `true` se o objeto é daquela classe ou de uma subclasse
- **Downcast** (Filho) só funciona se o objeto realmente for daquele tipo
- **Upcast** (Pai) é sempre seguro e implícito

## Analogia do Mundo Real
Um controle remoto universal (a referência) que pode controlar TV, DVD, ou receiver (os objetos). O botão "ligar" faz cada dispositivo ligar do seu jeito.

## Exercícios Propostos
1. Crie um sistema de formas geométricas com polimorfismo
2. Crie um sistema de pagáveis com funcionários e fornecedores
3. Practice: implemente o exercício do arquivo `Polimorfismo.java`
