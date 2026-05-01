# Arrays em Java

## O que são Arrays?

Arrays são estruturas de dados que armazenam múltiplos valores do mesmo tipo em uma única variável. Eles são fundamentais em programação porque permitem organizar e manipular conjuntos de dados de forma eficiente.

## Conceitos Fundamentais

- **Declaração**: Define o tipo de dados que o array armazenará
- **Instanciação**: Cria o espaço na memória para os elementos
- **Inicialização**: Atribui valores aos elementos
- **Índice**: Posição de cada elemento (começa em 0)

## Estrutura de um Array

```
┌─────────┬─────────┬─────────┬─────────┬─────────┐
│ índice: │   0     │   1     │   2     │   3     │
├─────────┼─────────┼─────────┼─────────┼─────────┤
│ valor:  │   10    │   20    │   30    │   40    │
└─────────┴─────────┴─────────┴─────────┴─────────┘
```

## Exemplos Incluídos

| Arquivo | Descrição |
|---------|-----------|
| `Exemplo01_CriacaoBasica.java` | Declaração, instância e acesso a elementos |
| `Exemplo02_TiposDeArrays.java` | Arrays de diferentes tipos (int, double, String) |
| `Exemplo03_PercorrendoArrays.java` | Loop for e for-each para percorrer arrays |
| `Exemplo04_ArraysDeObjetos.java` | Arrays com objetos personalizados |
| `Exemplo05_ArraysMultidimensionais.java` | Arrays com múltiplas dimensões |

## Como Executar

```bash
cd 05-arrays
javac Exemplo01_CriacaoBasica.java
java Exemplo01_CriacaoBasica
```

## Pontos Importantes

1. Arrays têm tamanho fixo após criação
2. Todo array inicia com valores padrão (0, null, false)
3. O acesso a índice fora dos limites causa `ArrayIndexOutOfBoundsException`
4. Use `array.length` para obter o tamanho do array