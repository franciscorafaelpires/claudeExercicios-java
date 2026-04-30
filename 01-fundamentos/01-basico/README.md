# Básicos de Java

## O que você vai aprender
- Como criar o primeiro programa Java
- Entender o método `main`
- Usar `System.out.println()` para exibir mensagens

## Conceitos Fundamentais

### 1. Estrutura de um Programa Java
Todo programa Java precisa de:
- Uma **classe** (que é o molde do programa)
- Um método **main** (que é o ponto de entrada, onde tudo começa)

### 2. Regras Importantes
- O nome da classe DEVE ser igual ao nome do arquivo
- `HelloWorld.java` → classe `HelloWorld`
- Java é **case-sensitive** (difere maiúsculas de minúsculas)
- Todo statement deve terminar com `;`

### 3. O Método main
```java
public static void main(String[] args) {
    // Seu código aqui
}
```
- `public` - pode ser acessado de fora
- `static` - pertence à classe, não a um objeto
- `void` - não retorna nada
- `String[] args` - parâmetros de linha de comando

### 4. Exibindo Resultados
```java
System.out.println("texto");  // Com quebra de linha
System.out.print("texto");     // Sem quebra de linha
System.out.printf("formato", arg1, arg2);  // Formatado (como C)
```

## Compilando e Executando

```bash
javac HelloWorld.java   # Compila -> gera HelloWorld.class
java HelloWorld         # Executa a classe
```

## Exercício
Tente modificar o HelloWorld.java para exibir seu nome e cidade natal.
