# Strings em Java

## O que são Strings?

Strings em Java são objetos que representam sequências de caracteres. Diferente de linguagens como C, strings em Java são objetos (não arrays de caracteres), o que significa que possuem métodos poderosos para manipulação.

## Características Importantes

- **Imutáveis**: Uma vez criadas, strings não podem ser alteradas
- **Pool de strings**: Strings literais são reutilizadas para economia de memória
- **Muitos métodos**: Java fornece vasta biblioteca para manipulação

## Conceitos Fundamentais

```java
String texto = "Olá, Mundo!";
// texto é um objeto, não um array de chars
```

## Métodos Mais Importantes

| Método | Descrição |
|--------|-----------|
| `length()` | Retorna o número de caracteres |
| `charAt(i)` | Retorna o caractere na posição i |
| `substring()` | Extrai parte da string |
| `indexOf()` | Encontra posição de caractere/texto |
| `toUpperCase()` | Converte para maiúsculas |
| `toLowerCase()` | Converte para minúsculas |
| `trim()` | Remove espaços em branco |
| `split()` | Divide a string em array |
| `replace()` | Substitui caracteres/texto |

## Exemplos Incluídos

| Arquivo | Descrição |
|---------|-----------|
| `Exemplo01_CriacaoString.java` | Diferentes formas de criar strings |
| `Exemplo02_MetodosBasicos.java` | Métodos mais comuns explicados |
| `Exemplo03_StringBuilder.java` | String mutável para concatenações |
| `Exemplo04_ManipulacaoTexto.java` | Substring, split, replace |
| `Exemplo05_ComparacaoStrings.java` | equals, compareTo, == vs equals |

## Como Executar

```bash
cd 07-strings
javac Exemplo01_CriacaoString.java
java Exemplo01_CriacaoString
```

## Pontos Importantes

1. Use `equals()` para comparar conteúdo, não `==`
2. Use `StringBuilder` para muitas concatenações
3. Strings são imutáveis - cada "modificação" cria nova string
4.Métodos como `trim()`, `toLowerCase()` retornam novas strings