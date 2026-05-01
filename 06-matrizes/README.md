# Matrizes em Java

## O que são Matrizes?

Matrizes são arrays multidimensionais - especialmente arrays 2D que podem ser visualizados como tabelas com linhas e colunas. São essenciais para representar dados tabulares, grids, imagens e muito mais.

## Conceitos Fundamentais

- **Linha**: Posição horizontal (primeiro índice)
- **Coluna**: Posição vertical (segundo índice)
- **Elemento**: Valor em uma posição específica [linha][coluna]

## Estrutura de uma Matriz 3x3

```
         Colunas
         0   1   2
       ┌───┬───┬───┐
L  0  │ 1 │ 2 │ 3 │
i  1  │ 4 │ 5 │ 6 │
n  2  │ 7 │ 8 │ 9 │
h       └───┴───┘
a
s
```

## Exemplos Incluídos

| Arquivo | Descrição |
|---------|-----------|
| `Exemplo01_CriacaoMatrizes.java` | Criação e manipulação básica de matrizes |
| `Exemplo02_PercorrerMatrizes.java` | Diferentes formas de percorrer matrizes |
| `Exemplo03_OperacoesMatrizes.java` | Soma, subtração, multiplicação escalar |
| `Exemplo04_MatrizTransposta.java` | Criar e verificar matrizes transpostas |
| `Exemplo05_BuscaMatriz.java` | Buscar elementos e linhas em matrizes |

## Como Executar

```bash
cd 06-matrizes
javac Exemplo01_CriacaoMatrizes.java
java Exemplo01_CriacaoMatrizes
```

## Pontos Importantes

1. Use dois loops aninhados para percorrer matrizes
2. `matriz.length` retorna o número de linhas
3. `matriz[0].length` retorna o número de colunas
4. Matrizes podem ser irregulares (cada linha com tamanho diferente)