
import java.util.Arrays;

public class MesclarArrays {
  public static void main(String[] args) {
      int [] array1 = {1, 3, 5, 7, 9};
      int [] array2  ={2, 4, 6, 8, 10};

      System.out.println("array 1: " + Arrays.toString(array1));
      System.out.println("array 2: " + Arrays.toString(array2));

      int[] arrayMesclado = mesclar(array1, array2);

      System.out.println("array ordenado mesclado: " + Arrays.toString(arrayMesclado));
  }

  public static int[] mesclar(int[] arr1, int[] arr2) {
        int[] resultado = new int[arr1.length + arr2.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < arr1.length && j < arr2.length) {
          if (arr1[i] <= arr2[j]) {
            resultado[k] = arr1[i];
            i++;
          } else {
            resultado[k] = arr2[j];
            j++;
          }
          k++;
        }

        while (i < arr1.length) {
          resultado[k] = arr1[i];
          i++;
          k++;
        }

        while (j < arr2.length) {
          resultado[k] = arr2[j];
          j++;
          k++;
        }

        return resultado;
      }
}
