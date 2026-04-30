# Classes Abstratas em Java

## O que você vai aprender
- O que é uma classe abstrata
- Como criar métodos abstratos
- Diferença entre classe abstrata e interface
- Quando usar classe abstrata

## Conceitos Fundamentais

### 1. O que é Classe Abstrata?
Uma classe que **não pode ser instanciada** diretamente. Serve como "molde" para outras classes.

```java
// Não pode fazer: new Animal()
// Só pode fazer: new Cachorro(), new Gato()
abstract class Animal {
    String nome;
    abstract void emitirSom();  // Sem implementação
}
```

### 2. Métodos Abstratos
Método sem corpo - **obrigatório** implementar nas subclasses.

```java
abstract class Animal {
    abstract void emitirSom();  // Sem corpo, sem {}
}
```

### 3. Regras Importantes

| Regra | Descrição |
|-------|-----------|
| `abstract class` | Não pode ser instanciada |
| `abstract method` | Não tem corpo, deve ser sobrescrito |
| Pode ter métodos concretos | Com implementação normal |
| Pode ter construtores | Para subclasses usarem via `super()` |
| Só pode ter **uma** classe pai | Java não permite herança múltipla |

### 4. Classe Abstrata vs Interface

| Aspecto | Classe Abstrata | Interface |
|---------|-----------------|-----------|
| Instanciar | ❌ Não | ❌ Não |
| Métodos abstratos | Pode ter | Todos são abstratos por padrão |
| Métodos concretos | Pode ter | Default methods (JDK 8+) |
| Herança | Só uma | Pode implementar várias |
| Campos | Qualquer tipo | Só `static final` |

### 5. Quando usar Classe Abstrata?
- Quando há uma **hierarquia natural** (Animal → Cachorro/Gato)
- Quando há código **compartilhado** entre subclasses
- Quando precisa de **construtores**
- Para criar um "molde" que não deve ser usado diretamente

## Analogia do Mundo Real
```
    Veículo (abstrato) - "Não existe um veículo genérico"
       │
       ├── Carro (concreto) - "Pode criar um carro"
       └── Moto (concreto) - "Pode criar uma moto"
```

## Exercícios Propostos
1. Crie um sistema de veículos com `VeiculoAbstrato` → `Carro`, `Moto`
2. Crie um sistema de formas com `Forma` → `Circulo`, `Retangulo`
3. Practice: implemente o exercício do arquivo `ClassesAbstratas.java`
