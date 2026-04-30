# Conceitos de Orientação a Objetos - Básico

## O que você vai aprender
- O que é uma Classe e um Objeto
- Diferença entre atributos e métodos
- Para que serve um Construtor

## Conceitos Fundamentais

### 1. Classe vs Objeto

| Conceito | Definição | Analogía |
|----------|-----------|----------|
| **Classe** | Molde/blueprint que define estrutura | "A receita do bolo" |
| **Objeto** | Instância concreta da classe | "O bolo feito pela receita" |

### 2. Componentes de uma Classe

```java
class NomeDaClasse {
    // ATRIBUTOS (estado) - O que o objeto TEM
    tipo nomeAtributo;

    // CONSTRUTORES - Como criar o objeto
    NomeDaClasse(parametros) { }

    // MÉTODOS (comportamento) - O que o objeto FAZ
    tipo nomeMetodo(parametros) { }
}
```

### 3. Construtores
O construtor é chamado quando criamos um objeto com `new`:

```java
Pessoa p = new Pessoa("João", 30);
//     ↑
// new + construtor chama aqui
```

**Tipos de Construtores:**
- **Com parâmetros**: Inicializa com valores específicos
- **Padrão (sem parâmetros)**: Inicializa com valores default

### 4. A palavra-chave `this`
Refere-se ao objeto atual:

```java
public Pessoa(String nome, int idade) {
    this.nome = nome;    // this.nome = atributo
    this.idade = idade; // nome = parâmetro
}
```

## Exercício Proposto
Crie uma classe `Carro` com:
- Atributos: marca, modelo, ano, preco
- Método: `exibirInfo()` que mostra todos os dados
- Método: `aplicarDesconto(double percentual)`

Compile e execute!
