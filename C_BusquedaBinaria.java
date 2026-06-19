package Busqueda;

import java.util.Scanner;

public class C_BusquedaBinaria {
	public static void main(String[] args) throws InterruptedException {
		Scanner entrada = new Scanner (System.in);
		
		// Arreglo de números ORDENADOS
		int[] numeros = { 3, 7, 12, 18, 23, 27, 31, 36, 42, 50, 58, 63, 71, 75, 80 };

		// Número que queremos buscar
		System.out.println("Ingrese el número a buscar: ");
		int buscado = entrada.nextInt();

		// Variables para los extremos del arreglo
		int inicio = 0;
		int fin = numeros.length - 1;

		// Variable para saber si encontramos el número
		boolean encontrado = false;

		// Expresamos cuántos elementos tiene el array
		System.out.println("Se buscará entre "+numeros.length+ " elementos");
		Thread.sleep(1000);
		
		/*-------BÚSQUEDA BINARIA--------*/
		// Mientras el rango de búsqueda sea válido
		while (inicio <= fin) {
			// Calculamos la posición del medio
			int medio = (inicio + fin) / 2;
			
			// Mostramos en consola qué posición y número estamos probando
			System.out.println("Probando posición " + medio + " con valor " + numeros[medio]);
			Thread.sleep(2000);
			
			// Comparamos el valor del medio con el número buscado
			if (numeros[medio] == buscado) {
				
				System.out.println("\n---------");
				System.out.println("Número encontrado en la posición: " + medio);
				System.out.println("---------");
				encontrado = true;
				break; // Salimos del bucle
			}

			// Si el número en el medio es menor, buscamos en la mitad derecha
			if (numeros[medio] < buscado) {
				System.err.println("El número es mayor a " + numeros[medio] );
				inicio = medio + 1;
			}
			// Si es mayor, buscamos en la mitad izquierda
			else {
				System.err.println("El número es menor a " + numeros[medio] );
				fin = medio - 1;
			}
			
			
		}

		// Si salimos del bucle y no lo encontramos
		if (!encontrado) {
			System.err.println("Número NO encontrado.");
		}
	}
}