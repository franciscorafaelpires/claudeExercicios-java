# Índice de Exercícios do Claude

Este diretório contém exercícios organizados por tema para aprendizado de Java.

## Estrutura dos Exercícios

### Exercícios Básicos (já existiam)
- `01-basicos/` - Variáveis, operadores, entrada/saída
- `02-condicionais/` - if, else, switch
- `03-loopsFor/` - Loop for
- `04-loopsWhile/` - Loop while
- `05-arrays/` - Vetores
- `06-matrizes/` - Matrizes 2D
- `07-strings/` - Manipulação de strings
- `08-metodos/` - Métodos e funções
- `09-poo/` - Orientação a Objetos (iniciante, intermediário, avançado)
- `10-algoritmos/` - Algoritmos diversos

### Novos Exercícios Adicionados

| Número | Tópico | Arquivo | Conceitos Principais |
|--------|--------|---------|---------------------|
| 11 | OOP Básico | `11-oop-basics/ContaBancaria.java` | Classes, objetos, encapsulamento, getters/setters |
| 12 | Conceitos OOP | `12-oop-concepts/Calculadora.java` | Sobrecarga de métodos e construtores |
| 13 | Herança | `13-inheritance/FormasGeometricas.java` | extends, @Override, super, polimorfismo |
| 14 | Interfaces | `14-interfaces/SistemaPagamentos.java` | interface, implements, polimorfismo |
| 15 | Collections | `15-collections/GerenciadorContatos.java` | List, Set, Map, ArrayList, HashSet, HashMap |
| 16 | Exceções | `16-exceptions/GerenciadorExcecoes.java` | try-catch, throws, throw, exceções personalizadas |
| 17 | Lambda/Streams | `17-lambda-streams/ExemploLambdaStream.java` | Lambda, Stream API, Optional |

## Como Compilar e Executar

### Compilar um arquivo específico:
```bash
cd claudeExercicios
javac -d out 11-oop-basics/ContaBancaria.java
```

### Executar:
```bash
java -cp out ContaBancaria
```

### Ou executar diretamente (cada arquivo tem uma classe main):
```bash
cd claudeExercicios/11-oop-basics
javac ContaBancaria.java
java ContaBancaria
```

## Sugestão de Caminho de Aprendizado

1. **Iniciante completo**: Comece por `01-basicos` até `08-metodos`
2. **Já sabe o básico**: Vá para `09-poo` e depois `11-oop-basics`
3. **Quer aprender OOP**: Siga a ordem: 11 → 12 → 13 → 14
4. **Coleções e recursos avançados**: 15 → 16 → 17

## Dicas para o Aprendizado

1. Leia o comentário no início de cada arquivo - ele explica o objetivo
2. Execute o código e observe a saída
3. Modifique o código para experimentar
4. Tolve resolver o exercício antes de ver a solução
5. Crie seus próprios exemplos baseados nos conceitos aprendidos