package Busqueda;

import java.util.Scanner;

public class A_BusquedaLineal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        
        // Arrays paralelos desordenados (mantienen su relación original por índice)
        String[] arrayDeNombres = {"Facu", "Celia", "Mili"};
        int[] arrayDeDNI = {5555, 1111, 4444};
        
        // Impresión de los DNI cargados usando for-each
        System.out.print("DNI disponibles en el sistema: [ ");
        for (int dni : arrayDeDNI) {
            System.out.print(dni + " ");
        }
        System.out.println("]");
        
        System.err.println("----------------");
        System.out.println("¿Qué DNI desea buscar?");
        int DNIBuscado = lectura.nextInt();
        
        // Llamada a la función de búsqueda lineal
        int posicion = buscarLineal(arrayDeDNI, DNIBuscado);
        
        // Evaluación del retorno de la función
        if (posicion != -1) {
            System.out.println("Se encontró el individuo " + arrayDeNombres[posicion] +
                               " con DNI: " + arrayDeDNI[posicion] + " en la posición " + posicion);
        } else {
            System.err.println("No se encontró el individuo (Código de retorno: " + posicion + ")");
        }
        
        lectura.close();
    }

   
    public static int buscarLineal(int[] arreglo, int elemento) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == elemento) {
                return i; // Retorno inmediato del índice apenas lo encuentra
            }
        }
        return -1; // Retorna -1 si recorrió todo el array y no estaba
    }
}
