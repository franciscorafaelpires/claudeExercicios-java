public class CopiarArray {
  public static void main(String[] args) {
      int[] original = {10, 20, 30, 40, 50};

      System.out.println("Array original:");
      imprimirArray(original);

      // metodo 1: copia manual

      int[] copia1 = new int[original.length];

      for (int i = 0; i < original.length; i++) {
        copia1[i] = original[i];
      }

      // metodo 2: System.arraycopy

      int[] copia2 = new int[original.length];
      System.arraycopy(original, 0, copia2, 0, original.length);

      // metodo 3: clone()

      int[] copia3 = original.clone();

      // modificando original

      original[0] = 999;

      System.out.println("\narray original depois da modificação"); // \n pula uma linha a mais na hora de exibir o resultado
      imprimirArray(original);

      System.out.println("\ncópia 1 do array");
      imprimirArray(copia1);

      System.out.println("\ncópia 2 do array");
      imprimirArray(copia2);

      System.out.println("\ncópia 3 do array");
      imprimirArray(copia3);
    }

    public static void imprimirArray(int[] array) {
  
      for( int num : array) {
        System.out.print(num + " ");
      }
      System.out.println();
    }
  }
