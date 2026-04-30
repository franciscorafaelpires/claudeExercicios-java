/**
 * Primeiro Programa em Java
 *
 * Conceitos ensinados:
 * - Estrutura básica de um programa Java
 * - Método main (ponto de entrada)
 * - System.out.println para exibir mensagens
 *
 * Regra importante: O nome da classe DEVE ser igual ao nome do arquivo.
 * Arquivo: HelloWorld.java -> classe: HelloWorld
 */
public class HelloWorld {
    public static void main(String[] args) {
        // println adiciona uma quebra de linha no final
        System.out.println("Hello, World!");
        System.out.println("Bem-vindo ao Java!");

        // print não adiciona quebra de linha
        System.out.print("Olá ");
        System.out.print("Mundo");
        System.out.println();

        // printf permite formatação (como em C)
        String nome = "João";
        int idade = 25;
        System.out.printf("Nome: %s, Idade: %d anos%n", nome, idade);
    }
}

/**
 * SAÍDA ESPERADA:
 * Hello, World!
 * Bem-vindo ao Java!
 * Olá Mundo
 * Nome: João, Idade: 25 anos
 */
