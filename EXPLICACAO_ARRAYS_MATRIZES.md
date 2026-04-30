# Arrays e Matrizes em Java

## O Que São Arrays?

**Array** (ou vetor) é uma estrutura de dados que armazena múltiplos valores do **mesmo tipo** em uma única variável. Cada valor é acessado por um **índice** (posição).

### Características:
- **Tamanho fixo**: definido na criação, não pode ser alterado
- **Índices começam em 0**: primeiro elemento é `array[0]`
- **Tipos homogêneos**: todos os elementos devem ser do mesmo tipo
- **Acesso rápido**: acesso direto a qualquer posição em O(1)

### Sintaxe:
```java
// Declaração
int[] numeros;
String[] nomes;

// Criação
numeros = new int[5];  // array de 5 inteiros

// Declaração + criação
int[] idades = new int[10];

// Com valores iniciais
int[] notas = {7, 8, 9, 6, 10};

// Acesso
int primeiraNota = notas[0];  // 7
notas[2] = 9;  // modifica a posição 2
```

---

## O Que São Matrizes?

**Matriz** é um array **bidimensional** (ou multidimensional). Pense como uma **tabela** com linhas e colunas.

### Características:
- **Duas dimensões**: linhas e colunas
- **Acesso por dois índices**: `matriz[linha][coluna]`
- **Pode ser vista como "array de arrays"**

### Sintaxe:
```java
// Declaração e criação
int[][] matriz = new int[3][3];  // 3 linhas x 3 colunas

// Com valores iniciais
int[][] tabuleiro = {
    {1, 0, 1},
    {0, 1, 0},
    {1, 0, 1}
};

// Acesso
int valor = tabuleiro[0][0];  // primeira linha, primeira coluna
tabuleiro[1][2] = 5;  // modifica linha 1, coluna 2

// Percorrendo com loops
for (int i = 0; i < matriz.length; i++) {
    for (int j = 0; j < matriz[i].length; j++) {
        System.out.println(matriz[i][j]);
    }
}
```

---

## Por Que São Usados?

### 1. **Organização de Dados**
Em vez de criar 10 variáveis separadas:
```java
// ❌ Ruim
int nota1, nota2, nota3, nota4, nota5;

// ✅ Bom
int[] notas = new int[5];
```

### 2. **Processamento em Loop**
Facilita iterar sobre coleções de dados:
```java
int[] numeros = {1, 2, 3, 4, 5};
int soma = 0;
for (int num : numeros) {
    soma += num;
}
```

### 3. **Representação de Estruturas**
- **Arrays**: listas, sequências, coleções lineares
- **Matrizes**: tabelas, grids, tabuleiros, imagens, mapas

### 4. **Algoritmos e Estruturas Complexas**
- Ordenação e busca
- Manipulação de imagens (pixels em matriz)
- Jogos (tabuleiro = matriz)
- Dados tabulares (planilhas)

---

## Exemplos Práticos

### Array - Lista de Notas
```java
double[] notas = {7.5, 8.0, 6.5, 9.0};
double media = 0;
for (double nota : notas) {
    media += nota;
}
media /= notas.length;
System.out.println("Média: " + media);
```

### Matriz - Tabuleiro de Jogo da Velha
```java
char[][] tabuleiro = {
    {'X', 'O', 'X'},
    {'O', 'X', 'O'},
    {'X', 'O', 'X'}
};

// Verificar posição
if (tabuleiro[1][1] == 'X') {
    System.out.println("Posição ocupada por X");
}
```

### Matriz - Tabela de Multiplicação
```java
int[][] tabela = new int[10][10];
for (int i = 0; i < 10; i++) {
    for (int j = 0; j < 10; j++) {
        tabela[i][j] = (i + 1) * (j + 1);
    }
}
```

---

## Exercícios Disponíveis

Nesta pasta você encontra:

### Arrays (`05-arrays/`):
- `CopiarArray.java` - Copiar elementos entre arrays
- `MesclarArrays.java` - Juntar dois arrays
- `InverterArray.java` - Inverter ordem dos elementos
- `BuscaEmArrays.java` - Buscar elementos
- `MinMaxMedia.java` - Encontrar valores e calcular média
- `OrdenacaoArrays.java` - Algoritmos de ordenação

### Matrizes (`06-matrizes/`):
- `CriarMatriz.java` - Criar e preencher matrizes
- `OperacoesMatrizes.java` - Soma, subtração
- `MultiplicarMatrizes.java` - Multiplicação de matrizes
- `BuscaMatriz.java` - Buscar elementos na matriz
- `JogoVelha.java` - Jogo da velha usando matriz
- `Sudoku.java` - Validação de Sudoku

---

## Diferenças Chave

| Array | Matriz |
|-------|--------|
| 1 dimensão | 2+ dimensões |
| `array[i]` | `matriz[i][j]` |
| Lista linear | Tabela/grid |
| Ex: lista de nomes | Ex: tabuleiro, planilha |

---

## Próximos Passos

1. Estude os exemplos na pasta `05-arrays/`
2. Pratique com `06-matrizes/`
3. Compile e execute os exercícios:
   ```bash
   cd claudeExercicios/05-arrays
   javac CopiarArray.java
   java CopiarArray
   ```
