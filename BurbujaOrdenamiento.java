import java.util.Scanner;

public class BurbujaOrdenamiento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Pedir tamaño del arreglo
        System.out.print("Ingrese la cantidad de elementos del arreglo: ");
        int n = sc.nextInt();

        // Crear el arreglo
        int[] numeros = new int[n];

        // 2. Llenar el arreglo
        System.out.println("Ingrese los " + n + " números:");
        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // 3. Método burbuja
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    // Intercambiar valores
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }

        // 4. Mostrar arreglo ordenado
        System.out.println("\nArreglo ordenado en orden ascendente:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }

        System.out.println();
    }
}
