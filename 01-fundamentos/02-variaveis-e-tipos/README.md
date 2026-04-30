# Variáveis e Tipos de Dados

## O que você vai aprender
- Declarar e usar variáveis
- Conhecer os tipos primitivos do Java
- Entender diferença entre tipos primitivos e referências

## Conceitos Fundamentais

### 1. Variáveis
Uma variável é um "recipiente" que armazena um valor na memória.

```java
// Sintaxe: tipo nomeDaVariavel = valorInicial;
int idade = 25;
String nome = "Maria";
double altura = 1.65;
boolean ativo = true;
```

### 2. Tipos Primitivos do Java

| Tipo | Tamanho | Descrição | Exemplo |
|------|---------|-----------|---------|
| byte | 8 bits | Números inteiros pequenos | -128 a 127 |
| short | 16 bits | Números inteiros | -32.768 a 32.767 |
| **int** | 32 bits | Números inteiros (mais usado) | -2bi a 2bi |
| long | 64 bits | Números inteiros grandes | valores muito grandes |
| float | 32 bits | Números decimais (precisão simples) | 3.14f |
| **double** | 64 bits | Números decimais (mais usado) | 3.141592653 |
| **char** | 16 bits | Um caractere Unicode | 'A', 'ç', '\n' |
| **boolean** | 1 bit | true ou false | true, false |

### 3. Tipo String (Referência)
```java
String texto = "Olá, Java!";  // String não é primitivo, é um objeto
```

### 4. Regras para Nomes de Variáveis
- Podem conter letras, números, `_` e `$`
- Não podem começar com número
- Não podem ser palavras reservadas (class, if, for, etc.)
- Convenção Java: camelCase (`nomeCompleto`, `idadeUsuario`)

### 5. Inferência de Tipo com var (Java 10+)
```java
var numero = 10;        // Java infere que é int
var texto = "Olá";      // Java infere que é String
var decimal = 3.14;      // Java infere que é double
```

## Compilando e Executando
```bash
javac VariaveisETipos.java
java VariaveisETipos
```
