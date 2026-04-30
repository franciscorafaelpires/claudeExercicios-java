/**
 * Exercício: Queue e Stack (Fila e Pilha)
 *
 * CONCEITOS APRENDIDOS:
 * - Queue: FIFO (First In, First Out)
 * - Stack: LIFO (Last In, First Out)
 * - Deque: combina ambas as operações
 * - Métodos específicos
 *
 * INSTRUCOES:
 * 1. Compile: javac QueueStack.java
 * 2. Execute: java QueueStack
 */

import java.util.*;

public class QueueStack {
    public static void main(String[] args) {
        System.out.println("=== Queue e Stack ===\n");

        // ================================================
        // QUEUE (FILA) - FIFO
        // ================================================
        System.out.println("--- Queue (FIFO) ---");
        Queue<String> fila = new LinkedList<>();
        fila.add("Primeiro");
        fila.add("Segundo");
        fila.add("Terceiro");
        System.out.println("Fila: " + fila);

        System.out.println("peek(): " + fila.peek()); // Olha o primeiro
        System.out.println("size(): " + fila.size());

        System.out.println("remove(): " + fila.remove()); // Remove o primeiro
        System.out.println("Fila após remove: " + fila);

        // ================================================
        // STACK (PILHA) - LIFO
        // ================================================
        System.out.println("\n--- Stack (LIFO) ---");
        Stack<String> pilha = new Stack<>();
        pilha.push("Primeiro");
        pilha.push("Segundo");
        pilha.push("Terceiro");
        System.out.println("Pilha: " + pilha);

        System.out.println("peek(): " + pilha.peek()); // Olha o topo
        System.out.println("size(): " + pilha.size());

        System.out.println("pop(): " + pilha.pop()); // Remove o topo
        System.out.println("Pilha após pop: " + pilha);

        // ================================================
        // DEQUE (ambos)
        // ================================================
        System.out.println("\n--- Deque ---");
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("A");
        deque.addLast("B");
        deque.addLast("C");
        System.out.println("Deque: " + deque);

        System.out.println("peekFirst(): " + deque.peekFirst());
        System.out.println("peekLast(): " + deque.peekLast());

        System.out.println("removeFirst(): " + deque.removeFirst());
        System.out.println("removeLast(): " + deque.removeLast());
        System.out.println("Deque final: " + deque);

        // ================================================
        // SIMULAÇÃO PRÁTICA
        // ================================================
        System.out.println("\n--- Simulação: Fila de Impressão ---");
        Queue<String> filaImpressao = new LinkedList<>();
        filaImpressao.add("Relatório.pdf");
        filaImpressao.add("Contrato.docx");
        filaImpressao.add("Apresentação.pptx");

        System.out.println("Documentos na fila:");
        while (!filaImpressao.isEmpty()) {
            String doc = filaImpressao.poll();
            System.out.println("  Imprimindo: " + doc);
        }

        System.out.println("\n--- Simulação: Pilha de Desfazer ---");
        Stack<String> pilhaDesfazer = new Stack<>();
        pilhaDesfazer.push("Escrever texto");
        pilhaDesfazer.push("Negrito");
        pilhaDesfazer.push("Sublinhado");

        System.out.println("Ações a desfazer:");
        while (!pilhaDesfazer.isEmpty()) {
            String acao = pilhaDesfazer.pop();
            System.out.println("  Desfazendo: " + acao);
        }
    }
}

/**
 * SAÍDA ESPERADA:
 * === Queue e Stack ===
 *
 * --- Queue (FIFO) ---
 * Fila: [Primeiro, Segundo, Terceiro]
 * peek(): Primeiro
 * size(): 3
 * remove(): Primeiro
 * Fila após remove: [Segundo, Terceiro]
 *
 * --- Stack (LIFO) ---
 * Pilha: [Primeiro, Segundo, Terceiro]
 * peek(): Terceiro
 * size(): 3
 * pop(): Terceiro
 * Pilha após pop: [Primeiro, Segundo]
 *
 * --- Deque ---
 * Deque: [A, B, C]
 * peekFirst(): A
 * peekLast(): C
 * removeFirst(): A
 * removeLast(): C
 * Deque final: []
 *
 * --- Simulação: Fila de Impressão ---
 * Documentos na fila:
 *   Imprimindo: Relatório.pdf
 *   Imprimindo: Contrato.docx
 *   Imprimindo: Apresentação.pptx
 *
 * --- Simulação: Pilha de Desfazer ---
 * Ações a desfazer:
 *   Desfazendo: Sublinhado
 *   Desfazendo: Negrito
 *   Desfazendo: Escrever texto
 */
