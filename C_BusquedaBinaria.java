package Busqueda;

import java.util.Arrays;
import java.util.Scanner;

public class C_BusquedaBinaria {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // Arreglo de números completamente DESORDENADO
        int[] arrayDeNumeros = { 42, 3, 75, 18, 58, 27, 7, 36, 12, 50, 23, 71, 31, 63, 80 };
        
        // Impresión antes de ordenar usando for-each
        System.out.print("Arreglo original (desordenado): [");
        for (int num : arrayDeNumeros) {
            System.out.print(num + " ");
        }
        System.out.println("]");
        
        /* 
         * NOTA: Para ordenar este arreglo también se podría haber utilizado un algoritmo manual 
         * como el Método de Inserción (Insertion Sort), el cual va colocando cada elemento 
         * en su posición correcta recorriendo el array. Sin embargo, para mayor eficiencia 
         * y velocidad de desarrollo, utilizamos la herramienta nativa de Java.
         */
        Arrays.sort(arrayDeNumeros);
        
        // Impresión después de ordenar usando for-each
        System.out.print("Arreglo ordenado con Arrays.sort(): [");
        for (int num : arrayDeNumeros) {
            System.out.print(num + " ");
        }
        System.out.println("]");
        
        System.out.println("\nIngrese el número a buscar: ");
        int buscado = entrada.nextInt();
        
        // Llamada a la función de búsqueda
        int posicion = buscarBinario(arrayDeNumeros, buscado);
        
        // Evaluación del retorno de la función
        if (posicion != -1) {
            System.out.println("\n---------");
            System.out.println("Número encontrado en la posición: " + posicion);
            System.out.println("---------");
        } else {
            System.err.println("Número NO encontrado (Código de retorno: " + posicion + ")");
        }
        
        
    }

    /**
     * Realiza una búsqueda binaria sobre un arreglo ordenado.
     * 
     * @param arreglo El array de enteros ordenados donde buscar.
     * @param elemento El número entero que se desea encontrar.
     * @return El índice del elemento si se encuentra; de lo contrario, -1.
     */
    public static int buscarBinario(int[] arreglo, int elemento) {
        int inicio = 0;
        int fin = arreglo.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            if (arreglo[medio] == elemento) {
                return medio; 
            }

            if (arreglo[medio] < elemento) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }
}
