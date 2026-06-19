package Busqueda;

import java.util.Scanner;

public class B_BusquedaLinealStrings {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);

        // Variable para indicar cuántos elementos tendrá cada array
        System.out.println("Ingrese la cantidad de personas a ingresar: ");
        int cantidadPersonas = lectura.nextInt();

        // Array quemado en el programa (limitado por la cantidad que pida el usuario)
        String[] nombres = { "Celia", "Mili", "Facu" };

        // Arrays creados dinámicamente según el tamaño indicado por el usuario
        String[] arrayDeApellidos = new String[cantidadPersonas];
        int[] arrayDeEdades = new int[cantidadPersonas];

        // Llenado de datos (usamos nombres.length cuidando de no pasarnos del límite del usuario)
        int limiteCarga = Math.min(cantidadPersonas, nombres.length);
        for (int i = 0; i < limiteCarga; i++) {
            System.out.println("\n--- Registro para " + nombres[i] + " ---");
            System.out.println("Ingresa su apellido: ");
            arrayDeApellidos[i] = lectura.next();
            
            System.out.println("Ingrese su edad: ");
            arrayDeEdades[i] = lectura.nextInt();
        }

        // Impresión de las personas registradas usando for-each con índice auxiliar
        System.out.println("\n=== LISTADO DE PERSONAS RESTRISTRADAS ===");
        int indiceImpresion = 0;
        for (String apellido : arrayDeApellidos) {
            // Evitamos imprimir posiciones vacías si el usuario pidió más espacio del cargado
            if (apellido != null) {
                System.out.println("Nombre: " + nombres[indiceImpresion] + " " + apellido);
                System.out.println("Edad: " + arrayDeEdades[indiceImpresion]);
                System.out.println("---------------------------------");
            }
            indiceImpresion++;
        }

        System.out.println("¿Qué apellido desea buscar?");
        String apellidoBuscado = lectura.next();

        // Llamada a la función de búsqueda lineal de Strings
        int posicion = buscarLinealString(arrayDeApellidos, apellidoBuscado);

        // Evaluación del retorno de la función
        if (posicion != -1) {
            System.out.println("\n---------");
            System.out.println("Se encontró el apellido " + arrayDeApellidos[posicion] + 
                               " (perteneciente a " + nombres[posicion] + ") en la posición " + posicion);
            System.out.println("---------");
        } else {
            System.err.println("No se encontró el apellido (Código de retorno: " + posicion + ")");
        }

        lectura.close();
    }

    /**
     * Realiza una búsqueda lineal sobre un arreglo de Strings ignorando mayúsculas y minúsculas.
     * No requiere que el arreglo esté ordenado.
     * 
     * @param arreglo El array de apellidos donde buscar.
     * @param elemento El apellido String que se desea encontrar.
     * @return El índice del elemento si se encuentra; de lo contrario, -1.
     */
    public static int buscarLinealString(String[] arreglo, String elemento) {
        for (int i = 0; i < arreglo.length; i++) {
            // Validamos que la posición no sea null antes de comparar para evitar errores
            if (arreglo[i] != null && elemento.equalsIgnoreCase(arreglo[i])) {
                return i; // Retorno inmediato del índice apenas lo encuentra
            }
        }
        return -1; // Retorna -1 si recorrió todo el array y no estaba
    }
}
