import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el tamaño del arreglo: ");
        int tamano = scanner.nextInt();

        int[] arreglo = new int[tamano];
        Random random = new Random();

        for (int i = 0; i < tamano; i++) {
            arreglo[i] = random.nextInt(100);

        System.out.println("\nArreglo original:");
        System.out.println(Arrays.toString(arreglo));

        int[] arregloOrdenado = bubbleSort(arreglo);

        System.out.println("\nArreglo ordenado:");
        System.out.println(Arrays.toString(arregloOrdenado));

        scanner.close();
    }

    /**
     * Ordena un arreglo de enteros utilizando el algoritmo Bubble Sort.
     * 
     * @param arr Arreglo de entrada
     * @return Arreglo ordenado de menor a mayor
     */
    public static int[] bubbleSort(int[] arr) {
        int n = arr.length;
        boolean huboIntercambio;

        for (int i = 0; i < n - 1; i++) {
            huboIntercambio = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    
                    huboIntercambio = true;
                }
            }

            // Optimización: si en este recorrido no hubo cambios, ya está ordenado
            if (!huboIntercambio) {
                break;
            }
        }

        return arr;
    }
}